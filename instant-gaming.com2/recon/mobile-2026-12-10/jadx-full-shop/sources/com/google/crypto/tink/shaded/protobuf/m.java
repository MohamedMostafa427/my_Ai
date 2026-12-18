package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class f11806a = c();

    public static n a() {
        n nVarB = b("getEmptyRegistry");
        return nVarB != null ? nVarB : n.f11809d;
    }

    private static final n b(String str) {
        Class cls = f11806a;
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
