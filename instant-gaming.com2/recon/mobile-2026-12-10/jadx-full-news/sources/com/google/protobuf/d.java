package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f12624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f12625b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f12626c;

    static {
        f12626c = (f12624a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return f12625b;
    }

    static boolean c() {
        if (f12624a) {
            return true;
        }
        return (f12625b == null || f12626c) ? false : true;
    }
}
