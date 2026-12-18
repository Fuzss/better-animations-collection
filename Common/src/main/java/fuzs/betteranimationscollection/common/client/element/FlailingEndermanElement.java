package fuzs.betteranimationscollection.common.client.element;

import fuzs.betteranimationscollection.common.client.model.FlailingEndermanModel;
import fuzs.betteranimationscollection.common.client.renderer.entity.layers.FlailingCarriedBlockLayer;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.config.v3.Config;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.monster.enderman.EndermanModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.CarriedBlockLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.EndermanRenderState;
import net.minecraft.world.entity.monster.Enderman;
import org.jspecify.annotations.Nullable;

public class FlailingEndermanElement extends SingletonModelElement<Enderman, EndermanRenderState, EndermanModel<EndermanRenderState>> {
    @Config(description = "Animation swing speed for arms.")
    @Config.IntRange(min = 1, max = 20)
    public int animationSpeed = 5;
    @Config(name = "fail_while_carrying", description = "Flail arms while carrying a block.")
    public boolean whileCarrying = true;

    private final ModelLayerLocation animatedEnderman;

    public FlailingEndermanElement() {
        super(Enderman.class,
                EndermanRenderState.class,
                (Class<EndermanModel<EndermanRenderState>>) (Class<?>) EndermanModel.class);
        this.animatedEnderman = this.registerModelLayer("animated_enderman");
    }

    @Override
    protected void setAnimatedModel(LivingEntityRenderer<?, EndermanRenderState, EndermanModel<EndermanRenderState>> entityRenderer, EntityRendererProvider.Context context) {
        entityRenderer.model = new FlailingEndermanModel(context.bakeLayer(this.animatedEnderman));
    }

    @Override
    protected @Nullable RenderLayer<EndermanRenderState, EndermanModel<EndermanRenderState>> getAnimatedLayer(RenderLayer<EndermanRenderState, EndermanModel<EndermanRenderState>> renderLayer, LivingEntityRenderer<?, EndermanRenderState, EndermanModel<EndermanRenderState>> entityRenderer, EntityRendererProvider.Context context) {
        if (renderLayer instanceof CarriedBlockLayer) {
            return new FlailingCarriedBlockLayer(entityRenderer);
        } else {
            return super.getAnimatedLayer(renderLayer, entityRenderer, context);
        }
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(this.animatedEnderman, FlailingEndermanModel::createAnimatedBodyLayer);
    }
}
