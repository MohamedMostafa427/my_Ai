package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class f3244a = c();

    public static k a() {
        k kVarB = b("getEmptyRegistry");
        return kVarB != null ? kVarB : k.f3248c;
    }

    private static final k b(String str) {
        Class cls = f3244a;
        if (cls == null) {
            return null;
        }
        try {
            return (k) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    static Class c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
