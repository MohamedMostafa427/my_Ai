package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class t implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t f11823a = new t();

    private t() {
    }

    public static t c() {
        return f11823a;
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
