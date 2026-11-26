// Copyright 2026 The Wayfinder Authors
// SPDX-License-Identifier: Apache-2.0

package com.droid.wayfinder.security

import com.droid.wayfinder.data.DriveRestFileSystem
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.io.File
import java.io.IOException

class ReleaseConfigSecurityTest {
    @Test
    fun driveRestAuthFailureDoesNotLeakDeveloperKeySha1() {
        val fs = DriveRestFileSystem(context = null)
        try {
            fs.getToken("user@example.com")
            fail("Expected IOException when AccountManager is unavailable")
        } catch (e: IOException) {
            val msg = e.message.orEmpty()
            assertTrue(msg.contains("user@example.com"))
            assertFalse("Error message must not contain hardcoded developer SHA-1", msg.contains("43:ED:0A:A8"))
        }
    }

    @Test
    fun gradleBuildScriptDoesNotSignReleaseWithDebugKey() {
        val gradleFile = listOf(
            File("build.gradle.kts"),
            File("app/build.gradle.kts"),
        ).firstOrNull { it.isFile } ?: return
        val content = gradleFile.readText()
        assertFalse(
            "Release buildType must not use debug signingConfig",
            content.contains("signingConfigs.getByName(\"debug\")"),
        )
        assertTrue(
            "Release buildType must enable R8 minification",
            content.contains("isMinifyEnabled = true"),
        )
        assertTrue(
            "Release buildType must enable resource shrinking",
            content.contains("isShrinkResources = true"),
        )
    }

    @Test
    fun oneDrivePublicClientSourceNeverEmbedsClientSecretAndPrivacyDocsCoverOneDrive() {
        val root = sequenceOf(File("."), File(".."))
            .map { it.canonicalFile }
            .first { File(it, "app/build.gradle.kts").isFile }
        val oneDriveSources = listOf(
            File(root, "app/src/main/kotlin/com/droid/wayfinder/data/OneDriveAccountStore.kt"),
            File(root, "app/src/main/kotlin/com/droid/wayfinder/data/OneDriveAuthManager.kt"),
            File(root, "app/src/main/kotlin/com/droid/wayfinder/data/OneDriveRestFileSystem.kt"),
        )
        for (src in oneDriveSources) {
            val text = src.readText()
            assertTrue("${src.name} must carry Apache-2.0 SPDX header", text.contains("SPDX-License-Identifier: Apache-2.0"))
            assertFalse("${src.name} must never embed an OAuth client_secret", text.contains("client_secret", ignoreCase = true))
        }
        assertTrue(File(root, "PRIVACY.md").readText().contains("OneDrive"))
        assertTrue(File(root, "docs/privacy.html").readText().contains("OneDrive"))
    }

    @Test
    fun githubWorkflowsDoNotBuildOrPublishReleases() {
        val root = sequenceOf(File("."), File(".."))
            .map { it.canonicalFile }
            .first { File(it, "app/build.gradle.kts").isFile }
        val workflowsDir = File(root, ".github/workflows")
        assertTrue("Expected GitHub workflows directory", workflowsDir.isDirectory)
        val workflows = workflowsDir.walkTopDown()
            .filter { it.isFile && (it.extension == "yml" || it.extension == "yaml") }
            .toList()
        assertFalse("GitHub must not have a release workflow", File(workflowsDir, "release.yml").exists())
        for (file in workflows) {
            val workflow = file.readText()
            assertFalse("${file.name} must not build release APKs", workflow.contains("assembleRelease"))
            assertFalse("${file.name} must not run release lint", workflow.contains("lintVitalRelease"))
            assertFalse("${file.name} must not publish releases", Regex("(?i)\\bpublish\\b").containsMatchIn(workflow))
            assertFalse("${file.name} must not create GitHub releases", workflow.contains("gh release create"))
        }

        val gradleScript = File(root, "app/build.gradle.kts").readText()
        assertTrue(
            "Release signingConfig must use providers.environmentVariable for config-cache safety",
            gradleScript.contains("providers.environmentVariable(\"WAYFINDER_KEYSTORE_PATH\")"),
        )
        assertTrue(
            "Release signingConfig must verify keystore file existence before creating signingConfig",
            gradleScript.contains("takeIf { it.isFile }"),
        )
    }
}
