package moduifixes.mixin;

import moduifixes.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** The planet information lines are plain strings joined into markup by this builder and drawn elsewhere. */
@Pseudo
@Mixin(targets = "org.exodusstudio.stellaris.client.screens.components.StellarDownWidget$Builder", remap = false)
public abstract class StellarisInfoMixin {
    @ModifyVariable(method = {
            "addText(Ljava/lang/String;)Lorg/exodusstudio/stellaris/client/screens/components/StellarDownWidget$Builder;",
            "addColoredText"}, at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 0)
    private String moduifixes$translate(String text) {
        return Text.tr(text);
    }
}
