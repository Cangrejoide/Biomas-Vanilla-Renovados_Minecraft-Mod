package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.Tags;

import java.util.ArrayList;
import java.util.List;

/**
 * Cascada tallada en el acantilado.
 *
 * Solo existe la variante de cueva. El agua se coloca al fondo de un hueco
 * encerrado y desde cada columna de agua arranca una escalera propia de cuatro
 * escalones. La erosión es un paso aparte: un parche alrededor del hueco que
 * reemplaza parte de los bloques por grava y adoquín. El agua se coloca al final.
 *
 * El trabajo está separado en métodos: elección de la dirección, comprobaciones,
 * hueco, escalera, parche de piedra, erosión y agua.
 */
public class CascadeFeature extends Feature<NoneFeatureConfiguration> {

    // Dimensiones del hueco: ancho en columnas y profundidad horizontal por columna.
    private static final int ANCHO_MINIMO = 2;
    private static final int ANCHO_MAXIMO = 5;
    private static final int PROFUNDIDAD_MINIMA = 0;
    private static final int PROFUNDIDAD_MAXIMA = 2;

    // Distancia a la que se mide la caída.
    private static final int DISTANCIA_CAIDA = 3;

    // Escalera: cantidad máxima, largo, bajada y tope de avance por tramo.
    private static final int CANTIDAD_ESCALONES = 4;
    private static final int LARGO_ESCALON_MINIMO = 1;
    private static final int LARGO_ESCALON_MAXIMO = 2;
    private static final int PROBABILIDAD_LARGO_MAYOR = 10; // 1 de cada 10 escalones
    private static final int BAJADA_ESCALON_MINIMA = 1;
    private static final int BAJADA_ESCALON_MAXIMA = 2;
    private static final int PROBABILIDAD_BAJADA_MAYOR = 10; // 1 de cada 10 escalones
    private static final int AVANCE_MAXIMO_ESCALON = 8;
    private static final int DISTANCIA_INICIO_ESCALON = 2;

    // Enterrado del hueco bajo la superficie.
    private static final int ENTERRO_MINIMO = 2;
    private static final int ENTERRO_MAXIMO = 10;

    // Desnivel mínimo entre el hueco y el terreno de adelante.
    private static final int CAIDA_MINIMA = 5;

    // Direcciones horizontales: +X, -X, +Z, -Z.
    private static final int[][] DIRECCIONES = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public CascadeFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        // 1. Gate de configuración.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationWaterfalls.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // 2. El placed_feature deja el origen en la primera celda de aire, así
        //    que un bloque abajo está la superficie sólida.
        BlockPos posicionSuperficie = posicionOrigen.offset(0, -1, 0);
        int alturaSuperficie = posicionSuperficie.getY();

        // 3. El origen tiene que ser dirt o roca.
        BlockState bloqueOrigen = mundo.getBlockState(posicionSuperficie);

        if (!esDirtORoca(bloqueOrigen)) {
            return false;
        }

        // 4. Tiene que haber agua de río u océano cerca.
        if (!hayAguaCerca(mundo, posicionOrigen)) {
            return false;
        }

        // 5. Dirección: la de mayor caída desde la superficie.
        int mejorDireccion = elegirDireccion(mundo, posicionOrigen, alturaSuperficie);

        if (mejorDireccion < 0) {
            return false;
        }

        int direccionX = DIRECCIONES[mejorDireccion][0];
        int direccionZ = DIRECCIONES[mejorDireccion][1];
        int ejeAnchoX = direccionZ;
        int ejeAnchoZ = direccionX;

        // 6. Forma del hueco: ancho en columnas y profundidad horizontal de cada
        //    una (cuántos bloques entra hacia adentro del acantilado).
        int anchoHueco = ANCHO_MINIMO + randomizador.nextInt(ANCHO_MAXIMO - ANCHO_MINIMO + 1);
        List<Integer> profundidades = new ArrayList<>();

