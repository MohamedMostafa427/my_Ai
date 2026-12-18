package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class v1 extends y1 implements y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f15349e;

    public v1(u1 u1Var) {
        super(true);
        n0(u1Var);
        this.f15349e = R0();
    }

    private final boolean R0() {
        y1 y1VarV;
        s sVarE0 = e0();
        t tVar = sVarE0 instanceof t ? (t) sVarE0 : null;
        if (tVar != null && (y1VarV = tVar.v()) != null) {
            while (!y1VarV.X()) {
                s sVarE1 = y1VarV.e0();
                t tVar2 = sVarE1 instanceof t ? (t) sVarE1 : null;
                if (tVar2 == null || (y1VarV = tVar2.v()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.y1
    public boolean X() {
        return this.f15349e;
    }

    @Override // kotlinx.coroutines.y1
    public boolean Y() {
        return true;
    }
}
