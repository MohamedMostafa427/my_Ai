package com.google.android.gms.identitycredentials;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class IdentityCredentialManager {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        private Companion() {
        }

        public final IdentityCredentialClient getClient(Activity activity) {
            j.f(activity, "activity");
            return new InternalIdentityCredentialClient(activity);
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final IdentityCredentialClient getClient(Context context) {
            j.f(context, "context");
            return new InternalIdentityCredentialClient(context);
        }
    }

    private IdentityCredentialManager() {
    }

    public static final IdentityCredentialClient getClient(Activity activity) {
        return Companion.getClient(activity);
    }

    public static final IdentityCredentialClient getClient(Context context) {
        return Companion.getClient(context);
    }
}
