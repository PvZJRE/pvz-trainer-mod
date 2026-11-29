package io.github.pvzjre.trainermod.mixin;

import io.github.pvzjre.portable.sexy.WidgetManager;
import io.github.pvzjre.trainermod.TrainerMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 修改器热键的全局入口：WidgetManager.keyDown（WidgetManager.cpp:769）是所有按键
 * （主菜单/棋盘/各对话框焦点）的必经键路由，路由前把绑定键转给修改器——热键
 * （默认 F12）开关修改器窗口；排除页（选关页等）与快捷键捕获中不触发。
 */
@Mixin(WidgetManager.class)
public class TrainerWidgetManagerMixin {

    @Inject(method = "keyDown(I)Z", at = @At("HEAD"), cancellable = true)
    private void trainermod$onGlobalKeyDown(int theKey, CallbackInfoReturnable<Boolean> cir) {
        if (TrainerMod.onGlobalKeyDown(theKey)) {
            cir.setReturnValue(true); // 按键已消费：keyDown 直接返回，不再路由给焦点控件
        }
    }
}
