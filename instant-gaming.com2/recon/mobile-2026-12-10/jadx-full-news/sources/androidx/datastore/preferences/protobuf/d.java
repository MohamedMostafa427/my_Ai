package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f3187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f3188b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f3189c;

    static {
        f3189c = (f3187a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return f3188b;
    }

    static boolean c() {
        if (f3187a) {
            return true;
        }
        return (f3188b == null || f3189c) ? false : true;
    }
}
