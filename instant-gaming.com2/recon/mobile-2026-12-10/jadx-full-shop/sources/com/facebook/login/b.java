package com.facebook.login;

import android.content.ComponentName;
import android.net.Uri;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends s.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static s.b f8507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static s.e f8508c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8506a = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ReentrantLock f8509d = new ReentrantLock();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d() {
            s.b bVar;
            b.f8509d.lock();
            if (b.f8508c == null && (bVar = b.f8507b) != null) {
                b.f8508c = bVar.c(null);
            }
            b.f8509d.unlock();
        }

        public final s.e b() {
            b.f8509d.lock();
            s.e eVar = b.f8508c;
            b.f8508c = null;
            b.f8509d.unlock();
            return eVar;
        }

        public final void c(Uri url) {
            kotlin.jvm.internal.j.f(url, "url");
            d();
            b.f8509d.lock();
            s.e eVar = b.f8508c;
            if (eVar != null) {
                eVar.c(url, null, null);
            }
            b.f8509d.unlock();
        }

        private a() {
        }
    }

    @Override // s.d
    public void a(ComponentName name, s.b newClient) {
        kotlin.jvm.internal.j.f(name, "name");
        kotlin.jvm.internal.j.f(newClient, "newClient");
        newClient.d(0L);
        f8507b = newClient;
        f8506a.d();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        kotlin.jvm.internal.j.f(componentName, "componentName");
    }
}
