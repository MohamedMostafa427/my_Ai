package p7;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SymbolShapeHint f16634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f16635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f16636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f16638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16639g;

    h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i10 = 0; i10 < length; i10++) {
            char c10 = (char) (bytes[i10] & 255);
            if (c10 == '?' && str.charAt(i10) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c10);
        }
        this.f16633a = sb.toString();
        this.f16634b = SymbolShapeHint.FORCE_NONE;
        this.f16635c = new StringBuilder(str.length());
        this.f16637e = -1;
    }

    private int h() {
        return this.f16633a.length() - this.f16639g;
    }

    public int a() {
        return this.f16635c.length();
    }

    public StringBuilder b() {
        return this.f16635c;
    }

    public char c() {
        return this.f16633a.charAt(this.f16636d);
    }

    public String d() {
        return this.f16633a;
    }

    public int e() {
        return this.f16637e;
    }

    public int f() {
        return h() - this.f16636d;
    }

    public k g() {
        return this.f16638f;
    }

    public boolean i() {
        return this.f16636d < h();
    }

    public void j() {
        this.f16637e = -1;
    }

    public void k() {
        this.f16638f = null;
    }

    public void m(int i10) {
        this.f16639g = i10;
    }

    public void n(SymbolShapeHint symbolShapeHint) {
        this.f16634b = symbolShapeHint;
    }

    public void o(int i10) {
        this.f16637e = i10;
    }

    public void p() {
        q(a());
    }

    public void q(int i10) {
        k kVar = this.f16638f;
        if (kVar == null || i10 > kVar.a()) {
            this.f16638f = k.l(i10, this.f16634b, null, null, true);
        }
    }

    public void r(char c10) {
        this.f16635c.append(c10);
    }

    public void s(String str) {
        this.f16635c.append(str);
    }

    public void l(com.google.zxing.a aVar, com.google.zxing.a aVar2) {
    }
}
