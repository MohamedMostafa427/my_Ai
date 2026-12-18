package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
