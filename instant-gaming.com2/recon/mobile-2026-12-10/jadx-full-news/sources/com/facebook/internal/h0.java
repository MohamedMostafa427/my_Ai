package com.facebook.internal;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8134c = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Uri a(String action, Bundle bundle) {
            kotlin.jvm.internal.k.f(action, "action");
            if (kotlin.jvm.internal.k.a(action, "oauth")) {
                return w0.g(s0.k(), "oauth/authorize", bundle);
            }
            return w0.g(s0.k(), com.facebook.z.z() + "/dialog/" + action, bundle);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String action, Bundle bundle) {
        super(action, bundle);
        kotlin.jvm.internal.k.f(action, "action");
        b(f8134c.a(action, bundle == null ? new Bundle() : bundle));
    }
}
