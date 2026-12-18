package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f11700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f11701b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f11702c;

    static {
        f11702c = (f11700a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return f11701b;
    }

    static boolean c() {
        if (f11700a) {
            return true;
        }
        return (f11701b == null || f11702c) ? false : true;
    }
}
