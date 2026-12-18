package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class f11792a = c();

    public static n a() {
        n nVarB = b("getEmptyRegistry");
        return nVarB != null ? nVarB : n.f11795d;
    }

    private static final n b(String str) {
        Class cls = f11792a;
        if (cls == null) {
            return null;
        }
        try {
            return (n) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    static Class c() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
