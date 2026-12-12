package io.github.sh4sh.aomcvisited.mixin;

import java.util.regex.Pattern;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** addRecentChat also feeds command_history.txt and chat log mods like Chat Patches, so returning at HEAD covers all three. */
@Mixin(ChatComponent.class)
public class RecentChatMixin {
	// Any second word starting with "t" counts, so typos like "tokn" are kept out too; token is the only
	// top-level subcommand starting with "t".
	private static final Pattern TOKEN_COMMAND =
			Pattern.compile("^\\s*/?\\s*(visited|webmapper)\\s+t\\S*\\s+\\S", Pattern.CASE_INSENSITIVE);

	@Inject(method = "addRecentChat", at = @At("HEAD"), cancellable = true)
	private void aomcVisited$skipToken(String message, CallbackInfo ci) {
		if (TOKEN_COMMAND.matcher(message).find()) {
			ci.cancel();
		}
	}
}
