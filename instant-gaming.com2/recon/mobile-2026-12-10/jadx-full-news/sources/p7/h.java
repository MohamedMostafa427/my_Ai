package p7;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SymbolShapeHint f16618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f16619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f16620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f16622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16623g;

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
        this.f16617a = sb.toString();
        this.f16618b = SymbolShapeHint.FORCE_NONE;
        this.f16619c = new StringBuilder(str.length());
        this.f16621e = -1;
    }

    private int h() {
        return this.f16617a.length() - this.f16623g;
    }

    public int a() {
        return this.f16619c.length();
    }

    public StringBuilder b() {
        return this.f16619c;
    }

    public char c() {
        return this.f16617a.charAt(this.f16620d);
    }

    public String d() {
        return this.f16617a;
    }

    public int e() {
        return this.f16621e;
    }

    public int f() {
        return h() - this.f16620d;
    }

    public k g() {
        return this.f16622f;
    }

    public boolean i() {
        return this.f16620d < h();
    }

    public void j() {
        this.f16621e = -1;
    }

    public void k() {
        this.f16622f = null;
    }

    public void m(int i10) {
        this.f16623g = i10;
    }

    public void n(SymbolShapeHint symbolShapeHint) {
        this.f16618b = symbolShapeHint;
    }

    public void o(int i10) {
        this.f16621e = i10;
    }

    public void p() {
        q(a());
    }

    public void q(int i10) {
        k kVar = this.f16622f;
        if (kVar == null || i10 > kVar.a()) {
            this.f16622f = k.l(i10, this.f16618b, null, null, true);
        }
    }

    public void r(char c10) {
        this.f16619c.append(c10);
    }

    public void s(String str) {
        this.f16619c.append(str);
    }

    public void l(com.google.zxing.a aVar, com.google.zxing.a aVar2) {
    }
}
