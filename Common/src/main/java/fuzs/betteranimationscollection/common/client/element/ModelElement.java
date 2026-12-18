package fuzs.betteranimationscollection.common.client.element;

import fuzs.betteranimationscollection.common.BetterAnimationsCollection;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.client.init.v2.model.ModelLayerFactory;
import fuzs.puzzleslib.common.api.config.v3.Config;
import fuzs.puzzleslib.common.api.config.v3.ConfigCore;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.Entity;
import org.jspecify.annotations.Nullable;

import java.util.function.Function;

public abstract class ModelElement implements ConfigCore, ModelLayerFactory {
    @Config(description = "Enable this animation.")
    public boolean enabled;
    private boolean lastEnabled;
    private boolean markedChanged;

    public ModelElement() {
        this(true);
    }

    public ModelElement(boolean enabled) {
        this.enabled = this.lastEnabled = enabled;
    }

    protected static <T> ContextKey<T> key(String path) {
        return new ContextKey<>(BetterAnimationsCollection.id(path));
    }

    protected void markChanged() {
        this.markedChanged = true;
    }

    public boolean markedChanged() {
        if (this.markedChanged) {
            this.markedChanged = false;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void afterConfigReload() {
        if (this.enabled != this.lastEnabled) {
            this.lastEnabled = this.enabled;
            this.markChanged();
        }
    }

    public final void onApplyModelAnimations(LivingEntityRenderer<?, ?, ?> entityRenderer, EntityRendererProvider.Context context) {
        this.markedChanged = false;
        if (this.enabled) {
            this.applyModelAnimations(entityRenderer, context);
        }
    }

    protected abstract void applyModelAnimations(LivingEntityRenderer<?, ?, ?> entityRenderer, EntityRendererProvider.Context context);

    protected final <S extends LivingEntityRenderState, M extends EntityModel<? super S>> void applyLayerAnimation(LivingEntityRenderer<?, S, M> entityRenderer, EntityRendererProvider.Context context, LayerMutator<S, M> mutator) {
        for (int i = 0; i < entityRenderer.layers.size(); i++) {
            RenderLayer<S, M> animatedRenderLayer = mutator.apply(entityRenderer.layers.get(i));
            if (animatedRenderLayer != null) {
                entityRenderer.layers.set(i, animatedRenderLayer);
                break;
            }
        }
    }

    protected final <S extends LivingEntityRenderState, M extends EntityModel<? super S>> void setAnimatedAgeableModel(AgeableMobRenderer<?, ?, ?> ageableRenderer, M adultModel) {
        ((AgeableMobRenderer<?, S, M>) ageableRenderer).adultModel = adultModel;
    }

    public abstract void onRegisterLayerDefinitions(LayerDefinitionsContext context);

    public void onExtractRenderState(Entity entity, EntityRenderState renderState, float partialTick) {
        // NO-OP
    }

    @Override
    public String modId() {
        return BetterAnimationsCollection.MOD_ID;
    }

    @FunctionalInterface
    protected interface LayerMutator<S extends LivingEntityRenderState, M extends EntityModel<? super S>> extends Function<RenderLayer<S, M>, @Nullable RenderLayer<S, M>> {

    }
}
