package com.example.treeapp.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.treeapp.models.Node
import com.google.gson.Gson
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

private val Context.dataStore by preferencesDataStore(name = "tree_data")

object TreeRepository {
    private val TREE_KEY = stringPreferencesKey("tree_json")
    private val gson = Gson()

    fun saveTree(context: Context, rootNode: Node) {
        val json = gson.toJson(rootNode)
        runBlocking {
            context.dataStore.edit { prefs ->
                prefs[TREE_KEY] = json
            }
        }
    }

    fun loadTree(context: Context): Node? {
        return runBlocking {
            val prefs = context.dataStore.data.first()
            val json = prefs[TREE_KEY]
            json?.let {
                gson.fromJson(it, Node::class.java)
            }
        }
    }
}
