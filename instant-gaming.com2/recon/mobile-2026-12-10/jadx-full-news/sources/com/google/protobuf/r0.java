package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p0 f12771a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p0 f12772b = new q0();

    static p0 a() {
        return f12771a;
    }

    static p0 b() {
        return f12772b;
    }

    private static p0 c() {
        try {
            return (p0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
