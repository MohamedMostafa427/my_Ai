package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p0 f12785a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p0 f12786b = new q0();

    static p0 a() {
        return f12785a;
    }

    static p0 b() {
        return f12786b;
    }

    private static p0 c() {
        try {
            return (p0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
