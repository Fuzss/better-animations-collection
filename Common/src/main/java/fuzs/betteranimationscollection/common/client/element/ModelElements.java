package fuzs.betteranimationscollection.common.client.element;

import fuzs.betteranimationscollection.common.BetterAnimationsCollection;
import fuzs.betteranimationscollection.common.config.ClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.EntityType;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class ModelElements {
    private static final ResourceKey<Registry<ModelElement>> RESOURCE_KEY = ResourceKey.createRegistryKey(
            ClientRegistries.ROOT_REGISTRY_NAME,
            BetterAnimationsCollection.id("model_element"));
    private static final Map<ResourceKey<ModelElement>, Holder<ModelElement>> MODEL_ELEMENTS = new LinkedHashMap<>();
    public static final Holder<SnowGolemStickElement> ANIMATED_SNOW_MAN_STICK = register("animated_snow_man_stick",
            SnowGolemStickElement::new);
    public static final Holder<FlailingEndermanElement> ARM_FLAILING_ENDERMAN = register("arm_flailing_enderman",
            FlailingEndermanElement::new);
    public static final Holder<HumanoidKneesElement> BENDING_HUMANOID_KNEES = register("bending_humanoid_knees",
            HumanoidKneesElement::new);
    public static final Holder<BuckaChickenElement> BUCKA_BUCKA_CHICKEN = register("bucka_bucka_chicken",
            BuckaChickenElement::new);
    public static final Holder<CatTailElement> CURLY_CAT_TAIL = register("curly_cat_tail", CatTailElement::new);
    public static final Holder<FamiliarHorseElement> FAMILIAR_HORSE = register("familiar_horse",
            FamiliarHorseElement::new);
    public static final Holder<OcelotTailElement> FLOWY_OCELOT_TAIL = register("flowy_ocelot_tail",
            OcelotTailElement::new);
    public static final Holder<JigglySlimeElement> JIGGLY_LIQUIDY_SLIME = register("jiggly_liquidy_slime",
            JigglySlimeElement::new);
    public static final Holder<KneelingSheepElement> KNEELING_SHEEP = register("kneeling_sheep",
            KneelingSheepElement::new);
    public static final Holder<MagmaCubeBurgerElement> MAGMA_CUBE_BURGER = register("magma_cube_burger",
            MagmaCubeBurgerElement::new);
    public static final Holder<OinkyPigElement> OINKY_PIG = register("oinky_pig", OinkyPigElement::new);
    public static final Holder<PlayfulDoggyElement> PLAYFUL_DOGGY = register("playful_doggy", PlayfulDoggyElement::new);
    public static final Holder<SpiderKneesElement> SPIDER_KNEES = register("spider_knees", SpiderKneesElement::new);
    public static final Holder<SpitfulLlamaElement> SPITFUL_LLAMA = register("spitful_llama", SpitfulLlamaElement::new);
    public static final Holder<SquidTentaclesElement> SQUIGGLY_SQUID_TENTACLES = register("squiggly_squid_tentacles",
            SquidTentaclesElement::new);
    public static final Holder<GhastTentaclesElement> WIGGLY_GHAST_TENTACLES = register("wiggly_ghast_tentacles",
            GhastTentaclesElement::new);
    public static final Holder<IronGolemNoseElement> WIGGLY_IRON_GOLEM_NOSE = register("wiggly_iron_golem_nose",
            IronGolemNoseElement::new);
    public static final Holder<VillagerNoseElement> WIGGLY_VILLAGER_NOSE = register("wiggly_villager_nose",
            VillagerNoseElement::new);
    public static final Holder<CowUdderElement> WOBBLY_COW_UDDER = register("wobbly_cow_udder", CowUdderElement::new);
    public static final Holder<WobblyCreeperElement> WOBBLY_CREEPER = register("wobbly_creeper",
            WobblyCreeperElement::new);

    private ModelElements() {
        // NO-OP
    }

    private static <T extends ModelElement> Holder<T> register(String path, Supplier<T> factory) {
        ResourceKey<ModelElement> key = ResourceKey.create(RESOURCE_KEY, BetterAnimationsCollection.id(path));
        Holder<T> holder = Holder.direct(factory.get());
        MODEL_ELEMENTS.put(key, (Holder<ModelElement>) holder);
        return holder;
    }

    public static void forEach(Consumer<Holder<ModelElement>> consumer) {
        MODEL_ELEMENTS.values().forEach(consumer);
    }

    public static void buildAnimatedModels(boolean mustBeChanged) {
        if (!mustBeChanged || MODEL_ELEMENTS.values()
                .stream()
                .map(Holder::value)
                .anyMatch(ModelElement::markedChanged)) {
            Minecraft.getInstance().reloadResourcePacks();
        }
    }

    public static Map<ResourceKey<ModelElement>, Holder<ModelElement>> getModelElements() {
        return Collections.unmodifiableMap(MODEL_ELEMENTS);
    }

    @SuppressWarnings("ConstantValue")
    public static void applyAnimatedModels(ResourceManager resourceManager) {
        Map<EntityType<?>, EntityRenderer<?, ?>> entityRenderers = Minecraft.getInstance()
                .getEntityRenderDispatcher().renderers;
        EntityRendererProvider.Context context = getEntitiesContext(resourceManager);
        for (Map.Entry<EntityType<?>, EntityRenderer<?, ?>> entry : entityRenderers.entrySet()) {
            if (!BetterAnimationsCollection.CONFIG.get(ClientConfig.class).mobBlacklist.contains(entry.getKey())
                    && entry.getValue() instanceof LivingEntityRenderer<?, ?, ?> entityRenderer
                    && entityRenderer.getModel() != null) {
                for (Map.Entry<ResourceKey<ModelElement>, Holder<ModelElement>> element : MODEL_ELEMENTS.entrySet()) {
                    try {
                        element.getValue().value().onApplyModelAnimations(entityRenderer, context);
                    } catch (Exception exception) {
                        BetterAnimationsCollection.LOGGER.warn("Failed to apply model animations for '{}'",
                                element.getKey(),
                                exception);
                    }
                }
            }
        }
    }

    private static EntityRendererProvider.Context getEntitiesContext(ResourceManager resourceManager) {
        Minecraft minecraft = Minecraft.getInstance();
        return new EntityRendererProvider.Context(minecraft.getEntityRenderDispatcher(),
                minecraft.getEntityRenderDispatcher().blockModelResolver,
                minecraft.getItemModelResolver(),
                minecraft.getMapRenderer(),
                resourceManager,
                minecraft.getEntityModels(),
                minecraft.getEntityRenderDispatcher().equipmentAssets,
                minecraft.getAtlasManager(),
                minecraft.font,
                minecraft.playerSkinRenderCache(),
                minecraft.getPalettedTextureManager());
    }
}
