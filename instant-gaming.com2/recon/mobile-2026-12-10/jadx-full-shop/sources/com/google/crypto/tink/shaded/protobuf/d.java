package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f11714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f11715b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f11716c;

    static {
        f11716c = (f11714a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return f11715b;
    }

    static boolean c() {
        if (f11714a) {
            return true;
        }
        return (f11715b == null || f11716c) ? false : true;
    }
}
