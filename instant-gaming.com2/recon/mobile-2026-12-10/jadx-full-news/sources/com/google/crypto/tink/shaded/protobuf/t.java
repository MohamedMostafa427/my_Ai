package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
class t implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t f11809a = new t();

    private t() {
    }

    public static t c() {
        return f11809a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g0
    public f0 a(Class cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (f0) GeneratedMessageLite.r(cls.asSubclass(GeneratedMessageLite.class)).g();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g0
    public boolean b(Class cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }
}
