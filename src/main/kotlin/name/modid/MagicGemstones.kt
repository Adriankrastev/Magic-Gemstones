package name.modid

import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking
import net.minecraft.resources.Identifier
import net.minecraft.world.InteractionHand
import org.slf4j.LoggerFactory

object MagicGemstones : ModInitializer {
	const val MOD_ID: String = "magic-gemstones"

	private val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitialize() {
		ModItems.initialize()
		ModCreativeTabs.initialize()
		PayloadTypeRegistry.serverboundPlay().register(RubyAbilityPayload.ID, RubyAbilityPayload.CODEC)
		ServerPlayNetworking.registerGlobalReceiver(RubyAbilityPayload.ID) { _, context ->
			val player = context.player()
			context.server().execute {
				val mainHand = player.getItemInHand(InteractionHand.MAIN_HAND)
				val offHand = player.getItemInHand(InteractionHand.OFF_HAND)
				val stack = when {
					mainHand.item is RubyItem -> mainHand
					offHand.item is RubyItem -> offHand
					else -> return@execute
				}

				val item = stack.item as RubyItem
				if (!player.cooldowns.isOnCooldown(stack)) {
					item.castLightning(player.level(), player)
					player.cooldowns.addCooldown(stack, 40)
				}
			}
		}
		LOGGER.info("Magic Gemstones initialized")
	}

	fun id(path: String): Identifier
		= Identifier.fromNamespaceAndPath(MOD_ID, path)
}
