package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c2 extends h0 {
    @Override // kotlinx.coroutines.h0
    public h0 H0(int i10, String str) {
        x8.l.a(i10);
        return x8.l.b(this, str);
    }

    public abstract c2 J0();

    protected final String K0() {
        c2 c2VarJ0;
        c2 c2VarC = y0.c();
        if (this == c2VarC) {
            return "Dispatchers.Main";
        }
        try {
            c2VarJ0 = c2VarC.J0();
        } catch (UnsupportedOperationException unused) {
            c2VarJ0 = null;
        }
        if (this == c2VarJ0) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
