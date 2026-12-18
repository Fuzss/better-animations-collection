package fuzs.betteranimationscollection.common.client.element;

import fuzs.betteranimationscollection.common.client.model.GhastTentaclesModel;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.config.v3.Config;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.monster.ghast.GhastModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.GhastRenderState;
import net.minecraft.world.entity.monster.Ghast;

public class GhastTentaclesElement extends SingletonModelElement<Ghast, GhastRenderState, GhastModel> {
    @Config(description = "Define the max length of tentacles.")
    @Config.IntRange(min = 2, max = GhastTentaclesModel.GHAST_MAX_TENTACLES_LENGTH)
    public int maxTentaclesLength = GhastTentaclesModel.GHAST_MAX_TENTACLES_LENGTH;
    @Config(description = "Animation swing speed of tentacles.")
    @Config.IntRange(min = 1, max = 20)
    public int animationSpeed = 5;

    private final ModelLayerLocation animatedGhast;

    public GhastTentaclesElement() {
        super(Ghast.class, GhastRenderState.class, GhastModel.class);
        this.animatedGhast = this.registerModelLayer("animated_ghast");
    }

    @Override
    protected void setAnimatedModel(LivingEntityRenderer<?, GhastRenderState, GhastModel> entityRenderer, EntityRendererProvider.Context context) {
        entityRenderer.model = new GhastTentaclesModel(context.bakeLayer(this.animatedGhast));
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(this.animatedGhast, GhastTentaclesModel::createAnimatedBodyLayer);
    }
}
