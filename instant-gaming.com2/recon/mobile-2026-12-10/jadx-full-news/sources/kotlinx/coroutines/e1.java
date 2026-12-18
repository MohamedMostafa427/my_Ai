package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e1 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f15139e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f15140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private kotlin.collections.d f15141i;

    public static /* synthetic */ void K0(e1 e1Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        e1Var.J0(z10);
    }

    private final long L0(boolean z10) {
        return z10 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void P0(e1 e1Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        e1Var.O0(z10);
    }

    @Override // kotlinx.coroutines.h0
    public final h0 H0(int i10, String str) {
        x8.l.a(i10);
        return x8.l.b(this, str);
    }

    public final void J0(boolean z10) {
        long jL0 = this.f15139e - L0(z10);
        this.f15139e = jL0;
        if (jL0 <= 0 && this.f15140h) {
            shutdown();
        }
    }

    public final void M0(v0 v0Var) {
        kotlin.collections.d dVar = this.f15141i;
        if (dVar == null) {
            dVar = new kotlin.collections.d();
            this.f15141i = dVar;
        }
        dVar.addLast(v0Var);
    }

    protected long N0() {
        kotlin.collections.d dVar = this.f15141i;
        return (dVar == null || dVar.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void O0(boolean z10) {
        this.f15139e += L0(z10);
        if (z10) {
            return;
        }
        this.f15140h = true;
    }

    public final boolean Q0() {
        return this.f15139e >= L0(true);
    }

    public final boolean R0() {
        kotlin.collections.d dVar = this.f15141i;
        if (dVar != null) {
            return dVar.isEmpty();
        }
        return true;
    }

    public abstract long S0();

    public final boolean T0() {
        v0 v0Var;
        kotlin.collections.d dVar = this.f15141i;
        if (dVar == null || (v0Var = (v0) dVar.s()) == null) {
            return false;
        }
        v0Var.run();
        return true;
    }

    public boolean U0() {
        return false;
    }

    public abstract void shutdown();
}
