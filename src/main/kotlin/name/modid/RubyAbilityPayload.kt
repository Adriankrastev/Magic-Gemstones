package name.modid

import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.resources.Identifier

object RubyAbilityPayload : CustomPacketPayload {
    // 1. Unique ID for this packet
    val ID: CustomPacketPayload.Type<RubyAbilityPayload> = CustomPacketPayload.Type(
        Identifier.fromNamespaceAndPath("magic-gemstones", "ruby_ability")
    )

    val CODEC: StreamCodec<RegistryFriendlyByteBuf, RubyAbilityPayload> =
        StreamCodec.unit(this)

    override fun type(): CustomPacketPayload.Type<out CustomPacketPayload> = ID
}
