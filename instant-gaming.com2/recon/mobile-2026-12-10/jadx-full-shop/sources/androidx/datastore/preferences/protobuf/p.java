package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class p implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p f3266a = new p();

    private p() {
    }

    public static p c() {
        return f3266a;
    }

    @Override // androidx.datastore.preferences.protobuf.b0
    public a0 a(Class cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (a0) GeneratedMessageLite.q(cls.asSubclass(GeneratedMessageLite.class)).f();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.b0
    public boolean b(Class cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }
}
