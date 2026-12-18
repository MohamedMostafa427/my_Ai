package l7;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f15511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f15512d;

    e(g gVar, int i10, int i11) {
        super(gVar);
        this.f15511c = (short) i10;
        this.f15512d = (short) i11;
    }

    @Override // l7.g
    void c(m7.a aVar, byte[] bArr) {
        aVar.f(this.f15511c, this.f15512d);
    }

    public String toString() {
        short s10 = this.f15511c;
        short s11 = this.f15512d;
        return "<" + Integer.toBinaryString((s10 & ((1 << s11) - 1)) | (1 << s11) | (1 << this.f15512d)).substring(1) + '>';
    }
}
