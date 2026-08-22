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

public class CrecerBroteManglarProcedure {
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
		if ((world.getBlockState(BlockPos.containing(x, y + 2, z))).getBlock() == Blocks.WATER && (world.getBlockState(BlockPos.containing(x, y + 3, z))).getBlock() == Blocks.AIR) {
			randomArbol = Mth.nextInt(RandomSource.create(), 1, 2);
			if (randomArbol == 1) {
				ejeCentralX = x - 5;
				ejeCentralY = y;
				ejeCentralZ = z - 5;
				bloqueX = ejeCentralX;
				bloqueY = ejeCentralY + 3;
				bloqueZ = ejeCentralZ;
				puedeGenerarTallo = true;
				while (bloqueY <= ejeCentralY + 9) {
					if (romperBucle) {
						break;
					}
					while (bloqueX <= ejeCentralX + 10) {
						if (romperBucle) {
							break;
						}
						while (bloqueZ <= ejeCentralZ + 10) {
							if (!((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MANGROVE_LEAVES) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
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
					bloqueX = ejeCentralX + 3;
					bloqueY = ejeCentralY;
					bloqueZ = ejeCentralZ + 3;
					while (bloqueY <= ejeCentralY + 2) {
						if (romperBucle) {
							break;
						}
						while (bloqueX <= ejeCentralX + 7) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 7) {
								if (!((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MANGROVE_LEAVES)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MANGROVE_PROPAGULE) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ + 3;
							bloqueX = bloqueX + 1;
						}
						bloqueX = ejeCentralX + 3;
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
						randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
						if (randomRotacion == 1) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_1"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 2) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_1_r1"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 3) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_1_r2"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 4) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_1_r3"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						}
					}
				}
			} else if (randomArbol == 2) {
				ejeCentralX = x - 5;
				ejeCentralY = y;
				ejeCentralZ = z - 5;
				bloqueX = ejeCentralX;
				bloqueY = ejeCentralY + 3;
				bloqueZ = ejeCentralZ;
				puedeGenerarTallo = true;
				while (bloqueY <= ejeCentralY + 10) {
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
					bloqueX = ejeCentralX + 3;
					bloqueY = ejeCentralY;
					bloqueZ = ejeCentralZ + 3;
					while (bloqueY <= ejeCentralY + 2) {
						if (romperBucle) {
							break;
						}
						while (bloqueX <= ejeCentralX + 7) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 7) {
								if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MANGROVE_PROPAGULE) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ + 3;
							bloqueX = bloqueX + 1;
						}
						bloqueX = ejeCentralX + 3;
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
						randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
						if (randomRotacion == 1) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_2"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 2) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_2_r1"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 3) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_2_r2"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 4) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_2_r3"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						}
					}
				}
			}
		} else if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.WATER && (world.getBlockState(BlockPos.containing(x, y + 2, z))).getBlock() == Blocks.AIR) {
			randomArbol = Mth.nextInt(RandomSource.create(), 1, 4);
			if (randomArbol == 1) {
				ejeCentralX = x - 5;
				ejeCentralY = y;
				ejeCentralZ = z - 5;
				bloqueX = ejeCentralX;
				bloqueY = ejeCentralY + 5;
				bloqueZ = ejeCentralZ;
				puedeGenerarTallo = true;
				while (bloqueY <= ejeCentralY + 15) {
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
					bloqueX = ejeCentralX + 2;
					bloqueY = ejeCentralY;
					bloqueZ = ejeCentralZ + 2;
					while (bloqueY <= ejeCentralY + 4) {
						if (romperBucle) {
							break;
						}
						while (bloqueX <= ejeCentralX + 8) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 8) {
								if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MANGROVE_PROPAGULE) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ + 2;
							bloqueX = bloqueX + 1;
						}
						bloqueX = ejeCentralX + 2;
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						bloqueX = ejeCentralX + 3;
						bloqueY = ejeCentralY - 1;
						bloqueZ = ejeCentralZ + 3;
						while (bloqueX <= ejeCentralX + 7) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 7) {
								if (!((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ + 3;
							bloqueX = bloqueX + 1;
						}
						if (puedeGenerarTallo) {
							world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
							ejeCentralY = ejeCentralY - 1;
							randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_3_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_3_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 4) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_3_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						}
					}
				}
			} else if (randomArbol == 2) {
				ejeCentralX = x - 5;
				ejeCentralY = y;
				ejeCentralZ = z - 5;
				bloqueX = ejeCentralX;
				bloqueY = ejeCentralY + 5;
				bloqueZ = ejeCentralZ;
				puedeGenerarTallo = true;
				while (bloqueY <= ejeCentralY + 14) {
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
					bloqueX = ejeCentralX + 1;
					bloqueY = ejeCentralY;
					bloqueZ = ejeCentralZ + 1;
					while (bloqueY <= ejeCentralY + 4) {
						if (romperBucle) {
							break;
						}
						while (bloqueX <= ejeCentralX + 8) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 8) {
								if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MANGROVE_PROPAGULE) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ + 2;
							bloqueX = bloqueX + 1;
						}
						bloqueX = ejeCentralX + 2;
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						bloqueX = ejeCentralX + 2;
						bloqueY = ejeCentralY - 1;
						bloqueZ = ejeCentralZ + 2;
						while (bloqueX <= ejeCentralX + 8) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 8) {
								if (!((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ + 2;
							bloqueX = bloqueX + 1;
						}
						if (puedeGenerarTallo) {
							world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
							ejeCentralY = ejeCentralY - 1;
							randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_7"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_7_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_7_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 4) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_7_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						}
					}
				}
			} else if (randomArbol == 3) {
				ejeCentralX = x - 6;
				ejeCentralY = y;
				ejeCentralZ = z - 6;
				bloqueX = ejeCentralX;
				bloqueY = ejeCentralY + 5;
				bloqueZ = ejeCentralZ;
				puedeGenerarTallo = true;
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
					bloqueX = ejeCentralX + 2;
					bloqueY = ejeCentralY;
					bloqueZ = ejeCentralZ + 2;
					while (bloqueY <= ejeCentralY + 4) {
						if (romperBucle) {
							break;
						}
						while (bloqueX <= ejeCentralX + 10) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 10) {
								if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MANGROVE_PROPAGULE) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ + 2;
							bloqueX = bloqueX + 1;
						}
						bloqueX = ejeCentralX + 2;
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						bloqueX = ejeCentralX + 3;
						bloqueY = ejeCentralY - 1;
						bloqueZ = ejeCentralZ + 3;
						while (bloqueX <= ejeCentralX + 9) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 9) {
								if (!((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ + 3;
							bloqueX = bloqueX + 1;
						}
						if (puedeGenerarTallo) {
							world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
							ejeCentralY = ejeCentralY - 1;
							randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_4"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_4_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_4_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 4) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_4_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						}
					}
				}
			} else if (randomArbol == 4) {
				ejeCentralX = x - 6;
				ejeCentralY = y;
				ejeCentralZ = z - 6;
				bloqueX = ejeCentralX;
				bloqueY = ejeCentralY + 5;
				bloqueZ = ejeCentralZ;
				puedeGenerarTallo = true;
				while (bloqueY <= ejeCentralY + 17) {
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
					bloqueX = ejeCentralX + 2;
					bloqueY = ejeCentralY;
					bloqueZ = ejeCentralZ + 2;
					while (bloqueY <= ejeCentralY + 4) {
						if (romperBucle) {
							break;
						}
						while (bloqueX <= ejeCentralX + 10) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 10) {
								if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MANGROVE_PROPAGULE) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ + 2;
							bloqueX = bloqueX + 1;
						}
						bloqueX = ejeCentralX + 2;
						bloqueY = bloqueY + 1;
					}
					if (puedeGenerarTallo) {
						bloqueX = ejeCentralX + 2;
						bloqueY = ejeCentralY - 1;
						bloqueZ = ejeCentralZ + 2;
						while (bloqueX <= ejeCentralX + 10) {
							if (romperBucle) {
								break;
							}
							while (bloqueZ <= ejeCentralZ + 10) {
								if (!((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
										&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)) {
									puedeGenerarTallo = false;
									romperBucle = true;
									break;
								}
								bloqueZ = bloqueZ + 1;
							}
							bloqueZ = ejeCentralZ + 2;
							bloqueX = bloqueX + 1;
						}
						if (puedeGenerarTallo) {
							world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
							ejeCentralY = ejeCentralY - 1;
							randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_8"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_8_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_8_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 4) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_8_r3"));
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
		} else if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.AIR) {
			randomArbol = Mth.nextInt(RandomSource.create(), 1, 2);
			if (randomArbol == 1) {
				ejeCentralX = x - 4;
				ejeCentralY = y;
				ejeCentralZ = z - 4;
				bloqueX = ejeCentralX;
				bloqueY = ejeCentralY + 3;
				bloqueZ = ejeCentralZ;
				puedeGenerarTallo = true;
				while (bloqueY <= ejeCentralY + 15) {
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
					bloqueX = ejeCentralX + 3;
					bloqueY = ejeCentralY;
					bloqueZ = ejeCentralZ + 3;
					while (bloqueX <= ejeCentralX + 5) {
						if (romperBucle) {
							break;
						}
						while (bloqueZ <= ejeCentralZ + 5) {
							if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
									&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
									&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
									&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
									&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)
									&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MANGROVE_PROPAGULE) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
								puedeGenerarTallo = false;
								romperBucle = true;
								break;
							}
							bloqueZ = bloqueZ + 1;
						}
						bloqueZ = ejeCentralZ + 3;
						bloqueX = bloqueX + 1;
					}
					if (puedeGenerarTallo) {
						bloqueX = ejeCentralX + 4;
						bloqueY = ejeCentralY + 1;
						bloqueZ = ejeCentralZ + 4;
						if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()
								&& !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ)).canBeReplaced()) {
							puedeGenerarTallo = false;
						}
						if (puedeGenerarTallo) {
							world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
							randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_5"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_5_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_5_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 4) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_5_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						}
					}
				}
			} else if (randomArbol == 2) {
				ejeCentralX = x - 4;
				ejeCentralY = y;
				ejeCentralZ = z - 4;
				bloqueX = ejeCentralX;
				bloqueY = ejeCentralY + 4;
				bloqueZ = ejeCentralZ;
				puedeGenerarTallo = true;
				while (bloqueY <= ejeCentralY + 16) {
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
					bloqueX = ejeCentralX + 3;
					bloqueY = ejeCentralY;
					bloqueZ = ejeCentralZ + 3;
					while (bloqueX <= ejeCentralX + 5) {
						if (romperBucle) {
							break;
						}
						while (bloqueZ <= ejeCentralZ + 5) {
							if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
									&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRASS_BLOCK) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.DIRT)
									&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MUD) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MOSS_BLOCK)
									&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.CLAY) && !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.GRAVEL)
									&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.SAND)
									&& !((world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).getBlock() == Blocks.MANGROVE_PROPAGULE) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
								puedeGenerarTallo = false;
								romperBucle = true;
								break;
							}
							bloqueZ = bloqueZ + 1;
						}
						bloqueZ = ejeCentralZ + 3;
						bloqueX = bloqueX + 1;
					}
					if (puedeGenerarTallo) {
						bloqueX = ejeCentralX + 4;
						bloqueY = ejeCentralY + 1;
						bloqueZ = ejeCentralZ + 4;
						if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()
								&& !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ)).canBeReplaced()
								&& !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 2, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 2, bloqueZ)).canBeReplaced()) {
							puedeGenerarTallo = false;
						}
						if (puedeGenerarTallo) {
							world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
							randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_6"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_6_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_6_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 4) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "manglar_6_r3"));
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
