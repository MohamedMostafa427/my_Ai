package k1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends d {
    public o() {
        super(null, 1, null);
    }

    private final void r(q qVar, int i10) {
        int i11 = i10 + 1;
        long jA = qVar.a(j()[i10], j()[i11]);
        j()[i10] = Float.intBitsToFloat((int) (jA >> 32));
        j()[i11] = Float.intBitsToFloat((int) (jA & 4294967295L));
    }

    public final void q(q f10) {
        kotlin.jvm.internal.j.f(f10, "f");
        r(f10, 0);
        r(f10, 2);
        r(f10, 4);
        r(f10, 6);
    }
}
