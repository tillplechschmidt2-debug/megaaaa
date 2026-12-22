package de.superwelt;

import java.util.*;
import java.util.function.Function;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.*;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.*;
import net.minecraft.item.*;
import net.minecraft.registry.*;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;

public class Superwelt implements ModInitializer {
    public static final List<Item> ITEMS = new ArrayList<>();
    public static final List<EntityType<? extends HuskEntity>> MOBS = new ArrayList<>();

    static Identifier id(String n) { return Identifier.of("superwelt", n); }

    static void item(String n, Function<Item.Settings, Item> f) {
        RegistryKey<Item> k = RegistryKey.of(RegistryKeys.ITEM, id(n));
        ITEMS.add(Registry.register(Registries.ITEM, k, f.apply(new Item.Settings().registryKey(k))));
    }

    static <T extends HuskEntity> void mob(String n, EntityType.EntityFactory<T> f, double hp, double dmg, double speed, double scale, boolean natural) {
        RegistryKey<EntityType<?>> k = RegistryKey.of(RegistryKeys.ENTITY_TYPE, id(n));
        EntityType<T> t = Registry.register(Registries.ENTITY_TYPE, k,
            EntityType.Builder.create(f, SpawnGroup.MONSTER).dimensions(0.6f, 1.95f).build(k));
        FabricDefaultAttributeRegistry.register(t, ZombieEntity.createZombieAttributes()
            .add(EntityAttributes.MAX_HEALTH, hp).add(EntityAttributes.ATTACK_DAMAGE, dmg)
            .add(EntityAttributes.MOVEMENT_SPEED, speed).add(EntityAttributes.SCALE, scale));
        MOBS.add(t);
        item(n + "_spawn_ei", s -> new SpawnEggItem(s.spawnEgg(t)));
        if (natural) {
            SpawnRestriction.register(t, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark);
            BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, t, 15, 1, 2);
        }
    }

    @Override
    public void onInitialize() {
        item("rubin_schwert", s -> new Item(s.sword(ToolMaterial.IRON, 3f, -2.4f)));
        item("smaragd_schwert", s -> new Item(s.sword(ToolMaterial.DIAMOND, 4f, -2.4f)));
        item("feuer_schwert", s -> new Item(s.sword(ToolMaterial.NETHERITE, 5f, -2.4f)));
        item("eis_schwert", s -> new Item(s.sword(ToolMaterial.GOLD, 6f, -2.4f)));
        item("donner_schwert", s -> new Item(s.sword(ToolMaterial.IRON, 7f, -2.4f)));
        item("schatten_schwert", s -> new Item(s.sword(ToolMaterial.DIAMOND, 8f, -2.4f)));
        item("sonnen_schwert", s -> new Item(s.sword(ToolMaterial.NETHERITE, 9f, -2.4f)));
        item("mond_schwert", s -> new Item(s.sword(ToolMaterial.GOLD, 10f, -2.4f)));
        item("drachen_schwert", s -> new Item(s.sword(ToolMaterial.IRON, 11f, -2.4f)));
        item("geister_schwert", s -> new Item(s.sword(ToolMaterial.DIAMOND, 12f, -2.4f)));
        item("gift_schwert", s -> new Item(s.sword(ToolMaterial.NETHERITE, 13f, -2.4f)));
        item("kristall_schwert", s -> new Item(s.sword(ToolMaterial.GOLD, 14f, -2.4f)));
        item("blut_schwert", s -> new Item(s.sword(ToolMaterial.IRON, 15f, -2.4f)));
        item("sturm_schwert", s -> new Item(s.sword(ToolMaterial.DIAMOND, 16f, -2.4f)));
        item("lava_schwert", s -> new Item(s.sword(ToolMaterial.NETHERITE, 17f, -2.4f)));
        item("ozean_schwert", s -> new Item(s.sword(ToolMaterial.GOLD, 18f, -2.4f)));
        item("wald_schwert", s -> new Item(s.sword(ToolMaterial.IRON, 19f, -2.4f)));
        item("sternen_schwert", s -> new Item(s.sword(ToolMaterial.DIAMOND, 20f, -2.4f)));
        item("koenigs_schwert", s -> new Item(s.sword(ToolMaterial.NETHERITE, 21f, -2.4f)));
        item("chaos_schwert", s -> new Item(s.sword(ToolMaterial.GOLD, 22f, -2.4f)));
        item("rubin", Item::new);
        item("saphir", Item::new);
        item("drachenschuppe", Item::new);
        item("schattenkern", Item::new);
        item("feuerstaub", Item::new);
        item("eiskristall", Item::new);
        item("sternsplitter", Item::new);
        item("zahnrad", Item::new);
        item("geisterstoff", Item::new);
        item("titanbarren", Item::new);
        item("mondstein", Item::new);
        item("sonnenstein", Item::new);
        item("runenstein", Item::new);
        item("bosskrone", Item::new);
        item("pizza", s -> new Item(s.food(new FoodComponent.Builder().nutrition(5).saturationModifier(0.8f).build())));
        item("burger", s -> new Item(s.food(new FoodComponent.Builder().nutrition(6).saturationModifier(0.8f).build())));
        item("doener", s -> new Item(s.food(new FoodComponent.Builder().nutrition(7).saturationModifier(0.8f).build())));
        item("eis_am_stiel", s -> new Item(s.food(new FoodComponent.Builder().nutrition(8).saturationModifier(0.8f).build())));
        item("superapfel", s -> new Item(s.food(new FoodComponent.Builder().nutrition(9).saturationModifier(0.8f).build())));
        item("kuchenstueck", s -> new Item(s.food(new FoodComponent.Builder().nutrition(10).saturationModifier(0.8f).build())));
        mob("schattenkrieger", HuskEntity::new, 30, 5, 0.28, 1.1, true);
        mob("riese", HuskEntity::new, 60, 8, 0.2, 2.0, true);
        mob("flitzer", HuskEntity::new, 14, 3, 0.42, 0.7, true);
        mob("steinwaechter", HuskEntity::new, 80, 7, 0.18, 1.3, true);
        mob("giftling", HuskEntity::new, 20, 4, 0.3, 0.6, true);
        mob("raeuberhauptmann", HuskEntity::new, 40, 6, 0.3, 1.2, true);
        mob("feuerkoenig", BossEntity::new, 300, 10, 0.28, 2.5, false);
        mob("eisfuerst", BossEntity::new, 350, 11, 0.25, 2.8, false);
        mob("schattenlord", BossEntity::new, 400, 13, 0.32, 2.2, false);
        mob("titan", BossEntity::new, 600, 16, 0.22, 4.0, false);
        mob("chaoskaiser", BossEntity::new, 800, 20, 0.3, 3.0, false);
        Registry.register(Registries.ITEM_GROUP, id("alles"), FabricItemGroup.builder()
            .icon(() -> new ItemStack(ITEMS.get(0)))
            .displayName(Text.translatable("itemGroup.superwelt"))
            .entries((c, e) -> ITEMS.forEach(e::add)).build());
    }
}
