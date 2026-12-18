package x8;

import kotlinx.coroutines.n2;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.d f18582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f18583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n2[] f18584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18585d;

    public n0(kotlin.coroutines.d dVar, int i10) {
        this.f18582a = dVar;
        this.f18583b = new Object[i10];
        this.f18584c = new n2[i10];
    }

    public final void a(n2 n2Var, Object obj) {
        Object[] objArr = this.f18583b;
        int i10 = this.f18585d;
        objArr[i10] = obj;
        n2[] n2VarArr = this.f18584c;
        this.f18585d = i10 + 1;
        kotlin.jvm.internal.j.d(n2Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        n2VarArr[i10] = n2Var;
    }

    public final void b(kotlin.coroutines.d dVar) {
        int length = this.f18584c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            n2 n2Var = this.f18584c[length];
            kotlin.jvm.internal.j.c(n2Var);
            n2Var.V(dVar, this.f18583b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}
