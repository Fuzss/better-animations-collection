package fuzs.betteranimationscollection.common.client.element;

import fuzs.betteranimationscollection.common.client.model.SquidTentaclesModel;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.client.renderer.v2.RenderStateExtraData;
import fuzs.puzzleslib.common.api.config.v3.Config;
import net.minecraft.client.model.animal.squid.SquidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.SquidRenderState;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.animal.squid.Squid;
import net.minecraft.world.phys.Vec3;

public class SquidTentaclesElement extends SingletonModelElement<Squid, SquidRenderState, SquidModel> {
    public static final ContextKey<Vec3> DELTA_MOVEMENT_PROPERTY = key("delta_movement");

    @Config(description = "Define length for squid tentacles.")
    @Config.IntRange(min = 1, max = SquidTentaclesModel.SQUID_TENTACLES_LENGTH)
    public int tentaclesLength = SquidTentaclesModel.SQUID_TENTACLES_LENGTH;

    private final ModelLayerLocation animatedSquid;

    public SquidTentaclesElement() {
        super(Squid.class, SquidRenderState.class, SquidModel.class);
        this.animatedSquid = this.registerModelLayer("animated_squid");
    }

    @Override
    protected void setAnimatedModel(LivingEntityRenderer<?, SquidRenderState, SquidModel> entityRenderer, EntityRendererProvider.Context context) {
        if (entityRenderer instanceof AgeableMobRenderer<?, ?, ?> ageableMobRenderer) {
            this.setAnimatedAgeableModel(ageableMobRenderer,
                    new SquidTentaclesModel(context.bakeLayer(this.animatedSquid)));
        }
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(this.animatedSquid, SquidTentaclesModel::createAnimatedBodyLayer);
    }

    @Override
    protected void extractRenderState(Squid entity, SquidRenderState renderState, float partialTick) {
        super.extractRenderState(entity, renderState, partialTick);
        RenderStateExtraData.set(renderState, DELTA_MOVEMENT_PROPERTY, entity.getDeltaMovement());
    }
}
