package com.example.treeapp.utils

import java.security.MessageDigest

object HashUtils {

    fun generateNodeName(input: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(input.toByteArray())

        // خذ آخر 20 بايت فقط
        val last20Bytes = hashBytes.takeLast(20)

        // حولهم لهيكس سترينج زي Ethereum address
        return last20Bytes.joinToString("") { "%02x".format(it) }
    }
}
