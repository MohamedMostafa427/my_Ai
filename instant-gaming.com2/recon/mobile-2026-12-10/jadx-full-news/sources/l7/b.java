package l7;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class b extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f15502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f15503d;

    b(g gVar, int i10, int i11) {
        super(gVar);
        this.f15502c = (short) i10;
        this.f15503d = (short) i11;
    }

    @Override // l7.g
    public void c(m7.a aVar, byte[] bArr) {
        int i10 = 0;
        while (true) {
            short s10 = this.f15503d;
            if (i10 >= s10) {
                return;
            }
            if (i10 == 0 || (i10 == 31 && s10 <= 62)) {
                aVar.f(31, 5);
                short s11 = this.f15503d;
                if (s11 > 62) {
                    aVar.f(s11 - 31, 16);
                } else if (i10 == 0) {
                    aVar.f(Math.min((int) s11, 31), 5);
                } else {
                    aVar.f(s11 - 31, 5);
                }
            }
            aVar.f(bArr[this.f15502c + i10], 8);
            i10++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f15502c);
        sb.append("::");
        sb.append((this.f15502c + this.f15503d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
