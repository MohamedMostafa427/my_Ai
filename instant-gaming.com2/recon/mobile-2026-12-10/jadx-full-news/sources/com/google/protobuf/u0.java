package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class u0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u0 f12780c = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f12782b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z0 f12781a = new d0();

    private u0() {
    }

    public static u0 a() {
        return f12780c;
    }

    public y0 b(Class cls, y0 y0Var) {
        v.b(cls, "messageType");
        v.b(y0Var, "schema");
        return (y0) this.f12782b.putIfAbsent(cls, y0Var);
    }

    public y0 c(Class cls) {
        y0 y0VarB;
        v.b(cls, "messageType");
        y0 y0VarA = (y0) this.f12782b.get(cls);
        return (y0VarA != null || (y0VarB = b(cls, (y0VarA = this.f12781a.a(cls)))) == null) ? y0VarA : y0VarB;
    }

    public y0 d(Object obj) {
        return c(obj.getClass());
    }
}
