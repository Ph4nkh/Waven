/*
 * SimpMusic - https://github.com/maxrave-dev/SimpMusic
 * Copyright (C) 2023-present maxrave-dev and contributors
 *
 * Licensed under the GNU General Public License v3.0 with additional terms
 * under section 7 (see the LICENSE file). In short:
 * - Do not use this code in closed-source or non-GPL software. Any software
 *   that includes it and is distributed must be released, with its full
 *   source code, under the GPL v3.
 * - Keep this notice intact and show "Based on SimpMusic by maxrave-dev"
 *   in the app's About or Credits screen.
 * - Give modified versions a different name, application ID and icon, and do
 *   not use the SimpMusic name or logo.
 * - Do not use this code to train, fine-tune or evaluate AI models.
 *
 * Violations will be reported, including DMCA takedown notices to the
 * hosting service or app store.
 */

package com.maxrave.simpmusic.ui.screen.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.maxrave.simpmusic.expect.ui.rememberLocalNetworkPermission
import com.maxrave.simpmusic.ui.component.SettingGroup
import com.maxrave.simpmusic.ui.component.SettingItem
import com.maxrave.simpmusic.ui.navigation.destination.login.LastfmLoginDestination
import com.maxrave.simpmusic.ui.theme.typo
import com.maxrave.simpmusic.viewModel.SettingAlertState
import com.maxrave.simpmusic.viewModel.SettingsViewModel
import kotlinx.coroutines.runBlocking
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource
import simpmusic.composeapp.generated.resources.Res
import simpmusic.composeapp.generated.resources.cancel
import simpmusic.composeapp.generated.resources.enable_scrobbling
import simpmusic.composeapp.generated.resources.intro_login_to_lastfm
import simpmusic.composeapp.generated.resources.intro_login_to_librefm
import simpmusic.composeapp.generated.resources.intro_login_to_listenbrainz
import simpmusic.composeapp.generated.resources.intro_login_to_teal
import simpmusic.composeapp.generated.resources.lastfm_integration
import simpmusic.composeapp.generated.resources.librefm
import simpmusic.composeapp.generated.resources.librefm_callback_label
import simpmusic.composeapp.generated.resources.librefm_finish_message
import simpmusic.composeapp.generated.resources.librefm_finish_title
import simpmusic.composeapp.generated.resources.librefm_scrobbling_info
import simpmusic.composeapp.generated.resources.listenbrainz
import simpmusic.composeapp.generated.resources.listenbrainz_scrobbling_info
import simpmusic.composeapp.generated.resources.listenbrainz_server
import simpmusic.composeapp.generated.resources.listenbrainz_server_default
import simpmusic.composeapp.generated.resources.listenbrainz_server_label
import simpmusic.composeapp.generated.resources.listenbrainz_server_message
import simpmusic.composeapp.generated.resources.listenbrainz_token_empty
import simpmusic.composeapp.generated.resources.listenbrainz_token_message
import simpmusic.composeapp.generated.resources.listenbrainz_user_token
import simpmusic.composeapp.generated.resources.local_network_denied
import simpmusic.composeapp.generated.resources.log_in_to_lastfm
import simpmusic.composeapp.generated.resources.log_in_to_librefm
import simpmusic.composeapp.generated.resources.log_in_to_listenbrainz
import simpmusic.composeapp.generated.resources.log_in_to_teal
import simpmusic.composeapp.generated.resources.log_out_from_lastfm
import simpmusic.composeapp.generated.resources.log_out_from_librefm
import simpmusic.composeapp.generated.resources.log_out_from_listenbrainz
import simpmusic.composeapp.generated.resources.log_out_from_teal
import simpmusic.composeapp.generated.resources.logged_in_as
import simpmusic.composeapp.generated.resources.save
import simpmusic.composeapp.generated.resources.scrobbling_info
import simpmusic.composeapp.generated.resources.teal
import simpmusic.composeapp.generated.resources.teal_handle_label
import simpmusic.composeapp.generated.resources.teal_login_message
import simpmusic.composeapp.generated.resources.teal_password_label
import simpmusic.composeapp.generated.resources.teal_scrobbling_info
import simpmusic.composeapp.generated.resources.teal_status
import simpmusic.composeapp.generated.resources.teal_status_info
import simpmusic.composeapp.generated.resources.user_token

@Composable
internal fun LastfmAccount(
    navController: NavController,
    viewModel: SettingsViewModel,
) {
    val lastfmLoggedIn by viewModel.lastfmLoggedIn.collectAsStateWithLifecycle()
    val lastfmUsername by viewModel.lastfmUsername.collectAsStateWithLifecycle()
    if (viewModel.lastfmAvailable) {
        SettingItem(
            provider = "Last.fm",
            title = stringResource(if (lastfmLoggedIn) Res.string.log_out_from_lastfm else Res.string.log_in_to_lastfm),
            subtitle =
                if (lastfmLoggedIn) {
                    stringResource(Res.string.logged_in_as, lastfmUsername)
                } else {
                    stringResource(Res.string.intro_login_to_lastfm)
                },
            onClick = {
                if (lastfmLoggedIn) {
                    viewModel.confirmLogOut(
                        confirmLabel = runBlocking { getString(Res.string.log_out_from_lastfm) },
                    ) { viewModel.logOutLastfm() }
                } else {
                    navController.navigate(LastfmLoginDestination)
                }
            },
        )
    }
}

