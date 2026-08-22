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

public class CrecerBroteCerezoProcedure {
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
		randomArbol = Mth.nextInt(RandomSource.create(), 1, 5);
		if (randomArbol == 1) {
			ejeCentralX = x - 5;
			ejeCentralY = y;
			ejeCentralZ = z - 5;
			bloqueX = ejeCentralX;
			bloqueY = ejeCentralY + 2;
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
				bloqueX = ejeCentralX + 5;
				bloqueY = ejeCentralY + 1;
				bloqueZ = ejeCentralZ + 5;
				if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
					puedeGenerarTallo = false;
				}
				if (puedeGenerarTallo) {
					world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
					randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
					if (randomRotacion == 1) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_1"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 2) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_1_r1"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 3) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_1_r2"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 4) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_1_r3"));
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
			bloqueY = ejeCentralY + 2;
			bloqueZ = ejeCentralZ;
			puedeGenerarTallo = true;
			while (bloqueY <= ejeCentralY + 11) {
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
				bloqueX = ejeCentralX + 5;
				bloqueY = ejeCentralY + 1;
				bloqueZ = ejeCentralZ + 5;
				if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
					puedeGenerarTallo = false;
				}
				if (puedeGenerarTallo) {
					world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
					randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
					if (randomRotacion == 1) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_2"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 2) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_2_r1"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 3) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_2_r2"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 4) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_2_r3"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					}
				}
			}
		} else if (randomArbol == 3) {
			ejeCentralX = x - 7;
			ejeCentralY = y;
			ejeCentralZ = z - 7;
			bloqueX = ejeCentralX;
			bloqueY = ejeCentralY + 3;
			bloqueZ = ejeCentralZ;
			puedeGenerarTallo = true;
			while (bloqueY <= ejeCentralY + 14) {
				if (romperBucle) {
					break;
				}
				while (bloqueX <= ejeCentralX + 14) {
					if (romperBucle) {
						break;
					}
					while (bloqueZ <= ejeCentralZ + 14) {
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
				bloqueX = ejeCentralX + 7;
				bloqueY = ejeCentralY + 1;
				bloqueZ = ejeCentralZ + 7;
				if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()
						|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ)).canBeReplaced()) {
					puedeGenerarTallo = false;
				}
				if (puedeGenerarTallo) {
					world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
					randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
					if (randomRotacion == 1) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_3"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 2) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_3_r1"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 3) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_3_r2"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 4) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_3_r3"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					}
				}
			}
		} else if (randomArbol == 4) {
			ejeCentralX = x - 4;
			ejeCentralY = y;
			ejeCentralZ = z - 4;
			bloqueX = ejeCentralX;
			bloqueY = ejeCentralY + 4;
			bloqueZ = ejeCentralZ;
			puedeGenerarTallo = true;
			while (bloqueY <= ejeCentralY + 12) {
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
				bloqueX = ejeCentralX + 4;
				bloqueY = ejeCentralY + 1;
				bloqueZ = ejeCentralZ + 4;
				if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()
						|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 1, bloqueZ)).canBeReplaced()
						|| !(world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 2, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves")))
								&& !world.getBlockState(BlockPos.containing(bloqueX, bloqueY + 2, bloqueZ)).canBeReplaced()) {
					puedeGenerarTallo = false;
				}
				if (puedeGenerarTallo) {
					world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
					randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
					if (randomRotacion == 1) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_4"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 2) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_4_r1"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 3) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_4_r2"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 4) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_4_r3"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					}
				}
			}
		} else if (randomArbol == 5) {
			ejeCentralX = x - 5;
			ejeCentralY = y;
			ejeCentralZ = z - 5;
			bloqueX = ejeCentralX;
			bloqueY = ejeCentralY + 7;
			bloqueZ = ejeCentralZ;
			puedeGenerarTallo = true;
			while (bloqueY <= ejeCentralY + 16) {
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
				bloqueX = ejeCentralX + 5;
				bloqueY = ejeCentralY + 1;
				bloqueZ = ejeCentralZ + 5;
				while (bloqueY <= ejeCentralY + 7) {
					if (!(world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ))).is(BlockTags.create(new ResourceLocation("minecraft:leaves"))) && !world.getBlockState(BlockPos.containing(bloqueX, bloqueY, bloqueZ)).canBeReplaced()) {
						puedeGenerarTallo = false;
						break;
					}
					bloqueY = bloqueY + 1;
				}
				if (puedeGenerarTallo) {
					world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
					randomRotacion = Mth.nextInt(RandomSource.create(), 1, 4);
					if (randomRotacion == 1) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_5"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 2) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_5_r1"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 3) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_5_r2"));
							if (template != null) {
								template.placeInWorld(_serverworld, BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ), BlockPos.containing(ejeCentralX, ejeCentralY, ejeCentralZ),
										new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
							}
						}
					} else if (randomRotacion == 4) {
						if (world instanceof ServerLevel _serverworld) {
							StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("biomas_vanilla_renovados", "cerezo_5_r3"));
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
