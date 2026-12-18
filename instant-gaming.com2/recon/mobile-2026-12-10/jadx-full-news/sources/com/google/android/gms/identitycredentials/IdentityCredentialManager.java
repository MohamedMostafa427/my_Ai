package com.google.android.gms.identitycredentials;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class IdentityCredentialManager {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        public final IdentityCredentialClient getClient(Activity activity) {
            k.f(activity, "activity");
            return new InternalIdentityCredentialClient(activity);
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final IdentityCredentialClient getClient(Context context) {
            k.f(context, "context");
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
