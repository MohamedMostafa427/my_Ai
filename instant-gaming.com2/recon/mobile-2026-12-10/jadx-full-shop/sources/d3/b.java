package d3;

import p3.k;
import w2.c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f13032a;

    public b(byte[] bArr) {
        this.f13032a = (byte[]) k.e(bArr);
    }

    @Override // w2.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f13032a;
    }

    @Override // w2.c
    public int c() {
        return this.f13032a.length;
    }

    @Override // w2.c
    public Class d() {
        return byte[].class;
    }

    @Override // w2.c
    public void a() {
    }
}
