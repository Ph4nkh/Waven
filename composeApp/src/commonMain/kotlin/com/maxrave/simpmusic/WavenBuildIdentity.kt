package com.maxrave.simpmusic

/** Waven release identity used to verify the installed Android package. */
internal object WavenBuildIdentity {
    private val packageNames = setOf(
        "com.ph4nkh.waven",
        "com.ph4nkh.waven.dev",
        "com.spotify.music",
    )

    private const val RELEASE_CERT_SHA256 =
        "ddb1b21d4bd161e1727b81945becfa65e80c30c8181e537d298f4f042a96faee"

    fun isVerified(packageName: String, signingCertSha256: List<String>): Boolean =
        packageName in packageNames &&
            signingCertSha256.any { it.equals(RELEASE_CERT_SHA256, ignoreCase = true) }
}
