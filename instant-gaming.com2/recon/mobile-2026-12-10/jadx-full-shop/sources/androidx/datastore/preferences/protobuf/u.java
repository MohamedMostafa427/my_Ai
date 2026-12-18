package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s f3295a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s f3296b = new t();

    static s a() {
        return f3295a;
    }

    static s b() {
        return f3296b;
    }

    private static s c() {
        if (l0.f3248d) {
            return null;
        }
        try {
            return (s) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
