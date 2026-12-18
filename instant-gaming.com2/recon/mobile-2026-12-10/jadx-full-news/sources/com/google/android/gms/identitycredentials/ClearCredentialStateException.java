package com.google.android.gms.identitycredentials;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ClearCredentialStateException extends Exception {
    public static final Companion Companion = new Companion(null);
    public static final String ERROR_TYPE_CUSTOM = "androidx.credentials.TYPE_CLEAR_CREDENTIAL_CUSTOM_EXCEPTION";
    public static final String ERROR_TYPE_INTERRUPTED = "androidx.credentials.TYPE_CLEAR_CREDENTIAL_INTERRUPTED_EXCEPTION";
    public static final String ERROR_TYPE_PROVIDER_CONFIGURATION = "androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION";
    public static final String ERROR_TYPE_UNKNOWN = "android.credentials.ClearCredentialStateException.TYPE_UNKNOWN";
    public static final String ERROR_TYPE_UNSUPPORTED = "androidx.credentials.TYPE_CLEAR_CREDENTIAL_UNSUPPORTED_EXCEPTION";
    private final String type;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearCredentialStateException(String type, String str) {
        super(str);
        k.f(type, "type");
        this.type = type;
    }

    public final String getType() {
        return this.type;
    }
}
