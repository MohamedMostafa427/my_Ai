package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class p implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p f3271a = new p();

    private p() {
    }

    public static p c() {
        return f3271a;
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
