package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c0 f11713a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c0 f11714b = new d0();

    static c0 a() {
        return f11713a;
    }

    static c0 b() {
        return f11714b;
    }

    private static c0 c() {
        try {
            return (c0) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
