package l7;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class b extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f15518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f15519d;

    b(g gVar, int i10, int i11) {
        super(gVar);
        this.f15518c = (short) i10;
        this.f15519d = (short) i11;
    }

    @Override // l7.g
    public void c(m7.a aVar, byte[] bArr) {
        int i10 = 0;
        while (true) {
            short s10 = this.f15519d;
            if (i10 >= s10) {
                return;
            }
            if (i10 == 0 || (i10 == 31 && s10 <= 62)) {
                aVar.f(31, 5);
                short s11 = this.f15519d;
                if (s11 > 62) {
                    aVar.f(s11 - 31, 16);
                } else if (i10 == 0) {
                    aVar.f(Math.min((int) s11, 31), 5);
                } else {
                    aVar.f(s11 - 31, 5);
                }
            }
            aVar.f(bArr[this.f15518c + i10], 8);
            i10++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f15518c);
        sb.append("::");
        sb.append((this.f15518c + this.f15519d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
