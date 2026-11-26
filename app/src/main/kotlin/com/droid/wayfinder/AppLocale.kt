// Copyright 2026 The Wayfinder Authors
// SPDX-License-Identifier: Apache-2.0

package com.droid.wayfinder

import android.app.Activity
import android.app.LocaleManager
import android.content.Context
import android.content.ContextWrapper
import android.content.res.Configuration
import android.os.Build
import android.os.LocaleList
import java.util.Locale

/** App language selection that follows Android's per-app locale API where available. */
internal object AppLocale {
    private const val PREFS = "settings"
    private const val LANGUAGE_KEY = "appLanguage"
    const val SYSTEM = "system"

    fun selectedLanguage(context: Context): String = if (Build.VERSION.SDK_INT >= 33) {
        runCatching {
            context.getSystemService(LocaleManager::class.java)
                ?.applicationLocales?.toLanguageTags()?.ifBlank { SYSTEM } ?: SYSTEM
        }.getOrDefault(SYSTEM)
    } else {
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(LANGUAGE_KEY, SYSTEM) ?: SYSTEM
    }

    /** Locale selected for the app, without changing the process-wide default locale. */
    fun locale(context: Context): Locale {
        val selected = selectedLanguage(context)
        if (selected != SYSTEM) return Locale.forLanguageTag(selected)
        return context.resources.configuration.locales.takeIf { !it.isEmpty }?.get(0)
            ?: Locale.getDefault()
    }

    fun setLanguage(context: Context, languageTag: String) {
        if (Build.VERSION.SDK_INT >= 33) {
            val manager = context.getSystemService(LocaleManager::class.java)
            manager?.applicationLocales = if (languageTag == SYSTEM) {
                LocaleList.getEmptyLocaleList()
            } else {
                LocaleList.forLanguageTags(languageTag)
            }
        } else {
            context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit().putString(LANGUAGE_KEY, languageTag).apply()
            wrapActivity(context)?.recreate()
        }
    }

    fun wrapBaseContext(base: Context): Context {
        if (Build.VERSION.SDK_INT >= 33) return base
        val tag = selectedLanguage(base)
        if (tag == SYSTEM) return base
        val locale = Locale.forLanguageTag(tag)
        val config = Configuration(base.resources.configuration).apply {
            setLocale(locale)
            setLayoutDirection(locale)
        }
        return base.createConfigurationContext(config)
    }

    private fun wrapActivity(context: Context): Activity? {
        var current = context
        while (current is ContextWrapper) {
            if (current is Activity) return current
            current = current.baseContext
        }
        return current as? Activity
    }
}
