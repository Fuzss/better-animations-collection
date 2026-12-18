package fuzs.betteranimationscollection.common.client.element;

import fuzs.betteranimationscollection.common.client.model.MagmaCubeBurgerModel;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.monster.slime.MagmaCubeModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.SlimeRenderState;
import net.minecraft.world.entity.monster.cubemob.MagmaCube;

public class MagmaCubeBurgerElement extends SingletonModelElement<MagmaCube, SlimeRenderState, MagmaCubeModel> {
    private final ModelLayerLocation animatedMagmaCube;

    public MagmaCubeBurgerElement() {
        super(MagmaCube.class, SlimeRenderState.class, MagmaCubeModel.class);
        this.animatedMagmaCube = this.registerModelLayer("animated_magma_cube");
    }

    @Override
    protected void setAnimatedModel(LivingEntityRenderer<?, SlimeRenderState, MagmaCubeModel> entityRenderer, EntityRendererProvider.Context context) {
        entityRenderer.model = new MagmaCubeBurgerModel(context.bakeLayer(this.animatedMagmaCube));
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(this.animatedMagmaCube, MagmaCubeModel::createBodyLayer);
    }
}
