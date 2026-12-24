package de.bynks.mixin;

import de.bynks.Bynks;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public class DropMixin {
    @Inject(method = "dropSelectedItem", at = @At("HEAD"), cancellable = true)
    private void bynks$drop(boolean entireStack, CallbackInfoReturnable<Boolean> cir) {
        if (Bynks.dropProtection) cir.setReturnValue(false);
    }
}
