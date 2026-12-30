package moduifixes.mixin;

import moduifixes.WikiPages;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "org.exodusstudio.stellaris.common.network.packets.SyncWiki")
public abstract class StellarisSyncMixin {
    @Inject(method = "lambda$handle$0", at = @At("TAIL"))
    private static void moduifixes$localize(CallbackInfo ci) {
        WikiPages.synced();
    }
}
