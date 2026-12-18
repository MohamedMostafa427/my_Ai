package x8;

import kotlinx.coroutines.n2;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.d f18566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f18567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n2[] f18568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18569d;

    public n0(kotlin.coroutines.d dVar, int i10) {
        this.f18566a = dVar;
        this.f18567b = new Object[i10];
        this.f18568c = new n2[i10];
    }

    public final void a(n2 n2Var, Object obj) {
        Object[] objArr = this.f18567b;
        int i10 = this.f18569d;
        objArr[i10] = obj;
        n2[] n2VarArr = this.f18568c;
        this.f18569d = i10 + 1;
        kotlin.jvm.internal.k.d(n2Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        n2VarArr[i10] = n2Var;
    }

    public final void b(kotlin.coroutines.d dVar) {
        int length = this.f18568c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            n2 n2Var = this.f18568c[length];
            kotlin.jvm.internal.k.c(n2Var);
            n2Var.V(dVar, this.f18567b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}
