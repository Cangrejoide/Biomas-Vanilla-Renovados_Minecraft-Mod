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

public class CrecerBroteAcaciaProcedure {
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
		puedeGenerarTallo = true;
		randomCategoria = Mth.nextInt(RandomSource.create(), 1, 2);
		if (randomCategoria == 1) {
			ejeCentralX = x - 4;
			ejeCentralY = y;
			ejeCentralZ = z - 4;
			bloqueX = ejeCentralX + 3;
			bloqueY = ejeCentralY + 1;
			bloqueZ = ejeCentralZ + 3;
			while (bloqueY <= ejeCentralY + 3) {
				if (romperBucle) {
					break;
				}
				while (bloqueX <= ejeCentralX + 5) {
					if (romperBucle) {
						break;
					}
					while (bloqueZ <= ejeCentralZ + 5) {
						if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
							puedeGenerarTallo = false;
							romperBucle = true;
							break;
						}
						bloqueZ = bloqueZ + 1;
					}
					bloqueZ = bloqueZ + 3;
					bloqueX = bloqueX + 1;
				}
				bloqueX = bloqueX + 3;
				bloqueY = bloqueY + 1;
			}
			if (puedeGenerarTallo) {
				bloqueX = ejeCentralX;
				bloqueY = ejeCentralY + 4;
				bloqueZ = ejeCentralZ;
				randomArbol = Mth.nextInt(RandomSource.create(), 1, 3);
				if (randomArbol == 2) {
					maxAlturaArbol = 7;
				} else {
					maxAlturaArbol = 6;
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
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a1"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 2) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a1_r1"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 3) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a1_r2"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 4) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a1_r3"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						}
					} else if (randomArbol == 2) {
						if (randomRotacion == 1) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a2"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 2) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a2_r1"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 3) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a2_r2"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 4) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a2_r3"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						}
					} else {
						if (randomRotacion == 1) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a3"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 2) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a3_r1"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 3) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a3_r2"));
								if (template != null) {
									template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
											new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
								}
							}
						} else if (randomRotacion == 4) {
							if (world instanceof ServerLevel _serverworld) {
								StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_a3_r3"));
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
			if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
				puedeGenerarTallo = false;
			}
			if (puedeGenerarTallo) {
				bloqueX = ejeCentralX + 4;
				bloqueY = ejeCentralY + 2;
				bloqueZ = ejeCentralZ + 4;
				while (bloqueY <= ejeCentralY + 3) {
					if (romperBucle) {
						break;
					}
					while (bloqueX <= ejeCentralX + 6) {
						if (romperBucle) {
							break;
						}
						while (bloqueZ <= ejeCentralZ + 6) {
							if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
									&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
								puedeGenerarTallo = false;
								romperBucle = true;
								break;
							}
							bloqueZ = bloqueZ + 1;
						}
						bloqueZ = bloqueZ + 4;
						bloqueX = bloqueX + 1;
					}
					bloqueX = bloqueX + 4;
					bloqueY = bloqueY + 1;
				}
				if (puedeGenerarTallo) {
					bloqueX = ejeCentralX;
					bloqueY = ejeCentralY + 4;
					bloqueZ = ejeCentralZ;
					randomArbol = Mth.nextInt(RandomSource.create(), 1, 3);
					if (randomArbol == 3) {
						maxAlturaArbol = 8;
					} else {
						maxAlturaArbol = 7;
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
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b1_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b1_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 4) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b1_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						} else if (randomArbol == 2) {
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b2_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b2_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 4) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b2_r3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							}
						} else {
							if (randomRotacion == 1) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b3"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 2) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b3_r1"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 3) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b3_r2"));
									if (template != null) {
										template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
							} else if (randomRotacion == 4) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "acacia_b3_r3"));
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
