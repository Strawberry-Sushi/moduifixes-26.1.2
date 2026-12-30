package moduifixes.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import moduifixes.Text;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.PlainTextContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

/** Same as ChiselGuideMixin; the page builder is static, so the handler has to be too. */
@Pseudo
@Mixin(targets = "io.github.chiselteam.chisel.guide.manager.HandbookPaginator")
public abstract class ChiselPageMixin {
    @ModifyExpressionValue(method = "paginate", at = {
            @At(value = "INVOKE", target = "Lio/github/chiselteam/chisel/guide/HandbookGuide;title()Lnet/minecraft/network/chat/Component;"),
            @At(value = "INVOKE", target = "Lio/github/chiselteam/chisel/guide/HandbookGuide;description()Lnet/minecraft/network/chat/Component;")})
    private static Component moduifixes$translate(Component original) {
        if (original.getContents() instanceof PlainTextContents plain) {
            String translated = Text.tr(plain.text());
            if (!translated.equals(plain.text())) {
                return Component.literal(translated).withStyle(original.getStyle());
            }
        }
        return original;
    }
}
