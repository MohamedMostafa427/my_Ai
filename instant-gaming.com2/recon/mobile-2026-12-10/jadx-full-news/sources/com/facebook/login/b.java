package com.facebook.login;

import android.content.ComponentName;
import android.net.Uri;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends s.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static s.b f8493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static s.e f8494c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8492a = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ReentrantLock f8495d = new ReentrantLock();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d() {
            s.b bVar;
            b.f8495d.lock();
            if (b.f8494c == null && (bVar = b.f8493b) != null) {
                b.f8494c = bVar.c(null);
            }
            b.f8495d.unlock();
        }

        public final s.e b() {
            b.f8495d.lock();
            s.e eVar = b.f8494c;
            b.f8494c = null;
            b.f8495d.unlock();
            return eVar;
        }

        public final void c(Uri url) {
            kotlin.jvm.internal.k.f(url, "url");
            d();
            b.f8495d.lock();
            s.e eVar = b.f8494c;
            if (eVar != null) {
                eVar.c(url, null, null);
            }
            b.f8495d.unlock();
        }

        private a() {
        }
    }

    @Override // s.d
    public void a(ComponentName name, s.b newClient) {
        kotlin.jvm.internal.k.f(name, "name");
        kotlin.jvm.internal.k.f(newClient, "newClient");
        newClient.d(0L);
        f8493b = newClient;
        f8492a.d();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        kotlin.jvm.internal.k.f(componentName, "componentName");
    }
}
