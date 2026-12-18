package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l0 f3252c = new l0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f3253d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f3255b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f3254a = new v();

    private l0() {
    }

    public static l0 a() {
        return f3252c;
    }

    public p0 b(Class cls, p0 p0Var) {
        q.b(cls, "messageType");
        q.b(p0Var, "schema");
        return (p0) this.f3255b.putIfAbsent(cls, p0Var);
    }

    public p0 c(Class cls) {
        p0 p0VarB;
        q.b(cls, "messageType");
        p0 p0VarA = (p0) this.f3255b.get(cls);
        return (p0VarA != null || (p0VarB = b(cls, (p0VarA = this.f3254a.a(cls)))) == null) ? p0VarA : p0VarB;
    }

    public p0 d(Object obj) {
        return c(obj.getClass());
    }
}
