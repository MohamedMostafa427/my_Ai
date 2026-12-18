package l7;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f15513e = new f(g.f15518b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f15515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15517d;

    private f(g gVar, int i10, int i11, int i12) {
        this.f15515b = gVar;
        this.f15514a = i10;
        this.f15516c = i11;
        this.f15517d = i12;
    }

    f a(int i10) {
        int i11;
        g gVarA = this.f15515b;
        int i12 = this.f15514a;
        int i13 = this.f15517d;
        if (i12 == 4 || i12 == 2) {
            int i14 = d.f15506c[i12][0];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            gVarA = gVarA.a(i15, i16);
            i13 += i16;
            i12 = 0;
        }
        int i17 = this.f15516c;
        if (i17 == 0 || i17 == 31) {
            i11 = 18;
        } else {
            i11 = i17 == 62 ? 9 : 8;
        }
        f fVar = new f(gVarA, i12, i17 + 1, i13 + i11);
        return fVar.f15516c == 2078 ? fVar.b(i10 + 1) : fVar;
    }

    f b(int i10) {
        int i11 = this.f15516c;
        return i11 == 0 ? this : new f(this.f15515b.b(i10 - i11, i11), this.f15514a, 0, this.f15517d);
    }

    int c() {
        return this.f15516c;
    }

    int d() {
        return this.f15517d;
    }

    int e() {
        return this.f15514a;
    }

    boolean f(f fVar) {
        int i10;
        int i11 = this.f15517d + (d.f15506c[this.f15514a][fVar.f15514a] >> 16);
        int i12 = fVar.f15516c;
        if (i12 > 0 && ((i10 = this.f15516c) == 0 || i10 > i12)) {
            i11 += 10;
        }
        return i11 <= fVar.f15517d;
    }

    f g(int i10, int i11) {
        int i12 = this.f15517d;
        g gVarA = this.f15515b;
        int i13 = this.f15514a;
        if (i10 != i13) {
            int i14 = d.f15506c[i13][i10];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            gVarA = gVarA.a(i15, i16);
            i12 += i16;
        }
        int i17 = i10 == 2 ? 4 : 5;
        return new f(gVarA.a(i11, i17), i10, 0, i12 + i17);
    }

    f h(int i10, int i11) {
        g gVar = this.f15515b;
        int i12 = this.f15514a;
        int i13 = i12 == 2 ? 4 : 5;
        return new f(gVar.a(d.f15508e[i12][i10], i13).a(i11, 5), this.f15514a, 0, this.f15517d + i13 + 5);
    }

    m7.a i(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (g gVarD = b(bArr.length).f15515b; gVarD != null; gVarD = gVarD.d()) {
            linkedList.addFirst(gVarD);
        }
        m7.a aVar = new m7.a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.f15505b[this.f15514a], Integer.valueOf(this.f15517d), Integer.valueOf(this.f15516c));
    }
}
