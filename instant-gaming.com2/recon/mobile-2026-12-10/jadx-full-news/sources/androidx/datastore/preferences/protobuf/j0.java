package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h0 f3245a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h0 f3246b = new i0();

    static h0 a() {
        return f3245a;
    }

    static h0 b() {
        return f3246b;
    }

    private static h0 c() {
        if (l0.f3253d) {
            return null;
        }
        try {
            return (h0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
