package de.bynks.mixin;

import de.bynks.Bynks;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemMixin {
    @Inject(method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V", at = @At("HEAD"))
    private void bynks$push(LivingEntity e, ItemStack s, ModelTransformationMode mode, boolean left, MatrixStack m, VertexConsumerProvider v, int light, CallbackInfo ci) {
        m.push();
        if (mode.isFirstPerson()) m.scale(Bynks.itemScale, Bynks.itemScale, Bynks.itemScale);
    }

    @Inject(method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V", at = @At("RETURN"))
    private void bynks$pop(LivingEntity e, ItemStack s, ModelTransformationMode mode, boolean left, MatrixStack m, VertexConsumerProvider v, int light, CallbackInfo ci) {
        m.pop();
    }
}
