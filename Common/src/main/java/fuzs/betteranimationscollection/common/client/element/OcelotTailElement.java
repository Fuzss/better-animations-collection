package fuzs.betteranimationscollection.common.client.element;

import fuzs.betteranimationscollection.common.client.model.OcelotTailModel;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.config.v3.Config;
import net.minecraft.client.model.animal.feline.AbstractFelineModel;
import net.minecraft.client.model.animal.feline.AdultOcelotModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.FelineRenderState;
import net.minecraft.world.entity.animal.feline.Ocelot;

public class OcelotTailElement extends SingletonModelElement<Ocelot, FelineRenderState, AbstractFelineModel<FelineRenderState>> {
    @Config(description = "Define tail length.")
    @Config.IntRange(min = 1, max = OcelotTailModel.OCELOT_TAIL_LENGTH)
    public int tailLength = OcelotTailModel.OCELOT_TAIL_LENGTH;
    @Config(description = "Animation swing speed for tail.")
    @Config.IntRange(min = 1, max = 20)
    public int animationSpeed = 7;

    private final ModelLayerLocation animatedOcelot;

    public OcelotTailElement() {
        super(Ocelot.class, FelineRenderState.class, AdultOcelotModel.class);
        this.animatedOcelot = this.registerModelLayer("animated_ocelot");
    }

    @Override
    protected void setAnimatedModel(LivingEntityRenderer<?, FelineRenderState, AbstractFelineModel<FelineRenderState>> entityRenderer, EntityRendererProvider.Context context) {
        if (entityRenderer instanceof AgeableMobRenderer<?, ?, ?> ageableMobRenderer) {
            this.setAnimatedAgeableModel(ageableMobRenderer,
                    new OcelotTailModel(context.bakeLayer(this.animatedOcelot)));
        }
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(this.animatedOcelot,
                () -> OcelotTailModel.createAnimatedBodyMesh(CubeDeformation.NONE));
    }
}
