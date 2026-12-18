package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m0 f11813a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m0 f11814b = new n0();

    static m0 a() {
        return f11813a;
    }

    static m0 b() {
        return f11814b;
    }

    private static m0 c() {
        try {
            return (m0) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
