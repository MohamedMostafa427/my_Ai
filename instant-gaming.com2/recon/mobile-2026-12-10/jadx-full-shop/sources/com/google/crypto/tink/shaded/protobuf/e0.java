package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c0 f11727a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c0 f11728b = new d0();

    static c0 a() {
        return f11727a;
    }

    static c0 b() {
        return f11728b;
    }

    private static c0 c() {
        try {
            return (c0) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
