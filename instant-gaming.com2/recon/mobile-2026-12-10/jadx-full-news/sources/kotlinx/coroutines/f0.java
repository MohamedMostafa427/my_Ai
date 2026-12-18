package kotlinx.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    private static final kotlin.coroutines.d d(kotlin.coroutines.d dVar, kotlin.coroutines.d dVar2, final boolean z10) {
        boolean zH = h(dVar);
        boolean zH2 = h(dVar2);
        if (!zH && !zH2) {
            return dVar.f(dVar2);
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = dVar2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f14977a;
        kotlin.coroutines.d dVar3 = (kotlin.coroutines.d) dVar.j0(emptyCoroutineContext, new m8.p() { // from class: kotlinx.coroutines.d0
            @Override // m8.p
            public final Object invoke(Object obj, Object obj2) {
                return f0.e(ref$ObjectRef, z10, (kotlin.coroutines.d) obj, (kotlin.coroutines.d.b) obj2);
            }
        });
        if (zH2) {
            ref$ObjectRef.element = ((kotlin.coroutines.d) ref$ObjectRef.element).j0(emptyCoroutineContext, new m8.p() { // from class: kotlinx.coroutines.e0
                @Override // m8.p
                public final Object invoke(Object obj, Object obj2) {
                    return f0.f((kotlin.coroutines.d) obj, (kotlin.coroutines.d.b) obj2);
                }
            });
        }
        return dVar3.f((kotlin.coroutines.d) ref$ObjectRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.coroutines.d e(Ref$ObjectRef ref$ObjectRef, boolean z10, kotlin.coroutines.d dVar, kotlin.coroutines.d.b bVar) {
        return dVar.f(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.coroutines.d f(kotlin.coroutines.d dVar, kotlin.coroutines.d.b bVar) {
        return dVar.f(bVar);
    }

    public static final String g(kotlin.coroutines.d dVar) {
        return null;
    }

    private static final boolean h(kotlin.coroutines.d dVar) {
        return ((Boolean) dVar.j0(Boolean.FALSE, new m8.p() { // from class: kotlinx.coroutines.c0
            @Override // m8.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(f0.i(((Boolean) obj).booleanValue(), (kotlin.coroutines.d.b) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(boolean z10, kotlin.coroutines.d.b bVar) {
        return z10;
    }

    public static final kotlin.coroutines.d j(kotlin.coroutines.d dVar, kotlin.coroutines.d dVar2) {
        return !h(dVar2) ? dVar.f(dVar2) : d(dVar, dVar2, false);
    }

    public static final kotlin.coroutines.d k(l0 l0Var, kotlin.coroutines.d dVar) {
        kotlin.coroutines.d dVarD = d(l0Var.q(), dVar, true);
        return (dVarD == y0.a() || dVarD.a(kotlin.coroutines.c.f14981b) != null) ? dVarD : dVarD.f(y0.a());
    }

    public static final u2 l(kotlin.coroutines.jvm.internal.c cVar) {
        while (!(cVar instanceof u0) && (cVar = cVar.getCallerFrame()) != null) {
            if (cVar instanceof u2) {
                return (u2) cVar;
            }
        }
        return null;
    }

    public static final u2 m(e8.c cVar, kotlin.coroutines.d dVar, Object obj) {
        if (!(cVar instanceof kotlin.coroutines.jvm.internal.c) || dVar.a(v2.f15350a) == null) {
            return null;
        }
        u2 u2VarL = l((kotlin.coroutines.jvm.internal.c) cVar);
        if (u2VarL != null) {
            u2VarL.Y0(dVar, obj);
        }
        return u2VarL;
    }
}
