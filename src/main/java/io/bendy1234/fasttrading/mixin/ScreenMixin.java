package io.bendy1234.fasttrading.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import io.bendy1234.fasttrading.duck.MerchantScreenHooks;
import net.minecraft.client.gui.screens.Screen;

@Mixin(Screen.class)
public abstract class ScreenMixin {

    @Inject(method = "init", at = @At("TAIL"))
    private void fasttrading$onInit(CallbackInfo ci) {
        if ((Object) this instanceof MerchantScreenHooks hooks) {
            hooks.fasttrading$addSpeedTradeButton();
        }
    }
}
