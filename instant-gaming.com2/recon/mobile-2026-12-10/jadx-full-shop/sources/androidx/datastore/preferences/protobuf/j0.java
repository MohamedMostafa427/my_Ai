package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h0 f3240a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h0 f3241b = new i0();

    static h0 a() {
        return f3240a;
    }

    static h0 b() {
        return f3241b;
    }

    private static h0 c() {
        if (l0.f3248d) {
            return null;
        }
        try {
            return (h0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
