package com.example.treeapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.treeapp.models.Node
import com.example.treeapp.ui.screens.NodeListScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    rootNode: Node,
    getNodeById: (String) -> Node?,
    onTreeChanged: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = "node/${rootNode.id}"
    ) {
        composable("node/{nodeId}") { backStackEntry ->
            val nodeId = backStackEntry.arguments?.getString("nodeId") ?: rootNode.id
            val currentNode = getNodeById(nodeId) ?: rootNode

            NodeListScreen(
                currentNode = currentNode,
                onNodeClick = { child ->
                    navController.navigate("node/${child.id}")
                },
                onAddNode = {
                    val newNode = Node.create(childOf = currentNode)
                    currentNode.children.add(newNode)
                    onTreeChanged()

                    // ✅ إعادة الدخول لنفس الصفحة لعرض الطفل المضاف
                    navController.navigate("node/${currentNode.id}") {
                        popUpTo("node/${currentNode.id}") { inclusive = true }
                    }
                },
                onDeleteNode = { nodeToDelete ->
                    val parent = Node.findById(rootNode, nodeToDelete.parentId)
                    if (parent != null) {
                        parent.children.removeIf { it.id == nodeToDelete.id }
                        onTreeChanged()

                        // ✅ رجوع إلى الأب بعد الحذف
                        navController.navigate("node/${parent.id}") {
                            popUpTo("node/${nodeToDelete.id}") { inclusive = true }
                        }
                    }
                }
            )
        }
    }
}
