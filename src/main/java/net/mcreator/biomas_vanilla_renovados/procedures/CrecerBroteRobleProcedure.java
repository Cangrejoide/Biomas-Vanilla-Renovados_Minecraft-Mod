package net.mcreator.biomas_vanilla_renovados.procedures;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.tags.BlockTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

public class CrecerBroteRobleProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		boolean puedeGenerarTallo = false;
		boolean romperBucle = false;
		double ejeCentralX = 0;
		double ejeCentralY = 0;
		double ejeCentralZ = 0;
		double randomArbol = 0;
		double bloqueX = 0;
		double bloqueY = 0;
		double bloqueZ = 0;
		double randomRotacion = 0;
		double randomCategoria = 0;
		double maxAlturaArbol = 0;
		puedeGenerarTallo = false;
		if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.OAK_SAPLING
				&& (world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).getBlock() == Blocks.OAK_SAPLING
				|| (world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.OAK_SAPLING
						&& (world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).getBlock() == Blocks.OAK_SAPLING
				|| (world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.OAK_SAPLING
						&& (world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).getBlock() == Blocks.OAK_SAPLING
				|| (world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.OAK_SAPLING
						&& (world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).getBlock() == Blocks.OAK_SAPLING) {
			puedeGenerarTallo = true;
			randomCategoria = Mth.nextInt(RandomSource.create(), 1, 4);
			if (randomCategoria < 4) {
				ejeCentralX = x - 6;
				ejeCentralY = y;
				ejeCentralZ = z - 6;
				bloqueX = ejeCentralX + 6;
				bloqueY = ejeCentralY - 1;
				bloqueZ = ejeCentralZ + 6;
				if (world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced() || world.getBlockState(BlockPos.containing(bloqueX + 1, bloqueY, bloqueZ)).canBeReplaced()
						|| world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ + 1)).canBeReplaced() || world.getBlockState(BlockPos.containing(bloqueX - 1, bloqueY, bloqueZ)).canBeReplaced()
						|| world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ - 1)).canBeReplaced()) {
					puedeGenerarTallo = false;
				}
				if (puedeGenerarTallo) {
					bloqueY = ejeCentralY;
					while (bloqueY <= ejeCentralY + 2) {
						if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.OAK_SAPLING) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()
								|| !(world.getBlockState(BlockPos.containing(bloqueX + 1, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX + 1, bloqueY, bloqueZ))).getBlock() == Blocks.OAK_SAPLING) && !world.getBlockState(BlockPos.containing(bloqueX + 1, bloqueY, bloqueZ)).canBeReplaced()
								|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ + 1))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ + 1))).getBlock() == Blocks.OAK_SAPLING) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ + 1)).canBeReplaced()
								|| !(world.getBlockState(BlockPos.containing(bloqueX - 1, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX - 1, bloqueY, bloqueZ))).getBlock() == Blocks.OAK_SAPLING) && !world.getBlockState(BlockPos.containing(bloqueX - 1, bloqueY, bloqueZ)).canBeReplaced()
								|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ - 1))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ - 1))).getBlock() == Blocks.OAK_SAPLING) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ - 1)).canBeReplaced()) {
							puedeGenerarTallo = false;
							break;
						}
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						bloqueY = ejeCentralY + 3;
						if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()
								|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ)).canBeReplaced()) {
							puedeGenerarTallo = false;
						}
						if (puedeGenerarTallo) {
							bloqueX = ejeCentralX;
							bloqueY = ejeCentralY + 5;
							bloqueZ = ejeCentralZ;
							randomArbol = Mth.nextInt(RandomSource.create(), 1, 3);
							if (randomArbol == 1 || randomArbol == 2) {
								maxAlturaArbol = ejeCentralY + 16;
							} else {
								maxAlturaArbol = ejeCentralY + 18;
							}
							while (bloqueY <= maxAlturaArbol) {
								if (romperBucle) {
									break;
								}
								while (bloqueX <= ejeCentralX + 12) {
									if (romperBucle) {
										break;
									}
									while (bloqueZ <= ejeCentralZ + 12) {
										if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
												&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
											puedeGenerarTallo = false;
											romperBucle = true;
											break;
										}
										bloqueZ = bloqueZ + 1;
									}
									bloqueZ = ejeCentralZ;
									bloqueX = bloqueX + 1;
								}
								bloqueX = ejeCentralX;
								bloqueY = bloqueY + 1;
							}
							if (puedeGenerarTallo) {
								if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.OAK_SAPLING
										&& (world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).getBlock() == Blocks.OAK_SAPLING) {
									world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x + 1, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
								} else if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.OAK_SAPLING
										&& (world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).getBlock() == Blocks.OAK_SAPLING) {
									world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x + 1, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
								} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.OAK_SAPLING
										&& (world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).getBlock() == Blocks.OAK_SAPLING) {
									world.setBlock(BlockPos.containing(x - 1, y, z), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x - 1, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
								} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.OAK_SAPLING
										&& (world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).getBlock() == Blocks.OAK_SAPLING) {
									world.setBlock(BlockPos.containing(x - 1, y, z), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x - 1, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
								}
								world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
								randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
								if (randomArbol == 1) {
									if (randomRotacion == 1) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c1"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 2) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c1_r1"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 3) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c1_r2"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c1_r3"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									}
								} else if (randomArbol == 2) {
									if (randomRotacion == 1) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c2"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 2) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c2_r1"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 3) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c2_r2"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c2_r3"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									}
								} else {
									if (randomRotacion == 1) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c3"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 2) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c3_r1"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 3) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c3_r2"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_c3_r3"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									}
								}
							}
						}
					}
				}
			} else {
				ejeCentralX = x - 7;
				ejeCentralY = y;
				ejeCentralZ = z - 7;
				bloqueX = ejeCentralX + 6;
				bloqueY = ejeCentralY - 1;
				bloqueZ = ejeCentralZ + 6;
				while (bloqueX <= ejeCentralX + 9) {
					if (romperBucle) {
						break;
					}
					while (bloqueZ <= ejeCentralZ + 9) {
						if (world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
							puedeGenerarTallo = false;
							romperBucle = true;
							break;
						}
						bloqueZ = bloqueZ + 1;
					}
					bloqueZ = ejeCentralZ + 6;
					bloqueX = bloqueX + 1;
				}
				if (puedeGenerarTallo) {
					bloqueX = ejeCentralX + 6;
					bloqueY = ejeCentralY;
					bloqueZ = ejeCentralZ + 6;
					while (bloqueY <= ejeCentralY + 2) {
						if (romperBucle) {
							break;
						}
						while (bloqueX <= ejeCentralX + 9) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 9) {
								if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.OAK_SAPLING) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ + 6;
							bloqueX = bloqueX + 1;
						}
						bloqueX = ejeCentralX + 6;
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						bloqueX = ejeCentralX;
						bloqueY = ejeCentralY + 3;
						bloqueZ = ejeCentralZ;
						while (bloqueY <= ejeCentralY + 16) {
							if (romperBucle) {
								break;
							}
							while (bloqueX <= ejeCentralX + 12) {
								if (romperBucle) {
									break;
								}
								while (bloqueZ <= ejeCentralZ + 12) {
									if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
											&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
										puedeGenerarTallo = false;
										romperBucle = true;
										break;
									}
									bloqueZ = bloqueZ + 1;
								}
								bloqueZ = ejeCentralZ;
								bloqueX = bloqueX + 1;
							}
							bloqueX = ejeCentralX;
							bloqueY = bloqueY + 1;
						}
						if (puedeGenerarTallo) {
							if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.OAK_SAPLING
									&& (world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).getBlock() == Blocks.OAK_SAPLING) {
								world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x + 1, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
							} else if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.OAK_SAPLING
									&& (world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).getBlock() == Blocks.OAK_SAPLING) {
								world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x + 1, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
							} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.OAK_SAPLING
									&& (world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).getBlock() == Blocks.OAK_SAPLING) {
								world.setBlock(BlockPos.containing(x - 1, y, z), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x - 1, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
							} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.OAK_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.OAK_SAPLING
									&& (world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).getBlock() == Blocks.OAK_SAPLING) {
								world.setBlock(BlockPos.containing(x - 1, y, z), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x - 1, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
							}
							world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
							randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_ancho"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_ancho_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_ancho_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_ancho_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						}
					}
				}
			}
		}
		if (!puedeGenerarTallo) {
			puedeGenerarTallo = true;
			randomCategoria = Mth.nextInt(RandomSource.create(), 1, 2);
			if (randomCategoria == 1) {
				ejeCentralX = x - 4;
				ejeCentralY = y;
				ejeCentralZ = z - 4;
				bloqueX = ejeCentralX + 6;
				bloqueY = ejeCentralY + 1;
				bloqueZ = ejeCentralZ + 6;
				if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()
						|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ)).canBeReplaced()) {
					puedeGenerarTallo = false;
				}
				if (puedeGenerarTallo) {
					bloqueX = ejeCentralX;
					bloqueY = ejeCentralY + 3;
					bloqueZ = ejeCentralZ;
					randomArbol = Mth.nextInt(RandomSource.create(), 1, 3);
					if (randomArbol == 1) {
						maxAlturaArbol = ejeCentralY + 11;
					} else {
						maxAlturaArbol = ejeCentralY + 12;
					}
					while (bloqueY <= maxAlturaArbol) {
						if (romperBucle) {
							break;
						}
						while (bloqueX <= ejeCentralX + 8) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 8) {
								if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ;
							bloqueX = bloqueX + 1;
						}
						bloqueX = ejeCentralX;
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
						randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
						if (randomArbol == 1) {
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a1_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a1_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a1_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						} else if (randomArbol == 2) {
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a2_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a2_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a2_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						} else {
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a3_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a3_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_a3_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						}
					}
				}
			} else {
				ejeCentralX = x - 5;
				ejeCentralY = y;
				ejeCentralZ = z - 5;
				bloqueX = ejeCentralX + 5;
				bloqueY = ejeCentralY + 1;
				bloqueZ = ejeCentralZ + 5;
				if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()
						|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ)).canBeReplaced()) {
					puedeGenerarTallo = false;
				}
				if (puedeGenerarTallo) {
					bloqueX = ejeCentralX;
					bloqueY = ejeCentralY + 3;
					bloqueZ = ejeCentralZ;
					randomArbol = Mth.nextInt(RandomSource.create(), 1, 3);
					if (randomArbol == 1) {
						maxAlturaArbol = ejeCentralY + 13;
					} else if (randomArbol == 2) {
						maxAlturaArbol = ejeCentralY + 14;
					} else {
						maxAlturaArbol = ejeCentralY + 15;
					}
					while (bloqueY <= maxAlturaArbol) {
						if (romperBucle) {
							break;
						}
						while (bloqueX <= ejeCentralX + 10) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 10) {
								if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ;
							bloqueX = bloqueX + 1;
						}
						bloqueX = ejeCentralX;
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
						randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
						if (randomArbol == 1) {
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b1_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b1_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b1_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						} else if (randomArbol == 2) {
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b2_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b2_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b2_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						} else {
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b3_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b3_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "roble_b3_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						}
					}
				}
			}
		}
	}
}
