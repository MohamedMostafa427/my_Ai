package androidx.room;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {
    public static final Object b(o oVar, String str, e8.c cVar) {
        Object objA = oVar.a(str, new m8.l() { // from class: androidx.room.i0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(j0.c((z1.d) obj));
            }
        }, cVar);
        return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18828a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(z1.d it) {
        kotlin.jvm.internal.k.f(it, "it");
        return it.A0();
    }
}
