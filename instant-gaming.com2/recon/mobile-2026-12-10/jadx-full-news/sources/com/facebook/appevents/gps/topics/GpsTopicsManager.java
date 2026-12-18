package com.facebook.appevents.gps.topics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.a;
import kotlin.jvm.internal.k;
import z7.f;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class GpsTopicsManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final GpsTopicsManager f7594a = new GpsTopicsManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f7596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f7597d;

    static {
        String string = GpsTopicsManager.class.toString();
        k.e(string, "GpsTopicsManager::class.java.toString()");
        f7595b = string;
        f7596c = a.b(new m8.a() { // from class: com.facebook.appevents.gps.topics.GpsTopicsManager$executor$2
            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExecutorService invoke() {
                return Executors.newCachedThreadPool();
            }
        });
        f7597d = new AtomicBoolean(false);
    }

    private GpsTopicsManager() {
    }

    public static final void a() {
        if (m4.a.c(GpsTopicsManager.class)) {
            return;
        }
        try {
            f7597d.set(true);
        } catch (Throwable th) {
            m4.a.b(th, GpsTopicsManager.class);
        }
    }
}