        for (int columna = 0; columna < anchoHueco; columna++) {
            profundidades.add(PROFUNDIDAD_MINIMA + randomizador.nextInt(PROFUNDIDAD_MAXIMA - PROFUNDIDAD_MINIMA + 1));
        }

        DatosHueco datosHueco = new DatosHueco(
                posicionOrigen,
                anchoHueco,
                profundidades,
                ejeAnchoX,
                ejeAnchoZ,
                direccionX,
                direccionZ
        );

        // 7. Altura: la primera que tenga caída, frente abierto y hueco encerrado.
        int alturaHueco = elegirAlturaHueco(mundo, alturaSuperficie, datosHueco);

        if (alturaHueco < 0) {
            return false;
        }

        // 8. Construcción, en orden: hueco, escalera, parche de piedra, erosión y agua.
        tallarHueco(mundo, alturaHueco, datosHueco);
        construirEscalera(mundo, randomizador, alturaHueco, datosHueco);

        // El parche de piedra va antes de la erosión.
        colocarParcheDePiedra(mundo, randomizador, alturaHueco, datosHueco);
        erosionarCascada(mundo, randomizador, alturaHueco, datosHueco);
        colocarAgua(mundo, alturaHueco, datosHueco);

        return true;
    }

    /**
     * Busca agua de río u océano en un grid de radio 16 con paso 4.
     */
    private boolean hayAguaCerca(WorldGenLevel mundo, BlockPos posicionOrigen) {
        // Grid cuadrado de radio 16, muestreado cada 4 bloques.
        for (int desplazamientoX = -16; desplazamientoX <= 16; desplazamientoX = desplazamientoX + 4) {
            for (int desplazamientoZ = -16; desplazamientoZ <= 16; desplazamientoZ = desplazamientoZ + 4) {
                BlockPos posicionMuestra = posicionOrigen.offset(desplazamientoX, 0, desplazamientoZ);
                int aguaY = mundo.getHeight(
                        Heightmap.Types.WORLD_SURFACE_WG,
                        posicionMuestra.getX(),
                        posicionMuestra.getZ()
                ) - 1;
                BlockPos posicionAguaCercana = posicionMuestra.atY(aguaY);

                // En la superficie de esa columna tiene que haber agua...
                if (!mundo.getFluidState(posicionAguaCercana).is(FluidTags.WATER)) {
                    continue;
                }

                Holder<Biome> bioma = mundo.getUncachedNoiseBiome(
                        QuartPos.fromBlock(posicionMuestra.getX()),
                        QuartPos.fromBlock(aguaY),
                        QuartPos.fromBlock(posicionMuestra.getZ())
                );

                // ... y el bioma tiene que ser de río u océano.
                if (bioma.is(BiomeTags.IS_RIVER) || bioma.is(BiomeTags.IS_OCEAN)) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Elige la dirección con mayor caída desde la superficie a DISTANCIA_CAIDA
     * bloques.
     *
     * @return el índice en DIRECCIONES, o -1 si no hay ninguna con desnivel.
     */
    private int elegirDireccion(WorldGenLevel mundo, BlockPos posicionOrigen, int alturaSuperficie) {
        int mejorCaida = 0;
        int mejorDireccion = -1;

        for (int indiceDireccion = 0; indiceDireccion < DIRECCIONES.length; indiceDireccion++) {
            int direccionX = DIRECCIONES[indiceDireccion][0];
            int direccionZ = DIRECCIONES[indiceDireccion][1];

            // Superficie a 3 bloques en esta dirección (primer aire - 1 = bloque sólido).
            BlockPos posicionFrente = posicionOrigen.offset(
                    direccionX * DISTANCIA_CAIDA, 0, direccionZ * DISTANCIA_CAIDA);
            int alturaFrente = mundo.getHeight(
                    Heightmap.Types.WORLD_SURFACE_WG,
                    posicionFrente.getX(),
                    posicionFrente.getZ()
            ) - 1;
            int caida = alturaSuperficie - alturaFrente;

            // Cuanto más baja está la superficie del frente, más caída hay.
            if (caida > mejorCaida) {
                mejorCaida = caida;
                mejorDireccion = indiceDireccion;
            }
        }

        return mejorDireccion;
    }

    /**
     * Busca la primera altura de hueco, de ENTERRO_MINIMO a ENTERRO_MAXIMO, que
     * tenga caída suficiente, el frente abierto y el hueco encerrado.
     *
     * @return la altura del hueco, o -1 si ninguna sirve.
     */
    private int elegirAlturaHueco(WorldGenLevel mundo, int alturaSuperficie, DatosHueco datosHueco) {
        BlockPos posicionOrigen = datosHueco.posicionOrigen();
        int direccionX = datosHueco.direccionX();
        int direccionZ = datosHueco.direccionZ();

        // La dirección ya está fija, así que la altura del frente no cambia con el
        // enterrado: se calcula una sola vez.
        BlockPos posicionFrente = posicionOrigen.offset(
                direccionX * DISTANCIA_CAIDA, 0, direccionZ * DISTANCIA_CAIDA);
        int alturaFrente = mundo.getHeight(
                Heightmap.Types.WORLD_SURFACE_WG,
                posicionFrente.getX(),
                posicionFrente.getZ()
        ) - 1;

        for (int enterrado = ENTERRO_MINIMO; enterrado <= ENTERRO_MAXIMO; enterrado++) {
            // Cuanto más se entierra, menos caída queda respecto del frente.
            int alturaHueco = alturaSuperficie - enterrado;
            int caida = alturaHueco - alturaFrente;

            if (caida < CAIDA_MINIMA) {
                continue;
            }

            // El frente tiene que estar abierto a esta altura.
            if (!comprobarFrente(mundo, alturaHueco, datosHueco)) {
                continue;
            }

            // Y el hueco tiene que quedar encerrado.
            if (!comprobarEncierro(mundo, alturaHueco, datosHueco)) {
                continue;
            }

            return alturaHueco;
        }

        return -1;
    }

    /**
     * El frente del hueco tiene que estar abierto: un bloque adelante de la boca,
     * en todo el ancho original, tiene que ser aire.
     */
    private boolean comprobarFrente(WorldGenLevel mundo, int alturaHueco, DatosHueco datosHueco) {
        BlockPos posicionOrigen = datosHueco.posicionOrigen();
        int anchoHueco = datosHueco.anchoHueco();
        int ejeAnchoX = datosHueco.ejeAnchoX();
        int ejeAnchoZ = datosHueco.ejeAnchoZ();
        int direccionX = datosHueco.direccionX();
        int direccionZ = datosHueco.direccionZ();

        // Se recorre el ancho original y se mira un bloque adelante de cada columna.
        for (int columna = 0; columna < anchoHueco; columna++) {
            int desplazamiento = columna - anchoHueco / 2;
            BlockPos posicionColumna = posicionOrigen.offset(
                    ejeAnchoX * desplazamiento, 0, ejeAnchoZ * desplazamiento).atY(alturaHueco);
            BlockPos posicionFrente = posicionColumna.offset(direccionX, 0, direccionZ);

            if (!mundo.getBlockState(posicionFrente).isAir()) {
                return false;
            }
        }

        return true;
    }

    /**
     * El hueco tiene que quedar encerrado: techo, piso, fondo y paredes laterales
     * sólidos. Solo queda abierta la salida hacia el río/océano.
     */
    private boolean comprobarEncierro(WorldGenLevel mundo, int alturaHueco, DatosHueco datosHueco) {
        BlockPos posicionOrigen = datosHueco.posicionOrigen();
        int anchoHueco = datosHueco.anchoHueco();
        List<Integer> profundidades = datosHueco.profundidades();
        int ejeAnchoX = datosHueco.ejeAnchoX();
        int ejeAnchoZ = datosHueco.ejeAnchoZ();
        int direccionX = datosHueco.direccionX();
        int direccionZ = datosHueco.direccionZ();

        // Cantidad de bloques sólidos exigidos arriba del agua.
        int bloquesDeTecho = 2;

        // Techo, piso, fondo y paredes laterales de cada columna del hueco.
        for (int columna = 0; columna < anchoHueco; columna++) {
            int desplazamiento = columna - anchoHueco / 2;
            int profundidad = profundidades.get(columna);
            BlockPos posicionColumna = posicionOrigen.offset(
                    ejeAnchoX * desplazamiento, 0, ejeAnchoZ * desplazamiento).atY(alturaHueco);
            int desplazamientoFondo = profundidad + 1;
            BlockPos posicionFondo = posicionColumna.offset(
                    -direccionX * desplazamientoFondo, 0, -direccionZ * desplazamientoFondo);

            // El agua se coloca en la celda de profundidad: su techo y su piso
            // también tienen que estar cerrados.
            BlockPos posicionAgua = posicionColumna.offset(
                    -direccionX * profundidad, 0, -direccionZ * profundidad);

            for (int techo = 1; techo <= bloquesDeTecho; techo++) {
                if (mundo.getBlockState(posicionAgua.offset(0, techo, 0)).isAir()) {
                    return false;
                }
            }

            if (mundo.getBlockState(posicionAgua.offset(0, -1, 0)).isAir()) {
                return false;
            }

            for (int paso = 0; paso < profundidad; paso++) {
                BlockPos posicionHueco = posicionColumna.offset(
                        -direccionX * paso, 0, -direccionZ * paso);
                BlockPos posicionTecho = posicionHueco.offset(0, 1, 0);
                BlockPos posicionPiso = posicionHueco.offset(0, -1, 0);

                if (mundo.getBlockState(posicionTecho).isAir()) {
                    return false;
                }
                if (mundo.getBlockState(posicionPiso).isAir()) {
                    return false;
                }
                if (mundo.getBlockState(posicionFondo).isAir()) {
                    return false;
                }

                // Las paredes laterales solo se comprueban en las columnas de los extremos.
                if (columna == 0) {
                    BlockPos posicionParedIzquierda = posicionHueco.offset(-ejeAnchoX, 0, -ejeAnchoZ);
                    if (mundo.getBlockState(posicionParedIzquierda).isAir()) {
                        return false;
                    }
                }

                if (columna == anchoHueco - 1) {
                    BlockPos posicionParedDerecha = posicionHueco.offset(ejeAnchoX, 0, ejeAnchoZ);
                    if (mundo.getBlockState(posicionParedDerecha).isAir()) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    /**
     * Talla el hueco. El agua del charco se coloca al final.
     */
    private void tallarHueco(WorldGenLevel mundo, int alturaHueco, DatosHueco datosHueco) {
        BlockPos posicionOrigen = datosHueco.posicionOrigen();
        int anchoHueco = datosHueco.anchoHueco();
        List<Integer> profundidades = datosHueco.profundidades();
        int ejeAnchoX = datosHueco.ejeAnchoX();
        int ejeAnchoZ = datosHueco.ejeAnchoZ();
        int direccionX = datosHueco.direccionX();
        int direccionZ = datosHueco.direccionZ();

        // Se talla desde la boca (paso 0) hacia atrás; cada columna con su profundidad.
        for (int columna = 0; columna < anchoHueco; columna++) {
            int desplazamiento = columna - anchoHueco / 2;
            int profundidad = profundidades.get(columna);
            BlockPos posicionColumna = posicionOrigen.offset(
                    ejeAnchoX * desplazamiento, 0, ejeAnchoZ * desplazamiento).atY(alturaHueco);

            for (int paso = 0; paso < profundidad; paso++) {
                BlockPos posicionHueco = posicionColumna.offset(
                        -direccionX * paso, 0, -direccionZ * paso);
                BlockState estadoHueco = mundo.getBlockState(posicionHueco);

                if (esDirtORoca(estadoHueco) || esMineral(estadoHueco)) {
                    mundo.setBlock(posicionHueco, Blocks.AIR.defaultBlockState(), 3);
                }
            }
        }
    }

    /**
     * Escalera propia de cada columna de agua.
     */
    private void construirEscalera(WorldGenLevel mundo, RandomSource randomizador, int alturaHueco, DatosHueco datosHueco) {
        BlockPos posicionOrigen = datosHueco.posicionOrigen();
        int anchoHueco = datosHueco.anchoHueco();
        List<Integer> profundidades = datosHueco.profundidades();
        int ejeAnchoX = datosHueco.ejeAnchoX();
        int ejeAnchoZ = datosHueco.ejeAnchoZ();
        int direccionX = datosHueco.direccionX();
        int direccionZ = datosHueco.direccionZ();

        // Cada columna de agua tiene su propia escalera.
        for (int columna = 0; columna < anchoHueco; columna++) {
            int desplazamiento = columna - anchoHueco / 2;
            int profundidad = profundidades.get(columna);
            BlockPos posicionColumna = posicionOrigen.offset(
                    ejeAnchoX * desplazamiento, 0, ejeAnchoZ * desplazamiento).atY(alturaHueco);
            BlockPos posicionAgua = posicionColumna.offset(
                    -direccionX * profundidad, 0, -direccionZ * profundidad);

            // El agua queda en el fondo del hueco. La escalera arranca dos bloques
            // adelante del agua y el primer escalón se forma abajo.
            BlockPos posicionEscalon = posicionAgua.offset(
                    direccionX * DISTANCIA_INICIO_ESCALON, 0, direccionZ * DISTANCIA_INICIO_ESCALON);

            // Como máximo CANTIDAD_ESCALONES escalones. La bajada la controlan
            // BAJADA_ESCALON_MINIMA y BAJADA_ESCALON_MAXIMA.
            for (int numeroEscalon = 0; numeroEscalon < CANTIDAD_ESCALONES; numeroEscalon++) {
                // Largo normal = mínimo. Con la probabilidad indicada es más largo,
                // eligiendo entre los valores mayores al mínimo.
                int largoEscalon = LARGO_ESCALON_MINIMO;
                int opcionesExtraLargo = LARGO_ESCALON_MAXIMO - LARGO_ESCALON_MINIMO;

                if (opcionesExtraLargo > 0 && randomizador.nextInt(PROBABILIDAD_LARGO_MAYOR) == 0) {
                    largoEscalon = LARGO_ESCALON_MINIMO + 1 + randomizador.nextInt(opcionesExtraLargo);
                }

                // Bajada normal = mínima. Con la probabilidad indicada baja más,
                // eligiendo entre los valores mayores al mínimo.
                int bajadaEscalon = BAJADA_ESCALON_MINIMA;
                int opcionesExtra = BAJADA_ESCALON_MAXIMA - BAJADA_ESCALON_MINIMA;

                if (opcionesExtra > 0 && randomizador.nextInt(PROBABILIDAD_BAJADA_MAYOR) == 0) {
                    bajadaEscalon = BAJADA_ESCALON_MINIMA + 1 + randomizador.nextInt(opcionesExtra);
                }

                // Antes de bajar se revisa la columna donde caería el escalón: si
                // hay agua en alguno de los niveles de la bajada, no se baja.
                int desplazamientoBajada = largoEscalon - 1;
                BlockPos posicionBajada = posicionEscalon.offset(
                        direccionX * desplazamientoBajada, 0, direccionZ * desplazamientoBajada);
                boolean bajadaTieneAgua = false;

                for (int bajada = 1; bajada <= bajadaEscalon; bajada++) {
                    BlockPos posicionNivelBajada = posicionBajada.offset(0, -bajada, 0);
                    BlockState estadoBajada = mundo.getBlockState(posicionNivelBajada);

                    if (estadoBajada.getFluidState().is(FluidTags.WATER)) {
                        bajadaTieneAgua = true;
                        break;
                    }
                }

                if (bajadaTieneAgua) {
                    break;
                }

                posicionEscalon = posicionEscalon.offset(0, -bajadaEscalon, 0);

                int columnasExcavadas = 0;
                boolean encontroAire = false;
                boolean encontroAgua = false;

                // Se excava al mismo nivel hasta encontrar aire o llegar al tope.
                // Si la bajada supera el mínimo, también se quitan los bloques
                // intermedios de todo el tramo para que el paso quede bien.
                while (true) {
                    BlockState estadoEscalon = mundo.getBlockState(posicionEscalon);

                    if (estadoEscalon.getFluidState().is(FluidTags.WATER)) {
                        // Agua en el camino: se corta la escalera de esta columna.
                        encontroAgua = true;
                        break;
                    }

                    if (!esDirtORoca(estadoEscalon) && !esMineral(estadoEscalon)) {
                        // Bloque que no se puede romper (aire, madera, etc.): fin del tramo.
                        encontroAire = true;
                        break;
                    }

                    if (columnasExcavadas >= AVANCE_MAXIMO_ESCALON) {
                        // Tope de avance por tramo.
                        break;
                    }

                    mundo.setBlock(posicionEscalon, Blocks.AIR.defaultBlockState(), 3);

                    // Los bloques intermedios de la bajada también se quitan.
                    for (int alturaIntermedia = 1; alturaIntermedia < bajadaEscalon; alturaIntermedia++) {
                        BlockPos posicionIntermedia = posicionEscalon.offset(0, alturaIntermedia, 0);
                        BlockState estadoIntermedio = mundo.getBlockState(posicionIntermedia);

                        if (estadoIntermedio.getFluidState().is(FluidTags.WATER)) {
                            encontroAgua = true;
                            break;
                        }

                        if (esDirtORoca(estadoIntermedio) || esMineral(estadoIntermedio)) {
                            mundo.setBlock(posicionIntermedia, Blocks.AIR.defaultBlockState(), 3);
                        }
                    }

                    if (encontroAgua) {
                        break;
                    }

                    columnasExcavadas++;
                    posicionEscalon = posicionEscalon.offset(direccionX, 0, direccionZ);
                }

                // Si encontró agua, termina la escalera de esta columna.
                if (encontroAgua) {
                    break;
                }

                // Si no encontró aire dentro del tope, termina la escalera.
                if (!encontroAire) {
                    break;
                }

                // Si el tramo se corto antes del largo del escalón, no hay lugar
                // para la bajada y termina la escalera de esta columna.
                if (columnasExcavadas < largoEscalon) {
                    break;
                }

                // El escalón siguiente arranca en la columna donde toca la bajada.
                int retroceso = columnasExcavadas - largoEscalon + 1;
                posicionEscalon = posicionEscalon.offset(
                        -direccionX * retroceso, 0, -direccionZ * retroceso);
            }
        }
    }

    /**
     * Parche de piedra alrededor de la cascada: reemplaza dirt por stone cuando
     * alguna de las seis caras del bloque es roca. Usa un XZ aleatorio desde la
     * altura del hueco, como cualquier otro parche. La altura máxima del intento
     * se sortea entre alturaHueco + 2 y alturaHueco + 5; si el intento la supera,
     * se vuelve a sortear sin gastar un intento.
     */
    private void colocarParcheDePiedra(WorldGenLevel mundo, RandomSource randomizador, int alturaHueco, DatosHueco datosHueco) {
        BlockPos posicionOrigen = datosHueco.posicionOrigen();
        int anchoHueco = datosHueco.anchoHueco();

        int alcanceHorizontal = anchoHueco + randomizador.nextInt(2, 6);
        int alcanceVertical = 10 + randomizador.nextInt(5, 10);
        int intentosPorParche = 256 * randomizador.nextInt(1, 6);
        int alturaMaximaIntento = alturaHueco + randomizador.nextInt(2, 6);
        BlockPos posicionBase = posicionOrigen.atY(alturaHueco);

        for (int intento = 0; intento < intentosPorParche; intento++) {
            int desplazamientoX = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoZ = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);

            BlockPos posicionIntento = posicionBase.offset(desplazamientoX, desplazamientoY, desplazamientoZ);

            // La altura no puede superar la altura máxima sorteada (alturaHueco + 2..5):
            // si pasa, se vuelve a sortear sin gastar un intento.
            while (posicionIntento.getY() > alturaMaximaIntento) {
                desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);
                posicionIntento = posicionBase.offset(desplazamientoX, desplazamientoY, desplazamientoZ);
            }

            BlockState estadoIntento = mundo.getBlockState(posicionIntento);
            BlockPos posicionArriba = posicionIntento.offset(0, 1, 0);
            BlockPos posicionAbajo = posicionIntento.offset(0, -1, 0);
            BlockPos posicionNorte = posicionIntento.offset(0, 0, -1);
            BlockPos posicionSur = posicionIntento.offset(0, 0, 1);
            BlockPos posicionEste = posicionIntento.offset(1, 0, 0);
            BlockPos posicionOeste = posicionIntento.offset(-1, 0, 0);

            boolean tocaPiedra = mundo.getBlockState(posicionArriba).is(BlockTags.BASE_STONE_OVERWORLD)
                    || mundo.getBlockState(posicionAbajo).is(BlockTags.BASE_STONE_OVERWORLD)
                    || mundo.getBlockState(posicionNorte).is(BlockTags.BASE_STONE_OVERWORLD)
                    || mundo.getBlockState(posicionSur).is(BlockTags.BASE_STONE_OVERWORLD)
                    || mundo.getBlockState(posicionEste).is(BlockTags.BASE_STONE_OVERWORLD)
                    || mundo.getBlockState(posicionOeste).is(BlockTags.BASE_STONE_OVERWORLD);

            if (estadoIntento.is(BlockTags.DIRT) && tocaPiedra) {
                mundo.setBlock(posicionIntento, Blocks.STONE.defaultBlockState(), 3);
            }
        }
    }

    /**
     * Erosión de la cascada: un parche universal que reemplaza tierra con roca
     * debajo, o roca expuesta (con tierra o aire arriba), por adoquín musgoso,
     * grava o adoquín.
     */
    private void erosionarCascada(WorldGenLevel mundo, RandomSource randomizador, int alturaHueco, DatosHueco datosHueco) {
        BlockPos posicionOrigen = datosHueco.posicionOrigen();
        int anchoHueco = datosHueco.anchoHueco();

        int alcanceHorizontal = anchoHueco + randomizador.nextInt(1, 4);
        int alcanceVertical = 10 + randomizador.nextInt(2, 8);
        int intentosPorParche = 256 * randomizador.nextInt(1, 6);
        int alturaMaximaIntento = alturaHueco + 4;
        BlockPos posicionBase = posicionOrigen.atY(alturaHueco);

        for (int intento = 0; intento < intentosPorParche; intento++) {
            int desplazamientoX = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoZ = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);

            BlockPos posicionIntento = posicionBase.offset(desplazamientoX, desplazamientoY, desplazamientoZ);

            // La altura no puede pasar de alturaHueco + 4: si pasa, se vuelve a
            // sortear sin gastar un intento.
            while (posicionIntento.getY() > alturaMaximaIntento) {
                desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);
                posicionIntento = posicionBase.offset(desplazamientoX, desplazamientoY, desplazamientoZ);
            }

            BlockState estadoIntento = mundo.getBlockState(posicionIntento);
            BlockState estadoArribaIntento = mundo.getBlockState(posicionIntento.above());
            BlockState estadoAbajoIntento = mundo.getBlockState(posicionIntento.below());

            boolean dirtConRocaAbajo = estadoIntento.is(BlockTags.DIRT)
                    && (estadoAbajoIntento.is(BlockTags.BASE_STONE_OVERWORLD)
                        || estadoAbajoIntento.is(Blocks.COBBLESTONE)
                        || estadoAbajoIntento.is(Blocks.MOSSY_COBBLESTONE));

            boolean rocaExpuesta = estadoIntento.is(BlockTags.BASE_STONE_OVERWORLD)
                    && (estadoArribaIntento.is(BlockTags.DIRT) || estadoArribaIntento.isAir());

            if (dirtConRocaAbajo || rocaExpuesta) {
                // 1 de cada 5 veces sale adoquín musgoso.
                int tirada = randomizador.nextInt(5);
                BlockState bloqueErosion;

                if (tirada == 0) {
                    bloqueErosion = Blocks.MOSSY_COBBLESTONE.defaultBlockState();
                } else if (randomizador.nextBoolean()) {
                    bloqueErosion = Blocks.GRAVEL.defaultBlockState();
                } else {
                    bloqueErosion = Blocks.COBBLESTONE.defaultBlockState();
                }

                mundo.setBlock(posicionIntento, bloqueErosion, 3);
            }
        }
    }

    /**
     * El agua se coloca al final, en el fondo de cada columna del hueco.
     */
    private void colocarAgua(WorldGenLevel mundo, int alturaHueco, DatosHueco datosHueco) {
        BlockPos posicionOrigen = datosHueco.posicionOrigen();
        int anchoHueco = datosHueco.anchoHueco();
        List<Integer> profundidades = datosHueco.profundidades();
        int ejeAnchoX = datosHueco.ejeAnchoX();
        int ejeAnchoZ = datosHueco.ejeAnchoZ();
        int direccionX = datosHueco.direccionX();
        int direccionZ = datosHueco.direccionZ();

        // La fuente va al fondo de cada columna (pared trasera) y se le programa
        // un tick para que empiece a correr.
        for (int columna = 0; columna < anchoHueco; columna++) {
            int desplazamiento = columna - anchoHueco / 2;
            int profundidad = profundidades.get(columna);
            BlockPos posicionColumna = posicionOrigen.offset(
                    ejeAnchoX * desplazamiento, 0, ejeAnchoZ * desplazamiento).atY(alturaHueco);
            BlockPos posicionAgua = posicionColumna.offset(
                    -direccionX * profundidad, 0, -direccionZ * profundidad);
            BlockState estadoAgua = mundo.getBlockState(posicionAgua);

            if (estadoAgua.isAir() || esDirtORoca(estadoAgua)) {
                mundo.setBlock(posicionAgua, Blocks.WATER.defaultBlockState(), 3);
                mundo.scheduleTick(posicionAgua, Fluids.WATER, 0);
            }
        }
    }

    /**
     * Bloques que la cascada puede romper o reemplazar.
     */
    private boolean esDirtORoca(BlockState estado) {
        return estado.is(BlockTags.DIRT) || esRoca(estado);
    }

    /**
     * Bloques de roca (sin contar dirt).
     */
    private boolean esRoca(BlockState estado) {
        return estado.is(BlockTags.BASE_STONE_OVERWORLD)
                || estado.is(Blocks.COBBLESTONE)
                || estado.is(Blocks.MOSSY_COBBLESTONE)
                || estado.is(Blocks.GRAVEL);
    }

    /**
     * Bloques de mineral (tag común c:ores).
     */
    private boolean esMineral(BlockState estado) {
        return estado.is(Tags.Blocks.ORES);
    }

    /**
     * Geometría del hueco: origen, ancho, profundidad de cada columna y ejes.
     * La altura se elige después y se pasa aparte.
     */
    private record DatosHueco(
            BlockPos posicionOrigen,
            int anchoHueco,
            List<Integer> profundidades,
            int ejeAnchoX,
            int ejeAnchoZ,
            int direccionX,
            int direccionZ
    ) {
    }
}
