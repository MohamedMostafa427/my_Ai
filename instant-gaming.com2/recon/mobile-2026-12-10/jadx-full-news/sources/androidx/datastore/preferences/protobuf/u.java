package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s f3300a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s f3301b = new t();

    static s a() {
        return f3300a;
    }

    static s b() {
        return f3301b;
    }

    private static s c() {
        if (l0.f3253d) {
            return null;
        }
        try {
            return (s) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
