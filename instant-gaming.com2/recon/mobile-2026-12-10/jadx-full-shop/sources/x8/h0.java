package x8;

import kotlinx.coroutines.n2;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f18560a = new a0("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m8.p f18561b = new m8.p() { // from class: x8.e0
        @Override // m8.p
        public final Object invoke(Object obj, Object obj2) {
            return h0.d(obj, (kotlin.coroutines.d.b) obj2);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m8.p f18562c = new m8.p() { // from class: x8.f0
        @Override // m8.p
        public final Object invoke(Object obj, Object obj2) {
            return h0.e((n2) obj, (kotlin.coroutines.d.b) obj2);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final m8.p f18563d = new m8.p() { // from class: x8.g0
        @Override // m8.p
        public final Object invoke(Object obj, Object obj2) {
            return h0.h((n0) obj, (kotlin.coroutines.d.b) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj, kotlin.coroutines.d.b bVar) {
        if (!(bVar instanceof n2)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n2 e(n2 n2Var, kotlin.coroutines.d.b bVar) {
        if (n2Var != null) {
            return n2Var;
        }
        if (bVar instanceof n2) {
            return (n2) bVar;
        }
        return null;
    }

    public static final void f(kotlin.coroutines.d dVar, Object obj) {
        if (obj == f18560a) {
            return;
        }
        if (obj instanceof n0) {
            ((n0) obj).b(dVar);
            return;
        }
        Object objJ0 = dVar.j0(null, f18562c);
        kotlin.jvm.internal.j.d(objJ0, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((n2) objJ0).V(dVar, obj);
    }

    public static final Object g(kotlin.coroutines.d dVar) {
        Object objJ0 = dVar.j0(0, f18561b);
        kotlin.jvm.internal.j.c(objJ0);
        return objJ0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 h(n0 n0Var, kotlin.coroutines.d.b bVar) {
        if (bVar instanceof n2) {
            n2 n2Var = (n2) bVar;
            n0Var.a(n2Var, n2Var.s0(n0Var.f18582a));
        }
        return n0Var;
    }

    public static final Object i(kotlin.coroutines.d dVar, Object obj) {
        if (obj == null) {
            obj = g(dVar);
        }
        if (obj == 0) {
            return f18560a;
        }
        if (obj instanceof Integer) {
            return dVar.j0(new n0(dVar, ((Number) obj).intValue()), f18563d);
        }
        kotlin.jvm.internal.j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((n2) obj).s0(dVar);
    }
}
