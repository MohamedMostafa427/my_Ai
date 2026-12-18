package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x f3345a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x f3346b = new y();

    static x a() {
        return f3345a;
    }

    static x b() {
        return f3346b;
    }

    private static x c() {
        if (l0.f3253d) {
            return null;
        }
        try {
            return (x) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
