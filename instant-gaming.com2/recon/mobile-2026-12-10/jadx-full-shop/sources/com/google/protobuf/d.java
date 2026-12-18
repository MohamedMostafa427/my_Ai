package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f12638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f12639b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f12640c;

    static {
        f12640c = (f12638a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return f12639b;
    }

    static boolean c() {
        if (f12638a) {
            return true;
        }
        return (f12639b == null || f12640c) ? false : true;
    }
}
