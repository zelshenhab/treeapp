package com.example.treeapp.models

import androidx.compose.runtime.mutableStateListOf
import com.example.treeapp.utils.HashUtils
import java.util.*

data class Node(
    val id: String,
    val name: String,
    val parentId: String?,
    val children: MutableList<Node> = mutableStateListOf()
) {
    companion object {
        fun create(childOf: Node): Node {
            val id = UUID.randomUUID().toString()
            val name = HashUtils.generateNodeName(id)
            return Node(id, name, childOf.id)
        }

        fun findById(current: Node, id: String?): Node? {
            if (current.id == id) return current
            for (child in current.children) {
                val result = findById(child, id)
                if (result != null) return result
            }
            return null
        }
    }
}
