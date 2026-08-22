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
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;

public class CrecerBroteAbetoProcedure {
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
		if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING
				&& (world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING
				|| (world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING
						&& (world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING
				|| (world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING
						&& (world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING
				|| (world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING
						&& (world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING) {
			puedeGenerarTallo = true;
			randomCategoria = Mth.nextInt(RandomSource.create(), 1, 2);
			if (randomCategoria == 1) {
				ejeCentralX = x - 6;
				ejeCentralY = y;
				ejeCentralZ = z - 6;
				bloqueX = ejeCentralX + 5;
				bloqueY = ejeCentralY - 1;
				bloqueZ = ejeCentralZ + 5;
				while (bloqueY <= ejeCentralY + 1) {
					if (romperBucle) {
						break;
					}
					while (bloqueX <= ejeCentralX + 7) {
						if (romperBucle) {
							break;
						}
						while (bloqueZ <= ejeCentralZ + 7) {
							if (bloqueY < ejeCentralY) {
								if (world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
							} else {
								if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SPRUCE_SAPLING) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
							}
							bloqueZ = bloqueZ + 1;
						}
						bloqueZ = ejeCentralZ + 5;
						bloqueX = bloqueX + 1;
					}
					bloqueX = ejeCentralX + 5;
					bloqueY = bloqueY + 1;
				}
				if (puedeGenerarTallo) {
					bloqueX = ejeCentralX + 6;
					bloqueY = ejeCentralY + 2;
					bloqueZ = ejeCentralZ + 6;
					if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()
							|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
									&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ)).canBeReplaced()
							|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 2, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
									&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 2, bloqueZ)).canBeReplaced()) {
						puedeGenerarTallo = false;
					}
					if (puedeGenerarTallo) {
						bloqueX = ejeCentralX + 6;
						bloqueY = ejeCentralY + 5;
						bloqueZ = ejeCentralZ + 6;
						while (bloqueY <= ejeCentralY + 6) {
							if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
									&& !world.getBlockState(BlockPos.containing(bloqueX + 1, bloqueY, bloqueZ)).canBeReplaced()
									|| !(world.getBlockState(BlockPos.containing(bloqueX + 1, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
											&& !world.getBlockState(BlockPos.containing(bloqueX + 1, bloqueY, bloqueZ)).canBeReplaced()
									|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ + 1))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
											&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ + 1)).canBeReplaced()
									|| !(world.getBlockState(BlockPos.containing(bloqueX - 1, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
											&& !world.getBlockState(BlockPos.containing(bloqueX - 1, bloqueY, bloqueZ)).canBeReplaced()
									|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ - 1))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
											&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ - 1)).canBeReplaced()) {
								puedeGenerarTallo = false;
								break;
							}
							bloqueY = bloqueY + 1;
						}
						if (puedeGenerarTallo) {
							bloqueX = ejeCentralX;
							bloqueY = ejeCentralY + 7;
							bloqueZ = ejeCentralZ;
							randomArbol = Mth.nextInt(RandomSource.create(), 1, 3);
							if (randomArbol == 1) {
								maxAlturaArbol = 30;
							} else if (randomArbol == 2) {
								maxAlturaArbol = 32;
							} else {
								maxAlturaArbol = 34;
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
								if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING
										&& (world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING) {
									world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x + 1, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
								} else if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING
										&& (world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING) {
									world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x + 1, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
								} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING
										&& (world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING) {
									world.setBlock(BlockPos.containing(x - 1, y, z), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x - 1, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
								} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING
										&& (world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING) {
									world.setBlock(BlockPos.containing(x - 1, y, z), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
									world.setBlock(BlockPos.containing(x - 1, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
								}
								world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
								randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
								if (world instanceof ServerLevel _level)
									_level.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE).getHolderOrThrow(FeatureUtils.createKey("biomas_vanilla_renovados:podzol_brote_abeto_1")).value().place(_level,
											_level.getChunkSource().getGenerator(), _level.getRandom(), BlockPos.containing(x, y - 1, z));
								if (world instanceof ServerLevel _level)
									_level.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE).getHolderOrThrow(FeatureUtils.createKey("biomas_vanilla_renovados:podzol_brote_abeto_2")).value().place(_level,
											_level.getChunkSource().getGenerator(), _level.getRandom(), BlockPos.containing(x, y - 1, z));
								if (randomArbol == 1) {
									if (randomRotacion == 1) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d1"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 2) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d1_r1"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 3) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d1_r2"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d1_r3"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									}
								} else if (randomArbol == 2) {
									if (randomRotacion == 1) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d2"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 2) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d2_r1"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 3) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d2_r2"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d2_r3"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									}
								} else {
									if (randomRotacion == 1) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d3"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 2) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d3_r1"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else if (randomRotacion == 3) {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d3_r2"));
											if (template != null) {
												template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
														new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
											}
										}
									} else {
										if (world instanceof ServerLevel _serverworld) {
											StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_d3_r3"));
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
				ejeCentralX = x - 6;
				ejeCentralY = y;
				ejeCentralZ = z - 6;
				bloqueX = ejeCentralX + 4;
				bloqueY = ejeCentralY - 1;
				bloqueZ = ejeCentralZ + 4;
				while (bloqueY <= ejeCentralY + 6) {
					if (romperBucle) {
						break;
					}
					while (bloqueX <= ejeCentralX + 8) {
						if (romperBucle) {
							break;
						}
						while (bloqueZ <= ejeCentralZ + 8) {
							if (bloqueY < ejeCentralY) {
								if (world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
							} else {
								if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SPRUCE_SAPLING) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
							}
							bloqueZ = bloqueZ + 1;
						}
						bloqueZ = ejeCentralZ + 5;
						bloqueX = bloqueX + 1;
					}
					bloqueX = ejeCentralX + 5;
					bloqueY = bloqueY + 1;
				}
				if (puedeGenerarTallo) {
					bloqueX = ejeCentralX + 6;
					bloqueY = ejeCentralY + 7;
					bloqueZ = ejeCentralZ + 6;
					while (bloqueY <= ejeCentralY + 8) {
						if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !world.getBlockState(BlockPos.containing(bloqueX + 1, bloqueY, bloqueZ)).canBeReplaced()
								|| !(world.getBlockState(BlockPos.containing(bloqueX + 1, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !world.getBlockState(BlockPos.containing(bloqueX + 1, bloqueY, bloqueZ)).canBeReplaced()
								|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ + 1))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ + 1)).canBeReplaced()
								|| !(world.getBlockState(BlockPos.containing(bloqueX - 1, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !world.getBlockState(BlockPos.containing(bloqueX - 1, bloqueY, bloqueZ)).canBeReplaced()
								|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ - 1))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ - 1)).canBeReplaced()) {
							puedeGenerarTallo = false;
							break;
						}
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						bloqueX = ejeCentralX;
						bloqueY = ejeCentralY + 9;
						bloqueZ = ejeCentralZ;
						randomArbol = Mth.nextInt(RandomSource.create(), 1, 3);
						if (randomArbol == 1) {
							maxAlturaArbol = 38;
						} else if (randomArbol == 2) {
							maxAlturaArbol = 40;
						} else {
							maxAlturaArbol = 42;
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
							if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING
									&& (world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING) {
								world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x + 1, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
							} else if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING
									&& (world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING) {
								world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x + 1, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
							} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING
									&& (world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).getBlock() == Blocks.SPRUCE_SAPLING) {
								world.setBlock(BlockPos.containing(x - 1, y, z), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x - 1, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
							} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == Blocks.SPRUCE_SAPLING && (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING
									&& (world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).getBlock() == Blocks.SPRUCE_SAPLING) {
								world.setBlock(BlockPos.containing(x - 1, y, z), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
								world.setBlock(BlockPos.containing(x - 1, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
							}
							world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
							randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
							if (world instanceof ServerLevel _level)
								_level.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE).getHolderOrThrow(FeatureUtils.createKey("biomas_vanilla_renovados:podzol_brote_abeto_1")).value().place(_level,
										_level.getChunkSource().getGenerator(), _level.getRandom(), BlockPos.containing(x, y - 1, z));
							if (world instanceof ServerLevel _level)
								_level.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE).getHolderOrThrow(FeatureUtils.createKey("biomas_vanilla_renovados:podzol_brote_abeto_2")).value().place(_level,
										_level.getChunkSource().getGenerator(), _level.getRandom(), BlockPos.containing(x, y - 1, z));
							if (randomArbol == 1) {
								if (randomRotacion == 1) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e1"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 2) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e1_r1"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 3) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e1_r2"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e1_r3"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else if (randomArbol == 2) {
								if (randomRotacion == 1) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e2"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 2) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e2_r1"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 3) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e2_r2"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e2_r3"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else {
								if (randomRotacion == 1) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e3"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 2) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e3_r1"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 3) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e3_r2"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_e3_r3"));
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
		if (!puedeGenerarTallo) {
			puedeGenerarTallo = true;
			randomCategoria = Mth.nextInt(RandomSource.create(), 1, 3);
			if (randomCategoria == 1) {
				ejeCentralX = x - 4;
				ejeCentralY = y;
				ejeCentralZ = z - 4;
				bloqueX = ejeCentralX;
				bloqueY = ejeCentralY + 1;
				bloqueZ = ejeCentralZ;
				randomArbol = Mth.nextInt(RandomSource.create(), 1, 3);
				if (randomArbol == 1) {
					maxAlturaArbol = 12;
				} else if (randomArbol == 2) {
					maxAlturaArbol = 13;
				} else {
					maxAlturaArbol = 14;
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
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a1"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 2) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a1_r1"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 3) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a1_r2"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a1_r3"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						}
					} else if (randomArbol == 2) {
						if (randomRotacion == 1) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a2"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 2) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a2_r1"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 3) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a2_r2"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a2_r3"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						}
					} else {
						if (randomRotacion == 1) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a3"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 2) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a3_r1"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 3) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a3_r2"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_a3_r3"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						}
					}
				}
			} else if (randomCategoria == 2) {
				ejeCentralX = x - 5;
				ejeCentralY = y;
				ejeCentralZ = z - 5;
				bloqueX = ejeCentralX + 5;
				bloqueY = ejeCentralY + 1;
				bloqueZ = ejeCentralZ + 5;
				if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
					puedeGenerarTallo = false;
				}
				if (puedeGenerarTallo) {
					bloqueX = ejeCentralX;
					bloqueY = ejeCentralY + 2;
					bloqueZ = ejeCentralZ;
					randomArbol = Mth.nextInt(RandomSource.create(), 1, 3);
					if (randomArbol == 1) {
						maxAlturaArbol = 16;
					} else if (randomArbol == 2) {
						maxAlturaArbol = 18;
					} else {
						maxAlturaArbol = 20;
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
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b1_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b1_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b1_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						} else if (randomArbol == 2) {
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b2_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b2_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b2_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						} else {
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b3_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b3_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_b3_r3"));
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
				ejeCentralX = x - 6;
				ejeCentralY = y;
				ejeCentralZ = z - 6;
				bloqueX = ejeCentralX + 5;
				bloqueY = ejeCentralY - 1;
				bloqueZ = ejeCentralZ + 5;
				while (bloqueY <= ejeCentralY) {
					if (romperBucle) {
						break;
					}
					while (bloqueX <= ejeCentralX + 7) {
						if (romperBucle) {
							break;
						}
						while (bloqueZ <= ejeCentralZ + 7) {
							if (bloqueZ != bloqueX) {
								if (bloqueY < ejeCentralY) {
									if (world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
										puedeGenerarTallo = false;
										romperBucle = true;
										break;
									}
								} else {
									if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
											&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SPRUCE_SAPLING) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
										puedeGenerarTallo = false;
										romperBucle = true;
										break;
									}
								}
							}
							bloqueZ = bloqueZ + 1;
						}
						bloqueZ = ejeCentralZ + 5;
						bloqueX = bloqueX + 1;
					}
					bloqueX = ejeCentralX + 5;
					bloqueY = bloqueY + 1;
				}
				if (puedeGenerarTallo) {
					bloqueX = ejeCentralX + 6;
					bloqueY = ejeCentralY + 1;
					bloqueZ = ejeCentralZ + 6;
					while (bloqueY <= ejeCentralY + 4) {
						if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
							puedeGenerarTallo = false;
							break;
						}
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						bloqueX = ejeCentralX;
						bloqueY = ejeCentralY + 5;
						bloqueZ = ejeCentralZ;
						randomArbol = Mth.nextInt(RandomSource.create(), 1, 3);
						if (randomArbol == 1) {
							maxAlturaArbol = 22;
						} else if (randomArbol == 2) {
							maxAlturaArbol = 24;
						} else {
							maxAlturaArbol = 26;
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
							world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
							randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
							if (randomArbol == 1) {
								if (randomRotacion == 1) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c1"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 2) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c1_r1"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 3) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c1_r2"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c1_r3"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else if (randomArbol == 2) {
								if (randomRotacion == 1) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c2"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 2) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c2_r1"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 3) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c2_r2"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c2_r3"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else {
								if (randomRotacion == 1) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c3"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 2) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c3_r1"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else if (randomRotacion == 3) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c3_r2"));
										if (template != null) {
											template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
													new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "abeto_c3_r3"));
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
}
