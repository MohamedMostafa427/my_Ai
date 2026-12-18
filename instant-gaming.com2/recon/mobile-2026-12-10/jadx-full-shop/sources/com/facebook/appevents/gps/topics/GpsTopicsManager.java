package com.facebook.appevents.gps.topics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.a;
import kotlin.jvm.internal.j;
import z7.f;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class GpsTopicsManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final GpsTopicsManager f7607a = new GpsTopicsManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f7609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f7610d;

    static {
        String string = GpsTopicsManager.class.toString();
        j.e(string, "GpsTopicsManager::class.java.toString()");
        f7608b = string;
        f7609c = a.b(new m8.a() { // from class: com.facebook.appevents.gps.topics.GpsTopicsManager$executor$2
            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExecutorService invoke() {
                return Executors.newCachedThreadPool();
            }
        });
        f7610d = new AtomicBoolean(false);
    }

    private GpsTopicsManager() {
    }

    public static final void a() {
        if (m4.a.c(GpsTopicsManager.class)) {
            return;
        }
        try {
            f7610d.set(true);
        } catch (Throwable th) {
            m4.a.b(th, GpsTopicsManager.class);
        }
    }
}
