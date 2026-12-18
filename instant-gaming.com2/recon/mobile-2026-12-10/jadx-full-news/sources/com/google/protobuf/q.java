package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o f12763a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o f12764b = c();

    static o a() {
        o oVar = f12764b;
        if (oVar != null) {
            return oVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static o b() {
        return f12763a;
    }

    private static o c() {
        try {
            return (o) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
