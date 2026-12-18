package fuzs.betteranimationscollection.common.client;

import fuzs.betteranimationscollection.common.BetterAnimationsCollection;
import fuzs.betteranimationscollection.common.client.element.ModelElement;
import fuzs.betteranimationscollection.common.client.element.ModelElements;
import fuzs.betteranimationscollection.common.client.handler.RemoteSoundHandler;
import fuzs.betteranimationscollection.common.config.ClientConfig;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.client.core.v1.context.ResourcePackReloadListenersContext;
import fuzs.puzzleslib.common.api.client.event.v1.renderer.ExtractEntityRenderStateCallback;
import fuzs.puzzleslib.common.api.event.v1.entity.EntityTickEvents;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;

public class BetterAnimationsCollectionClient implements ClientModConstructor {

    @Override
    public void onConstructMod() {
        registerEventHandlers();
    }

    private static void registerEventHandlers() {
        EntityTickEvents.START.register(RemoteSoundHandler.INSTANCE::onStartEntityTick);
        ExtractEntityRenderStateCallback.EVENT.register((Entity entity, EntityRenderState state, float partialTick) -> {
            ModelElements.forEach((Holder<ModelElement> holder) -> {
                holder.value().onExtractRenderState(entity, state, partialTick);
            });
        });
    }

    @Override
    public void onClientSetup() {
        // add this listener later, so it doesn't interfere with the initial config loading
        BetterAnimationsCollection.CONFIG.getHolder(ClientConfig.class)
                .addCallback(() -> ModelElements.buildAnimatedModels(true));
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        ModelElements.forEach((Holder<ModelElement> holder) -> {
            holder.value().onRegisterLayerDefinitions(context);
        });
    }

    @Override
    public void onAddResourcePackReloadListeners(ResourcePackReloadListenersContext context) {
        context.registerReloadListener(BetterAnimationsCollection.id("animated_models"),
                ModelElements::applyAnimatedModels);
    }
}
