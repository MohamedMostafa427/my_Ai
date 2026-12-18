package x8;

import kotlinx.coroutines.n2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f18544a = new a0("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m8.p f18545b = new m8.p() { // from class: x8.e0
        @Override // m8.p
        public final Object invoke(Object obj, Object obj2) {
            return h0.d(obj, (kotlin.coroutines.d.b) obj2);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m8.p f18546c = new m8.p() { // from class: x8.f0
        @Override // m8.p
        public final Object invoke(Object obj, Object obj2) {
            return h0.e((n2) obj, (kotlin.coroutines.d.b) obj2);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final m8.p f18547d = new m8.p() { // from class: x8.g0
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
        if (obj == f18544a) {
            return;
        }
        if (obj instanceof n0) {
            ((n0) obj).b(dVar);
            return;
        }
        Object objJ0 = dVar.j0(null, f18546c);
        kotlin.jvm.internal.k.d(objJ0, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((n2) objJ0).V(dVar, obj);
    }

    public static final Object g(kotlin.coroutines.d dVar) {
        Object objJ0 = dVar.j0(0, f18545b);
        kotlin.jvm.internal.k.c(objJ0);
        return objJ0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 h(n0 n0Var, kotlin.coroutines.d.b bVar) {
        if (bVar instanceof n2) {
            n2 n2Var = (n2) bVar;
            n0Var.a(n2Var, n2Var.s0(n0Var.f18566a));
        }
        return n0Var;
    }

    public static final Object i(kotlin.coroutines.d dVar, Object obj) {
        if (obj == null) {
            obj = g(dVar);
        }
        if (obj == 0) {
            return f18544a;
        }
        if (obj instanceof Integer) {
            return dVar.j0(new n0(dVar, ((Number) obj).intValue()), f18547d);
        }
        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((n2) obj).s0(dVar);
    }
}
