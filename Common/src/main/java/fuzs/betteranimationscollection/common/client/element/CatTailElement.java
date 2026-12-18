package fuzs.betteranimationscollection.common.client.element;

import fuzs.betteranimationscollection.common.client.model.CatTailModel;
import fuzs.betteranimationscollection.common.client.model.OcelotTailModel;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.config.v3.Config;
import net.minecraft.client.model.animal.feline.AbstractFelineModel;
import net.minecraft.client.model.animal.feline.AdultCatModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.CatCollarLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.CatRenderState;
import net.minecraft.world.entity.animal.feline.Cat;
import org.jspecify.annotations.Nullable;

public class CatTailElement extends SingletonModelElement<Cat, CatRenderState, AbstractFelineModel<CatRenderState>> {
    @Config(description = "Define tail length.")
    @Config.IntRange(min = 1, max = OcelotTailModel.OCELOT_TAIL_LENGTH)
    public int tailLength = OcelotTailModel.OCELOT_TAIL_LENGTH;
    @Config(description = "Animation swing speed for tail.")
    @Config.IntRange(min = 1, max = 20)
    public int animationSpeed = 7;

    private final ModelLayerLocation animatedCat;
    private final ModelLayerLocation animatedCatCollar;

    public CatTailElement() {
        super(Cat.class, CatRenderState.class, AdultCatModel.class);
        this.animatedCat = this.registerModelLayer("animated_cat");
        this.animatedCatCollar = this.registerModelLayer("animated_cat", "collar");
    }

    @Override
    protected void setAnimatedModel(LivingEntityRenderer<?, CatRenderState, AbstractFelineModel<CatRenderState>> entityRenderer, EntityRendererProvider.Context context) {
        if (entityRenderer instanceof AgeableMobRenderer<?, ?, ?> ageableMobRenderer) {
            this.setAnimatedAgeableModel(ageableMobRenderer, new CatTailModel(context.bakeLayer(this.animatedCat)));
        }
    }

    @Override
    protected @Nullable RenderLayer<CatRenderState, AbstractFelineModel<CatRenderState>> getAnimatedLayer(RenderLayer<CatRenderState, AbstractFelineModel<CatRenderState>> renderLayer, LivingEntityRenderer<?, CatRenderState, AbstractFelineModel<CatRenderState>> entityRenderer, EntityRendererProvider.Context context) {
        if (renderLayer instanceof CatCollarLayer catCollarLayer) {
            catCollarLayer.adultModel = new CatTailModel(context.bakeLayer(this.animatedCatCollar));
            return catCollarLayer;
        } else {
            return super.getAnimatedLayer(renderLayer, entityRenderer, context);
        }
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(this.animatedCat,
                () -> OcelotTailModel.createAnimatedBodyMesh(CubeDeformation.NONE));
        context.registerLayerDefinition(this.animatedCatCollar,
                () -> OcelotTailModel.createAnimatedBodyMesh(new CubeDeformation(0.01F)));
    }
}
