package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r0 f11817c = new r0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f11819b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w0 f11818a = new a0();

    private r0() {
    }

    public static r0 a() {
        return f11817c;
    }

    public v0 b(Class cls, v0 v0Var) {
        v.b(cls, "messageType");
        v.b(v0Var, "schema");
        return (v0) this.f11819b.putIfAbsent(cls, v0Var);
    }

    public v0 c(Class cls) {
        v0 v0VarB;
        v.b(cls, "messageType");
        v0 v0VarA = (v0) this.f11819b.get(cls);
        return (v0VarA != null || (v0VarB = b(cls, (v0VarA = this.f11818a.a(cls)))) == null) ? v0VarA : v0VarB;
    }

    public v0 d(Object obj) {
        return c(obj.getClass());
    }
}
