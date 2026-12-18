package com.google.android.gms.identitycredentials;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ImportCredentialsException extends Exception {
    public static final Companion Companion = new Companion(null);
    public static final String ERROR_TYPE_NO_CREDENTIALS = "android.credentials.ImportCredentialsException.TYPE_NO_CREDENTIAL";
    public static final String ERROR_TYPE_UNKNOWN = "android.credentials.ImportCredentialsException.TYPE_UNKNOWN";
    public static final String ERROR_TYPE_USER_CANCELED = "android.credentials.ImportCredentialsException.TYPE_USER_CANCELED";
    private final String type;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        j.f(type, "type");
        this.type = type;
    }

    public final String getType() {
        return this.type;
    }
}
