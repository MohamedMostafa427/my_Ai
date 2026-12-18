package com.google.android.gms.identitycredentials;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ImportCredentialsException extends Exception {
    public static final Companion Companion = new Companion(null);
    public static final String ERROR_TYPE_NO_CREDENTIALS = "android.credentials.ImportCredentialsException.TYPE_NO_CREDENTIAL";
    public static final String ERROR_TYPE_UNKNOWN = "android.credentials.ImportCredentialsException.TYPE_UNKNOWN";
    public static final String ERROR_TYPE_USER_CANCELED = "android.credentials.ImportCredentialsException.TYPE_USER_CANCELED";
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
    public ImportCredentialsException(String type, String str) {
        super(str);
        k.f(type, "type");
        this.type = type;
    }

    public final String getType() {
        return this.type;
    }
}
