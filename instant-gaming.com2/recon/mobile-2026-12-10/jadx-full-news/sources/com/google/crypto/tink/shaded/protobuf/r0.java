package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r0 f11803c = new r0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f11805b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w0 f11804a = new a0();

    private r0() {
    }

    public static r0 a() {
        return f11803c;
    }

    public v0 b(Class cls, v0 v0Var) {
        v.b(cls, "messageType");
        v.b(v0Var, "schema");
        return (v0) this.f11805b.putIfAbsent(cls, v0Var);
    }

    public v0 c(Class cls) {
        v0 v0VarB;
        v.b(cls, "messageType");
        v0 v0VarA = (v0) this.f11805b.get(cls);
        return (v0VarA != null || (v0VarB = b(cls, (v0VarA = this.f11804a.a(cls)))) == null) ? v0VarA : v0VarB;
    }

    public v0 d(Object obj) {
        return c(obj.getClass());
    }
}
