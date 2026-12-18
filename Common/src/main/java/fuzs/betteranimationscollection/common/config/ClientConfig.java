package fuzs.betteranimationscollection.common.config;

import fuzs.betteranimationscollection.common.client.element.*;
import fuzs.puzzleslib.common.api.config.v3.Config;
import fuzs.puzzleslib.common.api.config.v3.ConfigCore;
import fuzs.puzzleslib.common.api.config.v3.serialization.ConfigDataSet;
import fuzs.puzzleslib.common.api.config.v3.serialization.KeyedValueProvider;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;

import java.util.List;

public class ClientConfig implements ConfigCore {
    @Config(description = {
            "This makes a snowman's arm swing when it throws a snowball."
    })
    public final SnowGolemStickElement animatedSnowManStick = ModelElements.ANIMATED_SNOW_MAN_STICK.value();
    @Config(description = {
            "If an enderman is angry it will wave its arms around wildly while chasing its target.",
            "Suits their twisted nature very well."
    })
    public final FlailingEndermanElement armFlailingEnderman = ModelElements.ARM_FLAILING_ENDERMAN.value();
    @Config(description = {
            "This one makes the knees of zombie-like and piglin-like mobs bend when they walk around.",
            "Looks pretty fluid and nice. You'll like it, trust me."
    })
    public final HumanoidKneesElement bendingHumanoidKnees = ModelElements.BENDING_HUMANOID_KNEES.value();
    @Config(description = {
            "This one makes chicken beaks open and close when they cluck.",
            "When they strut their heads move back and forth, the red thing under their beak swings around and their wings flap a little. Just like the real deal!"
    })
    public final BuckaChickenElement buckaBuckaChicken = ModelElements.BUCKA_BUCKA_CHICKEN.value();
    @Config(description = {
            "Takes away the stick tails of the current cats and gives them something nicer instead.",
            "Fully animated flowing tails that move while they stand or run, and even curl around their bodies when they sit."
    })
    public final CatTailElement curlyCatTail = ModelElements.CURLY_CAT_TAIL.value();
    @Config(description = {
            "Makes horses more lively again, just like they used to be in older versions.",
            "Does this by adding back their mouth and knees while staying true to the vanilla model style."
    })
    public final FamiliarHorseElement familiarHorse = ModelElements.FAMILIAR_HORSE.value();
    @Config(description = {
            "Takes away the stick tails of the current ocelots and gives them something nicer instead.",
            "Fully animated flowing tails that move while they stand or run."
    })
    public final OcelotTailElement flowyOcelotTail = ModelElements.FLOWY_OCELOT_TAIL.value();
    @Config(description = {
            "A pleasing visual change; this makes the insides of slimes flow around like liquid.",
            "They splish-splosh about even more when they jump. The eyes, the mouth, and the core itself all move independently."
    })
    public final JigglySlimeElement jigglyLiquidySlime = ModelElements.JIGGLY_LIQUIDY_SLIME.value();
    @Config(description = {
            "This one is pretty kneat. It makes sheep actually bend down to eat grass.",
            "It's no longer just their head lowering, their whole body lowers down to get a sweet sample of that succulent cellulose.",
            "Did you notice their KNEES bend too when they kneel?"
    })
    public final KneelingSheepElement kneelingSheep = ModelElements.KNEELING_SHEEP.value();
    @Config(description = {
            "Adds a custom death animation to magma cubes, which causes their bodies to form into a pile of steamy, delicious hamburger patties when they die.",
            "Unfortunately, you can't eat them because they're way too hot."
    })
    public final MagmaCubeBurgerElement magmaCubeBurger = ModelElements.MAGMA_CUBE_BURGER.value();
    @Config(description = {
            "This makes the udders on cows wobble around when they walk.", "Also makes their udders have nipples."
    })
    public final OinkyPigElement oinkyPig = ModelElements.OINKY_PIG.value();
    @Config(description = {
            "Changes wolf tails to be fluffier and flowier, wagging realistically while they stand and run.",
            "Also makes tamed wolves lie down instead of sitting. Hold up some meat and they'll roll over, too."
    })
    public final PlayfulDoggyElement playfulDoggy = ModelElements.PLAYFUL_DOGGY.value();
    @Config(description = {
            "A truly stunning visual addition. Spiders now finally have the knees they've always dreamed of."
    })
    public final SpiderKneesElement spiderKnees = ModelElements.SPIDER_KNEES.value();
    @Config(description = {
            "This one makes llamas open their mouth when spitting. How have they been doing that before?!"
    })
    public final SpitfulLlamaElement spitfulLlama = ModelElements.SPITFUL_LLAMA.value();
    @Config(description = {
            "Gives a jellyfish-like effect to the swimming animation of squids; generally just makes their tentacles flow more while moving."
    })
    public final SquidTentaclesElement squigglySquidTentacles = ModelElements.SQUIGGLY_SQUID_TENTACLES.value();
    @Config(description = {
            "Divides ghast tentacles into parts and makes them wiggle realistically, like those tentacle monsters you always see at the movies.",
            "Makes them a little more scary, but ultimately nicer to look at."
    })
    public final GhastTentaclesElement wigglyGhastTentacles = ModelElements.WIGGLY_GHAST_TENTACLES.value();
    @Config(description = {
            "A subtle change; this makes iron golems wiggle their big noses whenever they're hurt.",
            "Exactly the same animation as for villagers, except for iron golems!"
    })
    public final IronGolemNoseElement wigglyIronGolemNose = ModelElements.WIGGLY_IRON_GOLEM_NOSE.value();
    @Config(description = {
            "A subtle change; this makes villagers wiggle their big noses whenever they make their iconic sound.",
            "It's a small change, but who doesn't get a kick out of it?"
    })
    public final VillagerNoseElement wigglyVillagerNose = ModelElements.WIGGLY_VILLAGER_NOSE.value();
    @Config(description = {
            "This makes the udders on cows wobble around when they walk.", "Also makes their udders have nipples."
    })
    public final CowUdderElement wobblyCowUdder = ModelElements.WOBBLY_COW_UDDER.value();
    @Config(description = {
            "Remember that one very popular \"TNT\" music video by CaptainSparklez with the really cute wobbly Creeper?",
            "Well, it's in the game now. The full thing, the real deal, exactly like the video."
    })
    public final WobblyCreeperElement wobblyCreeper = ModelElements.WOBBLY_CREEPER.value();
    @Config(name = "mobs_without_animations", description = {
            "Mob variants that shouldn't have any model changes applied to them.", ConfigDataSet.CONFIG_DESCRIPTION
    })
    List<String> mobBlacklistRaw = KeyedValueProvider.asString(Registries.ENTITY_TYPE);
    @Config(description = {
            "Block range for sound detection system to look for a mob that made a certain sound on the server, so the client may play an animation.",
            "The client is not sent an exact position, so the mob's location must be estimated."
    })
    @Config.DoubleRange(min = 0.5, max = 8.0)
    public double soundDetectionRange = 1.5;

    public ConfigDataSet<EntityType<?>> mobBlacklist;

    @Override
    public void afterConfigReload() {
        ConfigDataSet<EntityType<?>> mobBlacklist = ConfigDataSet.from(Registries.ENTITY_TYPE, this.mobBlacklistRaw);
        if (!mobBlacklist.equals(this.mobBlacklist)) {
            boolean initialReload = this.mobBlacklist == null;
            this.mobBlacklist = mobBlacklist;
            if (!initialReload) {
                ModelElements.buildAnimatedModels(false);
            }
        }
    }
}
