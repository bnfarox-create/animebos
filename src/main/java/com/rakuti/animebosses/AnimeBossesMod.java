package com.rakuti.animebosses;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class AnimeBossesMod implements ModInitializer {
    public static final String MOD_ID = "animebosses";

    // --- ÖZEL EŞYALAR ---
    // Yosaku Ituro'nun En İyi Katanası
    public static final Item ITURO_KATANA = registerItem("ituro_katana",
            new SwordItem(ToolMaterials.NETHERITE, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ToolMaterials.NETHERITE, 14, -2.0f))));

    // Yosaku Ituro'nun Sweatshirt'ü (Hız I + Dayanıklılık/Direnç I verir)
    public static final Item ITURO_SWEATSHIRT = registerItem("ituro_sweatshirt",
            new IturoSweatshirtItem(ArmorMaterials.NETHERITE, ArmorItem.Type.CHESTPLATE, new Item.Settings().maxCount(1)));

    // Blox Fruits: Rubber Meyvesi
    public static final Item RUBBER_FRUIT = registerItem("rubber_fruit",
            new RubberFruitItem(new Item.Settings().maxCount(16)));

    // Blox Fruits: Su Kung Fu Eldiveni
    public static final Item WATER_KUNG_FU = registerItem("water_kung_fu",
            new WaterKungFuItem(new Item.Settings().maxCount(1)));

    // Saturo Atachi'nin Yayı
    public static final Item ATACHI_BOW = registerItem("atachi_bow",
            new BowItem(new Item.Settings().maxDamage(650)));

    // --- BOSS VARLIKLARI ---
    public static final EntityType<YosakuIturoEntity> YOSAKU_ITURO = Registry.register(
            Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "yosaku_ituro"),
            EntityType.Builder.create(YosakuIturoEntity::new, SpawnGroup.MONSTER).dimensions(0.7f, 2.1f).build()
    );

    public static final EntityType<ItachiYoshidoEntity> ITACHI_YOSHIDO = Registry.register(
            Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "itachi_yoshido"),
            EntityType.Builder.create(ItachiYoshidoEntity::new, SpawnGroup.MONSTER).dimensions(0.6f, 1.95f).build()
    );

    public static final EntityType<PonkeyGuffyEntity> PONKEY_GUFFY = Registry.register(
            Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "ponkey_guffy"),
            EntityType.Builder.create(PonkeyGuffyEntity::new, SpawnGroup.MONSTER).dimensions(0.6f, 1.95f).build()
    );

    public static final EntityType<SaturoAtachiEntity> SATURO_ATACHI = Registry.register(
            Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "saturo_atachi"),
            EntityType.Builder.create(SaturoAtachiEntity::new, SpawnGroup.MONSTER).dimensions(0.6f, 1.95f).build()
    );

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(YOSAKU_ITURO, YosakuIturoEntity.createBossAttributes());
        FabricDefaultAttributeRegistry.register(ITACHI_YOSHIDO, ItachiYoshidoEntity.createBossAttributes());
        FabricDefaultAttributeRegistry.register(PONKEY_GUFFY, PonkeyGuffyEntity.createBossAttributes());
        FabricDefaultAttributeRegistry.register(SATURO_ATACHI, SaturoAtachiEntity.createBossAttributes());
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }
}
