package com.facebook.appevents;

import android.preference.PreferenceManager;
import com.facebook.z;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7334a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7335b = a.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ReentrantReadWriteLock f7336c = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f7337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile boolean f7338e;

    private a() {
    }

    public static final String b() {
        if (!f7338e) {
            f7334a.c();
        }
        f7336c.readLock().lock();
        try {
            return f7337d;
        } finally {
            f7336c.readLock().unlock();
        }
    }

    private final void c() {
        if (f7338e) {
            return;
        }
        f7336c.writeLock().lock();
        try {
            if (!f7338e) {
                f7337d = PreferenceManager.getDefaultSharedPreferences(z.m()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                f7338e = true;
            }
        } finally {
            f7336c.writeLock().unlock();
        }
    }

    public static final void d() {
        if (f7338e) {
            return;
        }
        f.f7579b.c().execute(new Runnable() { // from class: r3.a
            @Override // java.lang.Runnable
            public final void run() {
                com.facebook.appevents.a.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e() {
        f7334a.c();
    }
}
