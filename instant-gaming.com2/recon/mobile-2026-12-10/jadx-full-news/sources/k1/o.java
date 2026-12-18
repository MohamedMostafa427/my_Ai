package k1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        kotlin.jvm.internal.k.f(f10, "f");
        r(f10, 0);
        r(f10, 2);
        r(f10, 4);
        r(f10, 6);
    }
}
