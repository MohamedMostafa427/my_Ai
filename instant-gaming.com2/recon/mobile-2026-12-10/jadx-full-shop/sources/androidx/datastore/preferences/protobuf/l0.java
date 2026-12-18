package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l0 f3247c = new l0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f3248d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f3250b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f3249a = new v();

    private l0() {
    }

    public static l0 a() {
        return f3247c;
    }

    public p0 b(Class cls, p0 p0Var) {
        q.b(cls, "messageType");
        q.b(p0Var, "schema");
        return (p0) this.f3250b.putIfAbsent(cls, p0Var);
    }

    public p0 c(Class cls) {
        p0 p0VarB;
        q.b(cls, "messageType");
        p0 p0VarA = (p0) this.f3250b.get(cls);
        return (p0VarA != null || (p0VarB = b(cls, (p0VarA = this.f3249a.a(cls)))) == null) ? p0VarA : p0VarB;
    }

    public p0 d(Object obj) {
        return c(obj.getClass());
    }
}
