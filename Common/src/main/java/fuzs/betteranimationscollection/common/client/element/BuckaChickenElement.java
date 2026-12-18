package fuzs.betteranimationscollection.common.client.element;

import com.google.common.collect.Maps;
import fuzs.betteranimationscollection.common.client.model.BuckaChickenModel;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.config.v3.Config;
import net.minecraft.client.model.AdultAndBabyModelPair;
import net.minecraft.client.model.animal.chicken.AdultChickenModel;
import net.minecraft.client.model.animal.chicken.ChickenModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.ChickenRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.ChickenRenderState;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.chicken.ChickenSoundVariants;
import net.minecraft.world.entity.animal.chicken.ChickenVariant;
import org.jspecify.annotations.Nullable;

import java.util.Map;

public class BuckaChickenElement extends SoundBasedElement<Chicken, ChickenRenderState, ChickenModel> {
    @Config(description = "Make bill a lot slimmer so chickens look less like ducks.")
    public boolean slimBill = true;
    @Config(description = "Move head back and forth when chicken is walking.")
    public boolean moveHead = true;
    @Config(name = "wiggle_wattles", description = "Wiggle chin when chicken is walking.")
    public boolean moveWattles = true;
    @Config(name = "flap_wings", description = "Flap wings when chicken is walking.")
    public boolean moveWings = true;
    @Config(description = "Move head back and forth when chicken is walking.")
    @Config.IntRange(min = 1, max = 20)
    public int headAnimationSpeed = 4;
    @Config(description = "Animation swing speed for wattles movement.")
    @Config.IntRange(min = 1, max = 20)
    public int wattlesAnimationSpeed = 5;
    @Config(description = "Animation swing speed of wing flapping.")
    @Config.IntRange(min = 1, max = 20)
    public int wingAnimationSpeed = 3;
    private boolean lastSlimBill = this.slimBill;

    private final ModelLayerLocation animatedChicken;
    private final ModelLayerLocation animatedColdChicken;

    public BuckaChickenElement() {
        super(Chicken.class,
                ChickenRenderState.class,
                AdultChickenModel.class,
                SoundEvents.CHICKEN_SOUNDS.get(ChickenSoundVariants.SoundSet.CLASSIC)
                        .adultSounds()
                        .ambientSound()
                        .orElseThrow()
                        .value());
        this.animatedChicken = this.registerModelLayer("animated_chicken");
        this.animatedColdChicken = this.registerModelLayer("animated_cold_chicken");
    }

    @Override
    protected void setAnimatedModel(LivingEntityRenderer<?, ChickenRenderState, ChickenModel> entityRenderer, EntityRendererProvider.Context context) {
        if (entityRenderer instanceof ChickenRenderer chickenRenderer) {
            chickenRenderer.models = this.bakeModels(context, chickenRenderer.models);
        } else if (entityRenderer instanceof AgeableMobRenderer<?, ?, ?> ageableMobRenderer) {
            this.setAnimatedAgeableModel(ageableMobRenderer,
                    new BuckaChickenModel(context.bakeLayer(this.animatedChicken)));
        }
    }

    private Map<ChickenVariant.ModelType, AdultAndBabyModelPair<ChickenModel>> bakeModels(EntityRendererProvider.Context context, Map<ChickenVariant.ModelType, AdultAndBabyModelPair<ChickenModel>> models) {
        return Maps.newEnumMap(Map.of(ChickenVariant.ModelType.NORMAL,
                new AdultAndBabyModelPair<>(new BuckaChickenModel(context.bakeLayer(this.animatedChicken)),
                        models.get(ChickenVariant.ModelType.NORMAL).babyModel()),
                ChickenVariant.ModelType.COLD,
                new AdultAndBabyModelPair<>(new BuckaChickenModel(context.bakeLayer(this.animatedColdChicken)),
                        models.get(ChickenVariant.ModelType.COLD).babyModel())));
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(this.animatedChicken, BuckaChickenModel::createAnimatedBodyLayer);
        context.registerLayerDefinition(this.animatedColdChicken, BuckaChickenModel::createAnimatedColdBodyLayer);
    }

    @Override
    public void afterConfigReload() {
        super.afterConfigReload();
        if (this.slimBill != this.lastSlimBill) {
            this.lastSlimBill = this.slimBill;
            this.markChanged();
        }
    }
}
