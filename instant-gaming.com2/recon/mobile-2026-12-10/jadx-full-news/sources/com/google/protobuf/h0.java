package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f12688a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0 f12689b = new g0();

    static f0 a() {
        return f12688a;
    }

    static f0 b() {
        return f12689b;
    }

    private static f0 c() {
        try {
            return (f0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
