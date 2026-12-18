package com.facebook.login;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceLoginManager extends t {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f8391o = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final z7.f f8392p = kotlin.a.b(new m8.a() { // from class: com.facebook.login.DeviceLoginManager$Companion$instance$2
        @Override // m8.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DeviceLoginManager invoke() {
            return new DeviceLoginManager();
        }
    });

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Uri f8393n;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final DeviceLoginManager a() {
            return (DeviceLoginManager) DeviceLoginManager.P().getValue();
        }

        private a() {
        }
    }

    public static final /* synthetic */ z7.f P() {
        if (m4.a.c(DeviceLoginManager.class)) {
            return null;
        }
        try {
            return f8392p;
        } catch (Throwable th) {
            m4.a.b(th, DeviceLoginManager.class);
            return null;
        }
    }

    public final void Q(Uri uri) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            this.f8393n = uri;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
