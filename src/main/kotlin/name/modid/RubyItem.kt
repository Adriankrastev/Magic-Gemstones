package name.modid

import net.minecraft.server.level.ServerLevel
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.EntityTypes
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.level.ClipContext
import net.minecraft.world.level.Level
import net.minecraft.world.phys.HitResult
import net.minecraft.world.entity.EntitySpawnReason
import net.minecraft.world.entity.LightningBolt

class RubyItem(properties: Properties) : Item(properties) {

    override fun use(level: Level, player: Player, hand: InteractionHand): InteractionResult {
        // 1. Only spawn entities on the server side (prevents ghost lightning)
        if (level is ServerLevel) {
            // 2. Raycast up to 30 blocks where the player is looking
            val hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.NONE)
            val targetPos = if (hitResult.type == HitResult.Type.BLOCK) {
                hitResult.location
            } else {
                // Fallback: 15 blocks straight ahead if looking at the sky
                player.eyePosition.add(player.lookAngle.scale(15.0))
            }

            // 3. Create and spawn the lightning bolt
            val bolt: LightningBolt? = EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED)
            if (bolt != null) {
                bolt.snapTo(targetPos.x, targetPos.y, targetPos.z)
                level.addFreshEntity(bolt)
            }

            // 4. Add a 2-second (40 ticks) cooldown so it can't be spammed
            player.cooldowns.addCooldown(player.getItemInHand(hand), 40)
        }

        return InteractionResult.SUCCESS
    }
}
