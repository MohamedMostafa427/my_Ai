package v7;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Mode f17760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ErrorCorrectionLevel f17761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u7.a f17762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17763d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f17764e;

    public static boolean b(int i10) {
        return i10 >= 0 && i10 < 8;
    }

    public b a() {
        return this.f17764e;
    }

    public void c(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f17761b = errorCorrectionLevel;
    }

    public void d(int i10) {
        this.f17763d = i10;
    }

    public void e(b bVar) {
        this.f17764e = bVar;
    }

    public void f(Mode mode) {
        this.f17760a = mode;
    }

    public void g(u7.a aVar) {
        this.f17762c = aVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f17760a);
        sb.append("\n ecLevel: ");
        sb.append(this.f17761b);
        sb.append("\n version: ");
        sb.append(this.f17762c);
        sb.append("\n maskPattern: ");
        sb.append(this.f17763d);
        if (this.f17764e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f17764e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
