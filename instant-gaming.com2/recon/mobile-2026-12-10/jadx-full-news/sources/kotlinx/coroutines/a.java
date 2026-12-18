package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends y1 implements u1, e8.c, l0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.coroutines.d f15066e;

    public a(kotlin.coroutines.d dVar, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            n0((u1) dVar.a(u1.f15345f));
        }
        this.f15066e = dVar.f(this);
    }

    @Override // kotlinx.coroutines.y1
    protected final void B0(Object obj) {
        if (!(obj instanceof a0)) {
            T0(obj);
        } else {
            a0 a0Var = (a0) obj;
            S0(a0Var.f15068a, a0Var.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.y1
    public String N() {
        return n0.a(this) + " was cancelled";
    }

    protected void R0(Object obj) {
        D(obj);
    }

    public final void U0(CoroutineStart coroutineStart, Object obj, m8.p pVar) {
        coroutineStart.b(pVar, obj, this);
    }

    @Override // kotlinx.coroutines.y1, kotlinx.coroutines.u1
    public boolean b() {
        return super.b();
    }

    @Override // e8.c
    public final kotlin.coroutines.d getContext() {
        return this.f15066e;
    }

    @Override // kotlinx.coroutines.y1
    public final void m0(Throwable th) {
        j0.a(this.f15066e, th);
    }

    @Override // kotlinx.coroutines.l0
    public kotlin.coroutines.d q() {
        return this.f15066e;
    }

    @Override // e8.c
    public final void resumeWith(Object obj) {
        Object objV0 = v0(b0.b(obj));
        if (objV0 == z1.f15376b) {
            return;
        }
        R0(objV0);
    }

    @Override // kotlinx.coroutines.y1
    public String w0() {
        String strG = f0.g(this.f15066e);
        if (strG == null) {
            return super.w0();
        }
        return '\"' + strG + "\":" + super.w0();
    }

    protected void T0(Object obj) {
    }

    protected void S0(Throwable th, boolean z10) {
    }
}
