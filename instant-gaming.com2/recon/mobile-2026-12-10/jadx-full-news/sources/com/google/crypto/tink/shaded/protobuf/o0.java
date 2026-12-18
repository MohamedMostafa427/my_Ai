package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m0 f11799a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m0 f11800b = new n0();

    static m0 a() {
        return f11799a;
    }

    static m0 b() {
        return f11800b;
    }

    private static m0 c() {
        try {
            return (m0) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
