package fuzs.betteranimationscollection.common.client.element;

import com.google.common.collect.Maps;
import fuzs.betteranimationscollection.common.client.model.CowUdderModel;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.config.v3.Config;
import net.minecraft.client.model.AdultAndBabyModelPair;
import net.minecraft.client.model.animal.cow.CowModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.CowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.CowRenderState;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.animal.cow.CowVariant;

import java.util.Map;

public class CowUdderElement extends SingletonModelElement<Cow, CowRenderState, CowModel> {
    @Config(description = "Animation swing speed of utter when the cow is walking.")
    @Config.IntRange(min = 1, max = 20)
    public int animationSpeed = 5;
    @Config(description = "Render tiny nipples on a cow's utter.")
    public boolean showNipples = true;
    @Config(description = "Should calves show an utter.")
    public boolean calfUtter = false;

    private final ModelLayerLocation animatedCow;
    private final ModelLayerLocation animatedColdCow;
    private final ModelLayerLocation animatedWarmCow;

    public CowUdderElement() {
        super(Cow.class, CowRenderState.class, CowModel.class);
        this.animatedCow = this.registerModelLayer("animated_cow");
        this.animatedColdCow = this.registerModelLayer("animated_cold_cow");
        this.animatedWarmCow = this.registerModelLayer("animated_warm_cow");
    }

    @Override
    protected void setAnimatedModel(LivingEntityRenderer<?, CowRenderState, CowModel> entityRenderer, EntityRendererProvider.Context context) {
        if (entityRenderer instanceof CowRenderer cowRenderer) {
            cowRenderer.models = this.bakeModels(context, cowRenderer.models);
        } else if (entityRenderer instanceof AgeableMobRenderer<?, ?, ?> ageableMobRenderer) {
            this.setAnimatedAgeableModel(ageableMobRenderer, new CowUdderModel(context.bakeLayer(this.animatedCow)));
        }
    }

    private Map<CowVariant.ModelType, AdultAndBabyModelPair<CowModel>> bakeModels(EntityRendererProvider.Context context, Map<CowVariant.ModelType, AdultAndBabyModelPair<CowModel>> models) {
        return Maps.newEnumMap(Map.of(CowVariant.ModelType.NORMAL,
                new AdultAndBabyModelPair<>(new CowUdderModel(context.bakeLayer(this.animatedCow)),
                        models.get(CowVariant.ModelType.NORMAL).babyModel()),
                CowVariant.ModelType.WARM,
                new AdultAndBabyModelPair<>(new CowUdderModel(context.bakeLayer(this.animatedWarmCow)),
                        models.get(CowVariant.ModelType.WARM).babyModel()),
                CowVariant.ModelType.COLD,
                new AdultAndBabyModelPair<>(new CowUdderModel(context.bakeLayer(this.animatedColdCow)),
                        models.get(CowVariant.ModelType.COLD).babyModel())));
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(this.animatedCow, CowUdderModel::createAnimatedBodyLayer);
        context.registerLayerDefinition(this.animatedColdCow, CowUdderModel::createAnimatedColdBodyLayer);
        context.registerLayerDefinition(this.animatedWarmCow, CowUdderModel::createAnimatedWarmBodyLayer);
    }
}
