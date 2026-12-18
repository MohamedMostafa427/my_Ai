package com.facebook.appevents;

import com.facebook.internal.u0;
import com.facebook.z;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7347a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7348b = a.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ReentrantReadWriteLock f7349c = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f7350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile boolean f7351e;

    private a() {
    }

    public static final String b() {
        if (!f7351e) {
            f7347a.c();
        }
        f7349c.readLock().lock();
        try {
            return f7350d;
        } finally {
            f7349c.readLock().unlock();
        }
    }

    private final void c() {
        if (f7351e) {
            return;
        }
        f7349c.writeLock().lock();
        try {
            if (!f7351e) {
                f7350d = u0.a(z.m()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                f7351e = true;
            }
        } finally {
            f7349c.writeLock().unlock();
        }
    }

    public static final void d() {
        if (f7351e) {
            return;
        }
        f.f7592b.c().execute(new Runnable() { // from class: r3.a
            @Override // java.lang.Runnable
            public final void run() {
                com.facebook.appevents.a.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e() {
        f7347a.c();
    }
}
