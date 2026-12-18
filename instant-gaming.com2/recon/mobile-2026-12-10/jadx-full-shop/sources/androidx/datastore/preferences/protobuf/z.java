package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x f3340a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x f3341b = new y();

    static x a() {
        return f3340a;
    }

    static x b() {
        return f3341b;
    }

    private static x c() {
        if (l0.f3248d) {
            return null;
        }
        try {
            return (x) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
