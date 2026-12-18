package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o f12777a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o f12778b = c();

    static o a() {
        o oVar = f12778b;
        if (oVar != null) {
            return oVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static o b() {
        return f12777a;
    }

    private static o c() {
        try {
            return (o) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
