// Copyright 2026 The Wayfinder Authors
// SPDX-License-Identifier: Apache-2.0

package com.droid.wayfinder.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ViewList
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.CreateNewFolder
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.ViewColumn
import androidx.compose.material.icons.outlined.ViewHeadline
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.droid.wayfinder.AppLocale
import com.droid.wayfinder.R
import com.droid.wayfinder.data.ThemeMode
import com.droid.wayfinder.data.FsPath
import com.droid.wayfinder.data.ViewMode

@Composable
fun SettingsScreen(vm: BrowserViewModel, state: AppState, onClose: () -> Unit) {
    BackHandler(enabled = true, onBack = onClose)
    androidx.compose.ui.window.Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnBackPress = true,
            dismissOnClickOutside = false,
        ),
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                Column(Modifier.fillMaxWidth().widthIn(max = 760.dp).fillMaxHeight().windowInsetsPadding(WindowInsets.safeDrawing)) {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconButton(onClick = onClose) {
                            Icon(Icons.AutoMirrored.Outlined.ArrowBack, stringResource(R.string.settings_done))
                        }
                        Text(
                            stringResource(R.string.settings_title),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Column(
                        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(20.dp),
                    ) {
                        SettingsGroup(title = stringResource(R.string.settings_appearance)) {
                            Text(
                                stringResource(R.string.settings_theme),
                                style = MaterialTheme.typography.titleSmall,
                                modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 4.dp),
                            )
                            ThemeMode.entries.forEach { mode ->
                                val label = when (mode) {
                                    ThemeMode.System -> stringResource(R.string.settings_theme_system)
                                    ThemeMode.Light -> stringResource(R.string.settings_theme_light)
                                    ThemeMode.Dark -> stringResource(R.string.settings_theme_dark)
                                    ThemeMode.Amoled -> stringResource(R.string.settings_theme_amoled)
                                }
                                PreferenceRadio(label, state.theme == mode) { SharedUi.setTheme(mode) }
                            }
                            HorizontalDivider(Modifier.padding(horizontal = 16.dp))
                            val context = androidx.compose.ui.platform.LocalContext.current
                            val selectedLanguage = AppLocale.selectedLanguage(context)
                            val languages = listOf(
                                AppLocale.SYSTEM to stringResource(R.string.settings_language_system),
                                "en" to stringResource(R.string.settings_language_en),
                                "ru" to stringResource(R.string.settings_language_ru),
                                "es" to stringResource(R.string.settings_language_es),
                                "fr" to stringResource(R.string.settings_language_fr),
                                "de" to stringResource(R.string.settings_language_de),
                                "pt-BR" to stringResource(R.string.settings_language_pt),
                                "zh-CN" to stringResource(R.string.settings_language_zh),
                            )
                            PreferenceDropdown(
                                title = stringResource(R.string.settings_language),
                                selected = languages.firstOrNull { it.first.equals(selectedLanguage, ignoreCase = true) }
                                    ?.second ?: languages.first().second,
                                options = languages,
                            ) { tag -> AppLocale.setLanguage(context, tag) }
                            HorizontalDivider(Modifier.padding(horizontal = 16.dp))
                            ZoomPreference(state.zoom, vm)
                        }

                        SettingsGroup(title = stringResource(R.string.settings_browsing)) {
                            val modes = listOf(
                                ViewMode.Details to stringResource(R.string.action_details_view),
                                ViewMode.List to stringResource(R.string.action_list_view),
                                ViewMode.Grid to stringResource(R.string.action_grid_view),
                                ViewMode.Columns to stringResource(R.string.action_columns_view),
                            )
                            PreferenceDropdown(
                                title = stringResource(R.string.settings_view_mode),
                                selected = modes.first { it.first == state.active.viewMode }.second,
                                options = modes,
                            ) { vm.setViewMode(it) }
                            if (state.active.viewMode == ViewMode.Grid) {
                                Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(stringResource(R.string.settings_grid_size), Modifier.weight(1f))
                                        Text("${state.gridSize.toInt()} dp", color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Slider(
                                        value = state.gridSize,
                                        onValueChange = vm::setGridSize,
                                        valueRange = 80f..280f,
                                    )
                                }
                            }
                            PreferenceSwitch(stringResource(R.string.settings_show_hidden), state.showHidden, vm::toggleHidden)
                            if (state.active.viewMode == ViewMode.Details) {
                                HorizontalDivider(Modifier.padding(horizontal = 16.dp))
                                Text(
                                    stringResource(R.string.settings_columns),
                                    style = MaterialTheme.typography.titleSmall,
                                    modifier = Modifier.padding(start = 16.dp, top = 14.dp),
                                )
                                PreferenceSwitch(stringResource(R.string.settings_column_modified), state.modifiedColumn, { vm.setColumnVisible(com.droid.wayfinder.data.SortKey.Modified, !state.modifiedColumn) })
                                PreferenceSwitch(stringResource(R.string.settings_column_type), state.typeColumn, { vm.setColumnVisible(com.droid.wayfinder.data.SortKey.Type, !state.typeColumn) })
                                PreferenceSwitch(stringResource(R.string.settings_column_size), state.sizeColumn, { vm.setColumnVisible(com.droid.wayfinder.data.SortKey.Size, !state.sizeColumn) })
                                PreferenceSwitch(stringResource(R.string.settings_column_tags), state.tagsColumn, { vm.setColumnVisible(com.droid.wayfinder.data.SortKey.Tags, !state.tagsColumn) })
                                PreferenceSwitch(stringResource(R.string.settings_column_permissions), state.permsColumn, { vm.setColumnVisible(com.droid.wayfinder.data.SortKey.Permissions, !state.permsColumn) })
                            }
                        }

                        SettingsGroup(title = stringResource(R.string.settings_navigation)) {
                            PreferenceSwitch(stringResource(R.string.settings_sidebar), state.sidebarVisible, vm::toggleSidebar)
                            PreferenceSwitch(stringResource(R.string.settings_preview), state.previewVisible, vm::togglePreview)
                            PreferenceSwitch(stringResource(R.string.settings_dual_pane), state.dualPane, vm::toggleDualPane)
                            PreferenceSwitch(stringResource(R.string.settings_status_bar), state.statusBarVisible, vm::toggleStatusBar)
                            PreferenceSwitch(stringResource(R.string.settings_android_status_bar), state.hideStatusBar, vm::toggleHideStatusBar)
                        }

                        Text(
                            stringResource(R.string.settings_touch_help),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
                        )
                        Text(
                            stringResource(R.string.settings_about),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.labelMedium,
                            modifier = Modifier.padding(start = 4.dp, bottom = 24.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ZoomPreference(zoom: Float, vm: BrowserViewModel) {
    Row(
        Modifier.fillMaxWidth().padding(start = 16.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(stringResource(R.string.settings_zoom), Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
        IconButton(onClick = { vm.zoomBy(-1) }) {
            Icon(Icons.Outlined.Remove, stringResource(R.string.settings_zoom_out))
        }
        Text("${(zoom * 100).toInt()}%", color = MaterialTheme.colorScheme.onSurfaceVariant)
        IconButton(onClick = { vm.zoomBy(1) }) {
            Icon(Icons.Outlined.Add, stringResource(R.string.settings_zoom_in))
        }
        TextButton(onClick = { vm.zoomBy(0) }) { Text(stringResource(R.string.settings_zoom_reset)) }
    }
}

@Composable
private fun SettingsGroup(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            title,
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(start = 4.dp),
        )
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            shape = RoundedCornerShape(24.dp),
        ) {
            Column(content = { content() })
        }
    }
}

@Composable
private fun PreferenceRadio(title: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(role = Role.RadioButton, onClick = onClick)
            .semantics { role = Role.RadioButton },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected = selected, onClick = onClick, modifier = Modifier.padding(start = 8.dp))
        Text(title, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(start = 4.dp))
    }
}

@Composable
private fun PreferenceSwitch(title: String, checked: Boolean, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(role = Role.Switch, onClick = onClick)
            .semantics { contentDescription = title },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(title, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f).padding(start = 16.dp))
        Switch(checked = checked, onCheckedChange = { onClick() }, modifier = Modifier.padding(end = 12.dp))
    }
}

