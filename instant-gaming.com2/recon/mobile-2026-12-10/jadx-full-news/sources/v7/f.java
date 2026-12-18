package v7;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Mode f17745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ErrorCorrectionLevel f17746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u7.a f17747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17748d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f17749e;

    public static boolean b(int i10) {
        return i10 >= 0 && i10 < 8;
    }

    public b a() {
        return this.f17749e;
    }

    public void c(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f17746b = errorCorrectionLevel;
    }

    public void d(int i10) {
        this.f17748d = i10;
    }

    public void e(b bVar) {
        this.f17749e = bVar;
    }

    public void f(Mode mode) {
        this.f17745a = mode;
    }

    public void g(u7.a aVar) {
        this.f17747c = aVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f17745a);
        sb.append("\n ecLevel: ");
        sb.append(this.f17746b);
        sb.append("\n version: ");
        sb.append(this.f17747c);
        sb.append("\n maskPattern: ");
        sb.append(this.f17748d);
        if (this.f17749e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f17749e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
