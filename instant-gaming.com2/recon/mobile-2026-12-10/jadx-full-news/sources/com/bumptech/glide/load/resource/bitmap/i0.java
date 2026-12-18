package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f7005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f7006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final File f7007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile i0 f7008h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7011c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f7012d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7009a = 20000;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f7005e = i10 < 29;
        f7006f = i10 >= 28;
        f7007g = new File("/proc/self/fd");
    }

    i0() {
    }

    private boolean a() {
        return f7005e && !this.f7012d.get();
    }

    public static i0 b() {
        if (f7008h == null) {
            synchronized (i0.class) {
                try {
                    if (f7008h == null) {
                        f7008h = new i0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f7008h;
    }

    private int c() {
        if (e()) {
            return 500;
        }
        return this.f7009a;
    }

    private synchronized boolean d() {
        try {
            boolean z10 = true;
            int i10 = this.f7010b + 1;
            this.f7010b = i10;
            if (i10 >= 50) {
                this.f7010b = 0;
                if (f7007g.list().length >= c()) {
                    z10 = false;
                }
                this.f7011c = z10;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f7011c;
    }

    private static boolean e() {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean f(int i10, int i11, boolean z10, boolean z11) {
        return z10 && f7006f && !a() && !z11 && i10 >= 0 && i11 >= 0 && d();
    }

    boolean g(int i10, int i11, BitmapFactory.Options options, boolean z10, boolean z11) {
        boolean zF = f(i10, i11, z10, z11);
        if (zF) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zF;
    }

    public void h() {
        p3.l.b();
        this.f7012d.set(true);
    }
}
