package moduifixes.mixin;

import moduifixes.WikiPages;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Re-applies on opening the wiki, so a language change does not need a rejoin. */
@Pseudo
@Mixin(targets = "org.exodusstudio.stellaris.client.screens.tablet.application.wiki.WikiApplicationScreen")
public abstract class StellarisScreenMixin {
    @Inject(method = "init", at = @At("HEAD"))
    private void moduifixes$localize(CallbackInfo ci) {
        WikiPages.apply();
    }
}
