package com.facebook.internal;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8148c = new a(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Uri a(String action, Bundle bundle) {
            kotlin.jvm.internal.j.f(action, "action");
            if (kotlin.jvm.internal.j.a(action, "oauth")) {
                return y0.g(t0.k(), "oauth/authorize", bundle);
            }
            return y0.g(t0.k(), com.facebook.z.z() + "/dialog/" + action, bundle);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String action, Bundle bundle) {
        super(action, bundle);
        kotlin.jvm.internal.j.f(action, "action");
        b(f8148c.a(action, bundle == null ? new Bundle() : bundle));
    }
}
