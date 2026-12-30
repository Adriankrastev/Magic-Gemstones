package name.modid

import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item

object ModItems {
    val RUBY: Item = register("ruby", ::RubyItem, Item.Properties().stacksTo(1))

    private fun register(
        name: String,
        factory: (Item.Properties) -> Item,
        properties: Item.Properties
    ): Item {
        val id = Identifier.fromNamespaceAndPath("magic-gemstones", name)
        val key = ResourceKey.create(Registries.ITEM, id)
        val item = factory(properties.setId(key))
        return Registry.register(BuiltInRegistries.ITEM, key, item)
    }
    fun initialize() {

    }
}
