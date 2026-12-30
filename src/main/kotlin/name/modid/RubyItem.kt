package name.modid

import net.minecraft.server.level.ServerLevel
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.EntitySpawnReason
import net.minecraft.world.entity.EntityTypes
import net.minecraft.world.entity.LightningBolt
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.level.ClipContext
import net.minecraft.world.level.Level
import net.minecraft.world.phys.HitResult

class RubyItem(properties: Properties) : Item(properties) {

    override fun use(level: Level, player: Player, hand: InteractionHand): InteractionResult {
        if (level is ServerLevel) {
            castLightning(level, player)
            player.cooldowns.addCooldown(player.getItemInHand(hand), 40)
        }

        return InteractionResult.SUCCESS
    }

    fun castLightning(level: ServerLevel, player: Player) {
        val hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.NONE)
        val targetPos = if (hitResult.type == HitResult.Type.BLOCK) {
            hitResult.location
        } else {
            player.eyePosition.add(player.lookAngle.scale(15.0))
        }

        val bolt: LightningBolt? = EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED)
        if (bolt != null) {
            bolt.snapTo(targetPos.x, targetPos.y, targetPos.z)
            level.addFreshEntity(bolt)
        }
    }
}
