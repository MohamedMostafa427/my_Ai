package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f12702a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0 f12703b = new g0();

    static f0 a() {
        return f12702a;
    }

    static f0 b() {
        return f12703b;
    }

    private static f0 c() {
        try {
            return (f0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
