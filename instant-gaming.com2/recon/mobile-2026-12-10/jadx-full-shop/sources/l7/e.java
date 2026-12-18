package l7;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f15527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f15528d;

    e(g gVar, int i10, int i11) {
        super(gVar);
        this.f15527c = (short) i10;
        this.f15528d = (short) i11;
    }

    @Override // l7.g
    void c(m7.a aVar, byte[] bArr) {
        aVar.f(this.f15527c, this.f15528d);
    }

    public String toString() {
        short s10 = this.f15527c;
        short s11 = this.f15528d;
        return "<" + Integer.toBinaryString((s10 & ((1 << s11) - 1)) | (1 << s11) | (1 << this.f15528d)).substring(1) + '>';
    }
}
