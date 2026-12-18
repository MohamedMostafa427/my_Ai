package q5;

import android.content.Context;
import android.graphics.Color;
import com.google.firebase.perf.util.Constants;
import k5.c;
import u5.b;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f16873f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f16877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f16878e;

    public a(Context context) {
        this(b.b(context, c.f14403u, false), o5.a.b(context, c.f14401t, 0), o5.a.b(context, c.f14399s, 0), o5.a.b(context, c.f14391o, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean f(int i10) {
        return g0.a.k(i10, Constants.MAX_HOST_LENGTH) == this.f16877d;
    }

    public float a(float f10) {
        float f11 = this.f16878e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i10, float f10) {
        int i11;
        float fA = a(f10);
        int iAlpha = Color.alpha(i10);
        int iJ = o5.a.j(g0.a.k(i10, Constants.MAX_HOST_LENGTH), this.f16875b, fA);
        if (fA > 0.0f && (i11 = this.f16876c) != 0) {
            iJ = o5.a.i(iJ, g0.a.k(i11, f16873f));
        }
        return g0.a.k(iJ, iAlpha);
    }

    public int c(int i10, float f10) {
        return (this.f16874a && f(i10)) ? b(i10, f10) : i10;
    }

    public int d(float f10) {
        return c(this.f16877d, f10);
    }

    public boolean e() {
        return this.f16874a;
    }

    public a(boolean z10, int i10, int i11, int i12, float f10) {
        this.f16874a = z10;
        this.f16875b = i10;
        this.f16876c = i11;
        this.f16877d = i12;
        this.f16878e = f10;
    }
}
