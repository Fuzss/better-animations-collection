package fuzs.betteranimationscollection.common.client.element;

import fuzs.betteranimationscollection.common.client.model.PlayfulDoggyModel;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.config.v3.Config;
import net.minecraft.client.model.animal.wolf.AdultWolfModel;
import net.minecraft.client.model.animal.wolf.WolfModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.layers.WolfArmorLayer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.wolf.Wolf;
import org.jspecify.annotations.Nullable;

public class PlayfulDoggyElement extends SingletonModelElement<Wolf, WolfRenderState, WolfModel> {
    public static final float MAX_ROLL_ANIM = 0.15F * Mth.PI;

    @Config(description = "Define tail length.")
    @Config.IntRange(min = 1, max = PlayfulDoggyModel.WOLF_TAIL_LENGTH)
    public int tailLength = PlayfulDoggyModel.WOLF_TAIL_LENGTH;
    @Config(description = "Make wolf tail fluffy.")
    public boolean fluffyTail = true;
    @Config(description = "Animation swing speed for tail.")
    @Config.IntRange(min = 1, max = 20)
    public int animationSpeed = 5;
    @Config(name = "sitting_behaviour", description = {
            "Pose and behaviour when sitting.",
            "By default makes wolves lie down instead, and roll over when a nearby player is holding a piece meat."
    })
    public SittingAnim sittingAnim = SittingAnim.LIE_DOWN_AND_BEG_FOR_MEAT;
    private boolean lastFluffyTail = this.fluffyTail;

    private final ModelLayerLocation animatedWolf;
    private final ModelLayerLocation animatedWolfArmor;

    public PlayfulDoggyElement() {
        super(Wolf.class, WolfRenderState.class, AdultWolfModel.class);
        this.animatedWolf = this.registerModelLayer("animated_wolf");
        this.animatedWolfArmor = this.registerModelLayer("animated_wolf", "armor");
    }

    @Override
    protected void setAnimatedModel(LivingEntityRenderer<?, WolfRenderState, WolfModel> entityRenderer, EntityRendererProvider.Context context) {
        if (entityRenderer instanceof AgeableMobRenderer<?, ?, ?> ageableMobRenderer) {
            this.setAnimatedAgeableModel(ageableMobRenderer,
                    new PlayfulDoggyModel(context.bakeLayer(this.animatedWolf)));
        }
    }

    @Override
    protected @Nullable RenderLayer<WolfRenderState, WolfModel> getAnimatedLayer(RenderLayer<WolfRenderState, WolfModel> renderLayer, LivingEntityRenderer<?, WolfRenderState, WolfModel> entityRenderer, EntityRendererProvider.Context context) {
        if (renderLayer instanceof WolfArmorLayer wolfArmorLayer) {
            wolfArmorLayer.adultModel = new PlayfulDoggyModel(context.bakeLayer(this.animatedWolfArmor));
            return wolfArmorLayer;
        } else {
            return super.getAnimatedLayer(renderLayer, entityRenderer, context);
        }
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(this.animatedWolf,
                () -> LayerDefinition.create(PlayfulDoggyModel.createAnimatedBodyLayer(CubeDeformation.NONE), 64, 32));
        context.registerLayerDefinition(this.animatedWolfArmor,
                () -> LayerDefinition.create(PlayfulDoggyModel.createAnimatedBodyLayer(new CubeDeformation(0.2F)),
                        64,
                        32));
    }

    public float getRollAnimScale(WolfRenderState renderState) {
        if (renderState.isSitting && this.sittingAnim.rollOver()) {
            if (this.sittingAnim.begForMeat()) {
                return renderState.headRollAngle >= 1.0E-4F ? renderState.headRollAngle / MAX_ROLL_ANIM : 0.0F;
            } else {
                return 1.0F;
            }
        } else {
            return 0.0F;
        }
    }

    @Override
    public void afterConfigReload() {
        super.afterConfigReload();
        if (this.fluffyTail != this.lastFluffyTail) {
            this.lastFluffyTail = this.fluffyTail;
            this.markChanged();
        }
    }

    public enum SittingAnim {
        VANILLA,
        LIE_DOWN,
        ROLL_OVER,
        LIE_DOWN_AND_BEG_FOR_MEAT;

        public boolean lieDown() {
            return this != VANILLA;
        }

        public boolean rollOver() {
            return this == ROLL_OVER || this == LIE_DOWN_AND_BEG_FOR_MEAT;
        }

        public boolean begForMeat() {
            return this == LIE_DOWN_AND_BEG_FOR_MEAT;
        }
    }
}
