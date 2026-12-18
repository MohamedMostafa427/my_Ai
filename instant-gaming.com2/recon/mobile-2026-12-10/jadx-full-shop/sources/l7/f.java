package l7;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f15529e = new f(g.f15534b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f15531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15533d;

    private f(g gVar, int i10, int i11, int i12) {
        this.f15531b = gVar;
        this.f15530a = i10;
        this.f15532c = i11;
        this.f15533d = i12;
    }

    f a(int i10) {
        int i11;
        g gVarA = this.f15531b;
        int i12 = this.f15530a;
        int i13 = this.f15533d;
        if (i12 == 4 || i12 == 2) {
            int i14 = d.f15522c[i12][0];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            gVarA = gVarA.a(i15, i16);
            i13 += i16;
            i12 = 0;
        }
        int i17 = this.f15532c;
        if (i17 == 0 || i17 == 31) {
            i11 = 18;
        } else {
            i11 = i17 == 62 ? 9 : 8;
        }
        f fVar = new f(gVarA, i12, i17 + 1, i13 + i11);
        return fVar.f15532c == 2078 ? fVar.b(i10 + 1) : fVar;
    }

    f b(int i10) {
        int i11 = this.f15532c;
        return i11 == 0 ? this : new f(this.f15531b.b(i10 - i11, i11), this.f15530a, 0, this.f15533d);
    }

    int c() {
        return this.f15532c;
    }

    int d() {
        return this.f15533d;
    }

    int e() {
        return this.f15530a;
    }

    boolean f(f fVar) {
        int i10;
        int i11 = this.f15533d + (d.f15522c[this.f15530a][fVar.f15530a] >> 16);
        int i12 = fVar.f15532c;
        if (i12 > 0 && ((i10 = this.f15532c) == 0 || i10 > i12)) {
            i11 += 10;
        }
        return i11 <= fVar.f15533d;
    }

    f g(int i10, int i11) {
        int i12 = this.f15533d;
        g gVarA = this.f15531b;
        int i13 = this.f15530a;
        if (i10 != i13) {
            int i14 = d.f15522c[i13][i10];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            gVarA = gVarA.a(i15, i16);
            i12 += i16;
        }
        int i17 = i10 == 2 ? 4 : 5;
        return new f(gVarA.a(i11, i17), i10, 0, i12 + i17);
    }

    f h(int i10, int i11) {
        g gVar = this.f15531b;
        int i12 = this.f15530a;
        int i13 = i12 == 2 ? 4 : 5;
        return new f(gVar.a(d.f15524e[i12][i10], i13).a(i11, 5), this.f15530a, 0, this.f15533d + i13 + 5);
    }

    m7.a i(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (g gVarD = b(bArr.length).f15531b; gVarD != null; gVarD = gVarD.d()) {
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
        return String.format("%s bits=%d bytes=%d", d.f15521b[this.f15530a], Integer.valueOf(this.f15533d), Integer.valueOf(this.f15532c));
    }
}
