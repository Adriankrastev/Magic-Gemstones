package name.modid

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.ItemStack

object ModCreativeTabs {
    val MAGIC_GEMSTONES_KEY: ResourceKey<CreativeModeTab> = ResourceKey.create(
        Registries.CREATIVE_MODE_TAB,
        Identifier.fromNamespaceAndPath("magic-gemstones", "magic_gemstones_tab")
    )

    val MAGIC_GEMSTONES_TAB: CreativeModeTab = Registry.register(
        BuiltInRegistries.CREATIVE_MODE_TAB,
        MAGIC_GEMSTONES_KEY,
        FabricCreativeModeTab.builder()
            .icon { ItemStack(ModItems.RUBY) }
            .title(Component.translatable("itemGroup.magic-gemstones.main"))
            .displayItems { _, output ->
                output.accept(ModItems.RUBY)
            }
            .build()
    )

    fun initialize() {
        // Forces the object to load and register the tab
    }
}
