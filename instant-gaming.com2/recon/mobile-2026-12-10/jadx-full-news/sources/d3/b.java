package d3;

import p3.k;
import w2.c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f13015a;

    public b(byte[] bArr) {
        this.f13015a = (byte[]) k.e(bArr);
    }

    @Override // w2.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f13015a;
    }

    @Override // w2.c
    public int c() {
        return this.f13015a.length;
    }

    @Override // w2.c
    public Class d() {
        return byte[].class;
    }

    @Override // w2.c
    public void a() {
    }
}
