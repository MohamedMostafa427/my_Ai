package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m0 f1275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m0 f1276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m0 f1277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m0 f1278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m0 f1279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private m0 f1280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private m0 f1281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final r f1282i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1283j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1284k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f1285l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1286m;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f1291a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Typeface f1292c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f1293e;

        b(TextView textView, Typeface typeface, int i10) {
            this.f1291a = textView;
            this.f1292c = typeface;
            this.f1293e = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1291a.setTypeface(this.f1292c, this.f1293e);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class d {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class e {
        static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    q(TextView textView) {
        this.f1274a = textView;
        this.f1282i = new r(textView);
    }

    private void B(int i10, float f10) {
        this.f1282i.t(i10, f10);
    }

    private void C(Context context, o0 o0Var) {
        String strO;
        this.f1283j = o0Var.k(j.j.f13992f3, this.f1283j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int iK = o0Var.k(j.j.f14040o3, -1);
            this.f1284k = iK;
            if (iK != -1) {
                this.f1283j &= 2;
            }
        }
        int i11 = j.j.f14035n3;
        if (!o0Var.s(i11) && !o0Var.s(j.j.f14045p3)) {
            int i12 = j.j.f13986e3;
            if (o0Var.s(i12)) {
                this.f1286m = false;
                int iK2 = o0Var.k(i12, 1);
                if (iK2 == 1) {
                    this.f1285l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f1285l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f1285l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f1285l = null;
        int i13 = j.j.f14045p3;
        if (o0Var.s(i13)) {
            i11 = i13;
        }
        int i14 = this.f1284k;
        int i15 = this.f1283j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = o0Var.j(i11, this.f1283j, new a(i14, i15, new WeakReference(this.f1274a)));
                if (typefaceJ != null) {
                    if (i10 < 28 || this.f1284k == -1) {
                        this.f1285l = typefaceJ;
                    } else {
                        this.f1285l = e.a(Typeface.create(typefaceJ, 0), this.f1284k, (this.f1283j & 2) != 0);
                    }
                }
                this.f1286m = this.f1285l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1285l != null || (strO = o0Var.o(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1284k == -1) {
            this.f1285l = Typeface.create(strO, this.f1283j);
        } else {
            this.f1285l = e.a(Typeface.create(strO, 0), this.f1284k, (this.f1283j & 2) != 0);
        }
    }

    private void a(Drawable drawable, m0 m0Var) {
        if (drawable == null || m0Var == null) {
            return;
        }
        g.i(drawable, m0Var, this.f1274a.getDrawableState());
    }

    private static m0 d(Context context, g gVar, int i10) {
        ColorStateList colorStateListF = gVar.f(context, i10);
        if (colorStateListF == null) {
            return null;
        }
        m0 m0Var = new m0();
        m0Var.f1260d = true;
        m0Var.f1257a = colorStateListF;
        return m0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f1274a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f1274a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f1274a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f1274a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f1274a.getCompoundDrawables();
        TextView textView2 = this.f1274a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        m0 m0Var = this.f1281h;
        this.f1275b = m0Var;
        this.f1276c = m0Var;
        this.f1277d = m0Var;
        this.f1278e = m0Var;
        this.f1279f = m0Var;
        this.f1280g = m0Var;
    }

    void A(int i10, float f10) {
        if (v0.f1336c || l()) {
            return;
        }
        B(i10, f10);
    }

    void b() {
        if (this.f1275b != null || this.f1276c != null || this.f1277d != null || this.f1278e != null) {
            Drawable[] compoundDrawables = this.f1274a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1275b);
            a(compoundDrawables[1], this.f1276c);
            a(compoundDrawables[2], this.f1277d);
            a(compoundDrawables[3], this.f1278e);
        }
        if (this.f1279f == null && this.f1280g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f1274a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f1279f);
        a(compoundDrawablesRelative[2], this.f1280g);
    }

    void c() {
        this.f1282i.a();
    }

    int e() {
        return this.f1282i.f();
    }

    int f() {
        return this.f1282i.g();
    }

    int g() {
        return this.f1282i.h();
    }

    int[] h() {
        return this.f1282i.i();
    }

    int i() {
        return this.f1282i.j();
    }

    ColorStateList j() {
        m0 m0Var = this.f1281h;
        if (m0Var != null) {
            return m0Var.f1257a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        m0 m0Var = this.f1281h;
        if (m0Var != null) {
            return m0Var.f1258b;
        }
        return null;
    }

    boolean l() {
        return this.f1282i.n();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
    void m(AttributeSet attributeSet, int i10) {
        boolean zA;
        boolean z10;
        String strO;
        String strO2;
        int iA;
        float f10;
        Context context = this.f1274a.getContext();
        g gVarB = g.b();
        int[] iArr = j.j.f13959a0;
        o0 o0VarV = o0.v(context, attributeSet, iArr, i10, 0);
        TextView textView = this.f1274a;
        y0.h0(textView, textView.getContext(), iArr, attributeSet, o0VarV.r(), i10, 0);
        int iN = o0VarV.n(j.j.f13965b0, -1);
        int i11 = j.j.f13983e0;
        if (o0VarV.s(i11)) {
            this.f1275b = d(context, gVarB, o0VarV.n(i11, 0));
        }
        int i12 = j.j.f13971c0;
        if (o0VarV.s(i12)) {
            this.f1276c = d(context, gVarB, o0VarV.n(i12, 0));
        }
        int i13 = j.j.f13989f0;
        if (o0VarV.s(i13)) {
            this.f1277d = d(context, gVarB, o0VarV.n(i13, 0));
        }
        int i14 = j.j.f13977d0;
        if (o0VarV.s(i14)) {
            this.f1278e = d(context, gVarB, o0VarV.n(i14, 0));
        }
        int i15 = j.j.f13995g0;
        if (o0VarV.s(i15)) {
            this.f1279f = d(context, gVarB, o0VarV.n(i15, 0));
        }
        int i16 = j.j.f14001h0;
        if (o0VarV.s(i16)) {
            this.f1280g = d(context, gVarB, o0VarV.n(i16, 0));
        }
        o0VarV.x();
        boolean z11 = this.f1274a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z12 = true;
        if (iN != -1) {
            o0 o0VarT = o0.t(context, iN, j.j.f13974c3);
            if (z11) {
                zA = false;
                z10 = false;
            } else {
                int i17 = j.j.f14055r3;
                if (o0VarT.s(i17)) {
                    zA = o0VarT.a(i17, false);
                    z10 = true;
                } else {
                    zA = false;
                    z10 = false;
                }
            }
            C(context, o0VarT);
            int i18 = j.j.f14060s3;
            strO = o0VarT.s(i18) ? o0VarT.o(i18) : null;
            int i19 = j.j.f14050q3;
            strO2 = o0VarT.s(i19) ? o0VarT.o(i19) : null;
            o0VarT.x();
        } else {
            zA = false;
            z10 = false;
            strO = null;
            strO2 = null;
        }
        o0 o0VarV2 = o0.v(context, attributeSet, j.j.f13974c3, i10, 0);
        if (z11) {
            z12 = z10;
        } else {
            int i20 = j.j.f14055r3;
            if (o0VarV2.s(i20)) {
                zA = o0VarV2.a(i20, false);
            } else {
                z12 = z10;
            }
        }
        int i21 = Build.VERSION.SDK_INT;
        int i22 = j.j.f14060s3;
        if (o0VarV2.s(i22)) {
            strO = o0VarV2.o(i22);
        }
        int i23 = j.j.f14050q3;
        if (o0VarV2.s(i23)) {
            strO2 = o0VarV2.o(i23);
        }
        if (i21 >= 28) {
            int i24 = j.j.f13980d3;
            if (o0VarV2.s(i24) && o0VarV2.f(i24, -1) == 0) {
                this.f1274a.setTextSize(0, 0.0f);
            }
        }
        C(context, o0VarV2);
        o0VarV2.x();
        if (!z11 && z12) {
            s(zA);
        }
        Typeface typeface = this.f1285l;
        if (typeface != null) {
            if (this.f1284k == -1) {
                this.f1274a.setTypeface(typeface, this.f1283j);
            } else {
                this.f1274a.setTypeface(typeface);
            }
        }
        if (strO2 != null) {
            d.d(this.f1274a, strO2);
        }
        if (strO != null) {
            c.b(this.f1274a, c.a(strO));
        }
        this.f1282i.o(attributeSet, i10);
        if (v0.f1336c && this.f1282i.j() != 0) {
            int[] iArrI = this.f1282i.i();
            if (iArrI.length > 0) {
                if (d.a(this.f1274a) != -1.0f) {
                    d.b(this.f1274a, this.f1282i.g(), this.f1282i.f(), this.f1282i.h(), 0);
                } else {
                    d.c(this.f1274a, iArrI, 0);
                }
            }
        }
        o0 o0VarU = o0.u(context, attributeSet, j.j.f14007i0);
        int iN2 = o0VarU.n(j.j.f14047q0, -1);
        Drawable drawableC = iN2 != -1 ? gVarB.c(context, iN2) : null;
        int iN3 = o0VarU.n(j.j.f14072v0, -1);
        Drawable drawableC2 = iN3 != -1 ? gVarB.c(context, iN3) : null;
        int iN4 = o0VarU.n(j.j.f14052r0, -1);
        Drawable drawableC3 = iN4 != -1 ? gVarB.c(context, iN4) : null;
        int iN5 = o0VarU.n(j.j.f14037o0, -1);
        Drawable drawableC4 = iN5 != -1 ? gVarB.c(context, iN5) : null;
        int iN6 = o0VarU.n(j.j.f14057s0, -1);
        Drawable drawableC5 = iN6 != -1 ? gVarB.c(context, iN6) : null;
        int iN7 = o0VarU.n(j.j.f14042p0, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? gVarB.c(context, iN7) : null);
        int i25 = j.j.f14062t0;
        if (o0VarU.s(i25)) {
            androidx.core.widget.m.f(this.f1274a, o0VarU.c(i25));
        }
        int i26 = j.j.f14067u0;
        if (o0VarU.s(i26)) {
            androidx.core.widget.m.g(this.f1274a, a0.e(o0VarU.k(i26, -1), null));
        }
        int iF = o0VarU.f(j.j.f14082x0, -1);
        int iF2 = o0VarU.f(j.j.f14087y0, -1);
        int i27 = j.j.f14092z0;
        if (o0VarU.s(i27)) {
            TypedValue typedValueW = o0VarU.w(i27);
            if (typedValueW == null || typedValueW.type != 5) {
                f10 = o0VarU.f(i27, -1);
                iA = -1;
            } else {
                iA = p0.i.a(typedValueW.data);
                f10 = TypedValue.complexToFloat(typedValueW.data);
            }
        } else {
            iA = -1;
            f10 = -1.0f;
        }
        o0VarU.x();
        if (iF != -1) {
            androidx.core.widget.m.h(this.f1274a, iF);
        }
        if (iF2 != -1) {
            androidx.core.widget.m.i(this.f1274a, iF2);
        }
        if (f10 != -1.0f) {
            if (iA == -1) {
                androidx.core.widget.m.j(this.f1274a, (int) f10);
            } else {
                androidx.core.widget.m.k(this.f1274a, iA, f10);
            }
        }
    }

    void n(WeakReference weakReference, Typeface typeface) {
        if (this.f1286m) {
            this.f1285l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f1283j));
                } else {
                    textView.setTypeface(typeface, this.f1283j);
                }
            }
        }
    }

    void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (v0.f1336c) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i10) {
        String strO;
        o0 o0VarT = o0.t(context, i10, j.j.f13974c3);
        int i11 = j.j.f14055r3;
        if (o0VarT.s(i11)) {
            s(o0VarT.a(i11, false));
        }
        int i12 = j.j.f13980d3;
        if (o0VarT.s(i12) && o0VarT.f(i12, -1) == 0) {
            this.f1274a.setTextSize(0, 0.0f);
        }
        C(context, o0VarT);
        int i13 = j.j.f14050q3;
        if (o0VarT.s(i13) && (strO = o0VarT.o(i13)) != null) {
            d.d(this.f1274a, strO);
        }
        o0VarT.x();
        Typeface typeface = this.f1285l;
        if (typeface != null) {
            this.f1274a.setTypeface(typeface, this.f1283j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        t0.a.e(editorInfo, textView.getText());
    }

    void s(boolean z10) {
        this.f1274a.setAllCaps(z10);
    }

    void t(int i10, int i11, int i12, int i13) {
        this.f1282i.p(i10, i11, i12, i13);
    }

    void u(int[] iArr, int i10) {
        this.f1282i.q(iArr, i10);
    }

    void v(int i10) {
        this.f1282i.r(i10);
    }

    void w(ColorStateList colorStateList) {
        if (this.f1281h == null) {
            this.f1281h = new m0();
        }
        m0 m0Var = this.f1281h;
        m0Var.f1257a = colorStateList;
        m0Var.f1260d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f1281h == null) {
            this.f1281h = new m0();
        }
        m0 m0Var = this.f1281h;
        m0Var.f1258b = mode;
        m0Var.f1259c = mode != null;
        z();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends f0.h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1289c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f1287a = i10;
            this.f1288b = i11;
            this.f1289c = weakReference;
        }

        @Override // f0.h.e
        public void g(Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f1287a) != -1) {
                typeface = e.a(typeface, i10, (this.f1288b & 2) != 0);
            }
            q.this.n(this.f1289c, typeface);
        }

        @Override // f0.h.e
        public void f(int i10) {
        }
    }
}
