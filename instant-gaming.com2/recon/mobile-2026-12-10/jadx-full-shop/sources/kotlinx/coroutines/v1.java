package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class v1 extends y1 implements y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f15365e;

    public v1(u1 u1Var) {
        super(true);
        n0(u1Var);
        this.f15365e = R0();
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
        return this.f15365e;
    }

    @Override // kotlinx.coroutines.y1
    public boolean Y() {
        return true;
    }
}