@Composable
private fun <T> PreferenceDropdown(
    title: String,
    selected: String,
    options: List<Pair<T, String>>,
    onSelect: (T) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    Row(
        Modifier.fillMaxWidth().clickable { expanded = true }.padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(selected, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Box {
            IconButton(onClick = { expanded = true }) {
                Icon(Icons.Outlined.ArrowDropDown, title, Modifier.size(24.dp))
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                options.forEach { (value, label) ->
                    DropdownMenuItem(
                        text = { Text(label) },
                        onClick = { expanded = false; onSelect(value) },
                    )
                }
            }
        }
    }
}

@Composable
fun CompactTouchBar(vm: BrowserViewModel, state: AppState, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    var viewMenuOpen by remember { mutableStateOf(false) }
    val activeMode = state.active.viewMode
    val viewIcon = when (activeMode) {
        ViewMode.Details -> Icons.AutoMirrored.Outlined.ViewList
        ViewMode.List -> Icons.Outlined.ViewHeadline
        ViewMode.Grid -> Icons.Outlined.GridView
        ViewMode.Columns -> Icons.Outlined.ViewColumn
    }
    val viewLabel = when (activeMode) {
        ViewMode.Details -> stringResource(R.string.action_details_view)
        ViewMode.List -> stringResource(R.string.action_list_view)
        ViewMode.Grid -> stringResource(R.string.action_grid_view)
        ViewMode.Columns -> stringResource(R.string.action_columns_view)
    }
    Surface(
        modifier = modifier.fillMaxWidth().height(64.dp),
        color = cs.surfaceContainer,
        tonalElevation = 2.dp,
    ) {
        Row(
            Modifier.fillMaxSize().padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            val buttonColors = IconButtonDefaults.iconButtonColors(contentColor = cs.onSurfaceVariant)
            IconButton(onClick = vm::requestSearchFocus, modifier = Modifier.size(52.dp), colors = buttonColors) {
                Icon(Icons.Outlined.Search, stringResource(R.string.search_button_label))
            }
            IconButton(
                onClick = { vm.requestNewItem(true) },
                modifier = Modifier.size(52.dp),
                enabled = !FsPath.isReadOnly(state.active.path) && !vm.isInTrash(state.active.path),
                colors = buttonColors,
            ) {
                Icon(Icons.Outlined.CreateNewFolder, stringResource(R.string.action_new_folder))
            }
            Box {
                IconButton(onClick = { viewMenuOpen = true }, modifier = Modifier.size(52.dp), colors = buttonColors) {
                    Icon(viewIcon, viewLabel)
                }
                DropdownMenu(expanded = viewMenuOpen, onDismissRequest = { viewMenuOpen = false }) {
                    listOf(
                        ViewMode.Details to stringResource(R.string.action_details_view),
                        ViewMode.List to stringResource(R.string.action_list_view),
                        ViewMode.Grid to stringResource(R.string.action_grid_view),
                        ViewMode.Columns to stringResource(R.string.action_columns_view),
                    ).forEach { (mode, label) ->
                        DropdownMenuItem(
                            text = { Text(label) },
                            onClick = { viewMenuOpen = false; vm.setViewMode(mode) },
                        )
                    }
                }
            }
            IconButton(
                onClick = { vm.showDialog(Dialog.Settings) },
                modifier = Modifier.size(52.dp),
                colors = buttonColors,
            ) {
                Icon(Icons.Outlined.Settings, stringResource(R.string.settings_open))
            }
        }
    }
}