@Composable
internal fun ScrobblingPreferences(viewModel: SettingsViewModel) {
    val lastfmLoggedIn by viewModel.lastfmLoggedIn.collectAsStateWithLifecycle()
    val lastfmScrobbleEnabled by viewModel.lastfmScrobbleEnabled.collectAsStateWithLifecycle()
    val listenBrainzLoggedIn by viewModel.listenBrainzLoggedIn.collectAsStateWithLifecycle()
    val listenBrainzScrobbleEnabled by viewModel.listenBrainzScrobbleEnabled.collectAsStateWithLifecycle()
    val listenBrainzServer by viewModel.listenBrainzServer.collectAsStateWithLifecycle()
    val librefmUsername by viewModel.librefmUsername.collectAsStateWithLifecycle()
    val librefmScrobbleEnabled by viewModel.librefmScrobbleEnabled.collectAsStateWithLifecycle()
    val tealHandle by viewModel.tealHandle.collectAsStateWithLifecycle()
    val tealScrobbleEnabled by viewModel.tealScrobbleEnabled.collectAsStateWithLifecycle()
    val tealStatusEnabled by viewModel.tealStatusEnabled.collectAsStateWithLifecycle()
    val listenBrainzUsername by viewModel.listenBrainzUsername.collectAsStateWithLifecycle()
    val librefmFinishTitle = stringResource(Res.string.librefm_finish_title)
    LaunchedEffect(librefmUsername) {
        if (librefmUsername.isNotEmpty() && viewModel.alertData.value?.title == librefmFinishTitle) viewModel.setAlertData(null)
    }
    var showTealLogin by rememberSaveable { mutableStateOf(false) }
    val localNetwork = rememberLocalNetworkPermission()
    if (viewModel.lastfmAvailable) {
        SettingGroup(title = stringResource(Res.string.lastfm_integration)) {
            SettingItem(
                title = stringResource(Res.string.enable_scrobbling),
                subtitle = stringResource(Res.string.scrobbling_info),
                switch = (lastfmScrobbleEnabled to { viewModel.setLastfmScrobbleEnabled(it) }),
                isEnable = lastfmLoggedIn,
            )
        }
    }
    SettingGroup(title = stringResource(Res.string.listenbrainz)) {
        SettingItem(
            provider = "ListenBrainz",
            title = stringResource(if (listenBrainzLoggedIn) Res.string.log_out_from_listenbrainz else Res.string.log_in_to_listenbrainz),
            subtitle =
                if (listenBrainzLoggedIn) {
                    stringResource(Res.string.logged_in_as, listenBrainzUsername)
                } else {
                    stringResource(Res.string.intro_login_to_listenbrainz)
                },
            onClick = {
                if (listenBrainzLoggedIn) {
                    viewModel.confirmLogOut(
                        confirmLabel = runBlocking { getString(Res.string.log_out_from_listenbrainz) },
                    ) { viewModel.logOutListenBrainz() }
                } else {
                    viewModel.setAlertData(
                        SettingAlertState(
                            title = runBlocking { getString(Res.string.listenbrainz_user_token) },
                            message = runBlocking { getString(Res.string.listenbrainz_token_message) },
                            textField =
                                SettingAlertState.TextFieldData(
                                    label = runBlocking { getString(Res.string.user_token) },
                                    value = "",
                                    verifyCodeBlock = {
                                        it.isNotBlank() to runBlocking { getString(Res.string.listenbrainz_token_empty) }
                                    },
                                ),
                            confirm =
                                runBlocking { getString(Res.string.save) } to { state ->
                                    viewModel.saveListenBrainzToken(state.textField?.value.orEmpty())
                                },
                            dismiss = runBlocking { getString(Res.string.cancel) },
                        ),
                    )
                }
            },
        )
        SettingItem(
            title = stringResource(Res.string.enable_scrobbling),
            subtitle = stringResource(Res.string.listenbrainz_scrobbling_info),
            switch = (listenBrainzScrobbleEnabled to { viewModel.setListenBrainzScrobbleEnabled(it) }),
            isEnable = listenBrainzLoggedIn,
        )
        SettingItem(
            title = stringResource(Res.string.listenbrainz_server),
            subtitle = listenBrainzServer.ifEmpty { stringResource(Res.string.listenbrainz_server_default) },
            onClick = {
                viewModel.setAlertData(
                    SettingAlertState(
                        title = runBlocking { getString(Res.string.listenbrainz_server) },
                        message = runBlocking { getString(Res.string.listenbrainz_server_message) },
                        textField =
                            SettingAlertState.TextFieldData(
                                label = runBlocking { getString(Res.string.listenbrainz_server_label) },
                                value = listenBrainzServer,
                            ),
                        confirm =
                            runBlocking { getString(Res.string.save) } to { state ->
                                val input = state.textField?.value.orEmpty()
                                // Android 17 blocks the local network per app: ask before saving a
                                // server at home, so a refusal is not mistaken for a dead server.
                                localNetwork.requestIfNeeded(input.trim()) { granted ->
                                    if (granted) {
                                        viewModel.setListenBrainzServer(input)
                                    } else {
                                        viewModel.makeToast(runBlocking { getString(Res.string.local_network_denied) })
                                    }
                                }
                            },
                        dismiss = runBlocking { getString(Res.string.cancel) },
                    ),
                )
            },
        )
    }
    val librefmLoggedIn = librefmUsername.isNotEmpty()
    SettingGroup(title = stringResource(Res.string.librefm)) {
        SettingItem(
            provider = "Libre.fm",
            title = stringResource(if (librefmLoggedIn) Res.string.log_out_from_librefm else Res.string.log_in_to_librefm),
            subtitle =
                if (librefmLoggedIn) {
                    stringResource(Res.string.logged_in_as, librefmUsername)
                } else {
                    stringResource(Res.string.intro_login_to_librefm)
                },
            onClick = {
                if (librefmLoggedIn) {
                    viewModel.confirmLogOut(
                        confirmLabel = runBlocking { getString(Res.string.log_out_from_librefm) },
                    ) { viewModel.logOutLibrefm() }
                } else {
                    viewModel.startLibrefmLogin()
                    // Libre.fm opens simpmusic://librefm-auth by itself; this box is for when
                    // the browser cannot hand the link back to the app.
                    viewModel.setAlertData(
                        SettingAlertState(
                            title = runBlocking { getString(Res.string.librefm_finish_title) },
                            message = runBlocking { getString(Res.string.librefm_finish_message) },
                            textField =
                                SettingAlertState.TextFieldData(
                                    label = runBlocking { getString(Res.string.librefm_callback_label) },
                                    value = "",
                                ),
                            confirm =
                                runBlocking { getString(Res.string.save) } to { state ->
                                    viewModel.completeLibrefmLoginFromInput(state.textField?.value.orEmpty())
                                },
                            dismiss = runBlocking { getString(Res.string.cancel) },
                        ),
                    )
                }
            },
        )
        SettingItem(
            title = stringResource(Res.string.enable_scrobbling),
            subtitle = stringResource(Res.string.librefm_scrobbling_info),
            switch = (librefmScrobbleEnabled to { viewModel.setLibrefmScrobbleEnabled(it) }),
            isEnable = librefmLoggedIn,
        )
    }
    val tealLoggedIn = tealHandle.isNotEmpty()
    SettingGroup(title = stringResource(Res.string.teal)) {
        SettingItem(
            provider = "teal.fm",
            title = stringResource(if (tealLoggedIn) Res.string.log_out_from_teal else Res.string.log_in_to_teal),
            subtitle =
                if (tealLoggedIn) {
                    stringResource(Res.string.logged_in_as, tealHandle)
                } else {
                    stringResource(Res.string.intro_login_to_teal)
                },
            onClick = {
                if (tealLoggedIn) {
                    viewModel.confirmLogOut(
                        confirmLabel = runBlocking { getString(Res.string.log_out_from_teal) },
                    ) { viewModel.logOutTeal() }
                } else {
                    showTealLogin = true
                }
            },
        )
        SettingItem(
            title = stringResource(Res.string.enable_scrobbling),
            subtitle = stringResource(Res.string.teal_scrobbling_info),
            switch = (tealScrobbleEnabled to { viewModel.setTealScrobbleEnabled(it) }),
            isEnable = tealLoggedIn,
        )
        SettingItem(
            title = stringResource(Res.string.teal_status),
            subtitle = stringResource(Res.string.teal_status_info),
            switch = (tealStatusEnabled to { viewModel.setTealStatusEnabled(it) }),
            isEnable = tealLoggedIn,
        )
    }
    if (showTealLogin) {
        TealLoginDialog(
            onLogin = { handle, password ->
                showTealLogin = false
                viewModel.loginTeal(handle, password)
            },
            onDismiss = { showTealLogin = false },
        )
    }
}

/** Handle and app password, the password masked; neither leaves the dialog until the handle checks out. */
@Composable
private fun TealLoginDialog(
    onLogin: (handle: String, password: String) -> Unit,
    onDismiss: () -> Unit,
) {
    var handle by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.log_in_to_teal), style = typo().titleSmall) },
        text = {
            Column {
                Text(stringResource(Res.string.teal_login_message), style = typo().bodySmall)
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value = handle,
                    onValueChange = { handle = it },
                    label = { Text(stringResource(Res.string.teal_handle_label)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri),
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text(stringResource(Res.string.teal_password_label)) },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onLogin(handle, password) }, enabled = handle.isNotBlank() && password.isNotBlank()) {
                Text(stringResource(Res.string.save))
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(Res.string.cancel)) } },
    )
}