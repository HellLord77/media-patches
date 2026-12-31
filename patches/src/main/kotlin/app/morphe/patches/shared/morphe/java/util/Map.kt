package app.morphe.patches.shared.morphe.java.util

import kotlin.collections.Map

object Map {
    override fun toString(): String = Map::class.java.descriptorString()
}
