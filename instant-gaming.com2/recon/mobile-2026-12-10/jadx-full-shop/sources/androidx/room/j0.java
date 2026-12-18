package androidx.room;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {
    public static final Object b(o oVar, String str, e8.c cVar) {
        Object objA = oVar.a(str, new m8.l() { // from class: androidx.room.i0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(j0.c((z1.d) obj));
            }
        }, cVar);
        return objA == kotlin.coroutines.intrinsics.a.f() ? objA : z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(z1.d it) {
        kotlin.jvm.internal.j.f(it, "it");
        return it.A0();
    }
}
