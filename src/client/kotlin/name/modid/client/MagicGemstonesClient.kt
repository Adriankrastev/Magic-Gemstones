package name.modid.client

import com.mojang.blaze3d.platform.InputConstants
import name.modid.RubyAbilityPayload
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking
import net.minecraft.client.KeyMapping

object MagicGemstonesClient : ClientModInitializer {
	private lateinit var rubyAbilityKey: KeyMapping

	override fun onInitializeClient() {
		rubyAbilityKey = KeyMappingHelper.registerKeyMapping(
			KeyMapping(
				"key.magic-gemstones.ruby_ability",
				InputConstants.Type.KEYBOARD,
				InputConstants.KEY_R,
				KeyMapping.Category.MISC
			)
		)
		ClientTickEvents.END_CLIENT_TICK.register { _ ->
			while (rubyAbilityKey.consumeClick()) {
				ClientPlayNetworking.send(RubyAbilityPayload)
			}
		}
	}
}
