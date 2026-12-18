package x5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f18354m = new m(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e f18355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f18356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e f18357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    e f18358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f18359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    d f18360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    d f18361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    d f18362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f18363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    g f18364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    g f18365k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f18366l;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface c {
        d a(d dVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i10, int i11) {
        return c(context, i10, i11, 0);
    }

    private static b c(Context context, int i10, int i11, int i12) {
        return d(context, i10, i11, new x5.a(i12));
    }

    private static b d(Context context, int i10, int i11, d dVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i11, true);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(k5.m.f14782n9);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(k5.m.f14793o9, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(k5.m.f14826r9, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(k5.m.f14837s9, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(k5.m.f14815q9, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(k5.m.f14804p9, i12);
            d dVarM = m(typedArrayObtainStyledAttributes, k5.m.f14848t9, dVar);
            d dVarM2 = m(typedArrayObtainStyledAttributes, k5.m.f14881w9, dVarM);
            d dVarM3 = m(typedArrayObtainStyledAttributes, k5.m.f14892x9, dVarM);
            d dVarM4 = m(typedArrayObtainStyledAttributes, k5.m.f14870v9, dVarM);
            return new b().C(i13, dVarM2).G(i14, dVarM3).x(i15, dVarM4).t(i16, m(typedArrayObtainStyledAttributes, k5.m.f14859u9, dVarM));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i10, int i11) {
        return f(context, attributeSet, i10, i11, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return g(context, attributeSet, i10, i11, new x5.a(i12));
    }

    public static b g(Context context, AttributeSet attributeSet, int i10, int i11, d dVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k5.m.f14713h6, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(k5.m.f14724i6, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(k5.m.f14735j6, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, dVar);
    }

    public static d m(TypedArray typedArray, int i10, d dVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new x5.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new m(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return dVar;
    }

    public g h() {
        return this.f18365k;
    }

    public e i() {
        return this.f18358d;
    }

    public d j() {
        return this.f18362h;
    }

    public e k() {
        return this.f18357c;
    }

    public d l() {
        return this.f18361g;
    }

    public g n() {
        return this.f18366l;
    }

    public g o() {
        return this.f18364j;
    }

    public g p() {
        return this.f18363i;
    }

    public e q() {
        return this.f18355a;
    }

    public d r() {
        return this.f18359e;
    }

    public e s() {
        return this.f18356b;
    }

    public d t() {
        return this.f18360f;
    }

    public String toString() {
        return "[" + r() + ", " + t() + ", " + l() + ", " + j() + "]";
    }

    public boolean u() {
        return (this.f18356b instanceof n) && (this.f18355a instanceof n) && (this.f18357c instanceof n) && (this.f18358d instanceof n);
    }

    public boolean v(RectF rectF) {
        boolean z10 = this.f18366l.getClass().equals(g.class) && this.f18364j.getClass().equals(g.class) && this.f18363i.getClass().equals(g.class) && this.f18365k.getClass().equals(g.class);
        float fA = this.f18359e.a(rectF);
        return z10 && ((this.f18360f.a(rectF) > fA ? 1 : (this.f18360f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f18362h.a(rectF) > fA ? 1 : (this.f18362h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f18361g.a(rectF) > fA ? 1 : (this.f18361g.a(rectF) == fA ? 0 : -1)) == 0) && u();
    }

    public b w() {
        return new b(this);
    }

    public o x(float f10) {
        return w().o(f10).m();
    }

    public o y(d dVar) {
        return w().p(dVar).m();
    }

    public o z(c cVar) {
        return w().F(cVar.a(r())).J(cVar.a(t())).w(cVar.a(j())).A(cVar.a(l())).m();
    }

    private o(b bVar) {
        this.f18355a = bVar.f18367a;
        this.f18356b = bVar.f18368b;
        this.f18357c = bVar.f18369c;
        this.f18358d = bVar.f18370d;
        this.f18359e = bVar.f18371e;
        this.f18360f = bVar.f18372f;
        this.f18361g = bVar.f18373g;
        this.f18362h = bVar.f18374h;
        this.f18363i = bVar.f18375i;
        this.f18364j = bVar.f18376j;
        this.f18365k = bVar.f18377k;
        this.f18366l = bVar.f18378l;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f18367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f18368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e f18369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e f18370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f18371e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d f18372f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f18373g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f18374h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private g f18375i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private g f18376j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private g f18377k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private g f18378l;

        public b() {
            this.f18367a = j.b();
            this.f18368b = j.b();
            this.f18369c = j.b();
            this.f18370d = j.b();
            this.f18371e = new x5.a(0.0f);
            this.f18372f = new x5.a(0.0f);
            this.f18373g = new x5.a(0.0f);
            this.f18374h = new x5.a(0.0f);
            this.f18375i = j.c();
            this.f18376j = j.c();
            this.f18377k = j.c();
            this.f18378l = j.c();
        }

        private static float n(e eVar) {
            if (eVar instanceof n) {
                return ((n) eVar).f18353a;
            }
            if (eVar instanceof f) {
                return ((f) eVar).f18272a;
            }
            return -1.0f;
        }

        public b A(d dVar) {
            this.f18373g = dVar;
            return this;
        }

        public b B(g gVar) {
            this.f18375i = gVar;
            return this;
        }

        public b C(int i10, d dVar) {
            return D(j.a(i10)).F(dVar);
        }

        public b D(e eVar) {
            this.f18367a = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                E(fN);
            }
            return this;
        }

        public b E(float f10) {
            this.f18371e = new x5.a(f10);
            return this;
        }

        public b F(d dVar) {
            this.f18371e = dVar;
            return this;
        }

        public b G(int i10, d dVar) {
            return H(j.a(i10)).J(dVar);
        }

        public b H(e eVar) {
            this.f18368b = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                I(fN);
            }
            return this;
        }

        public b I(float f10) {
            this.f18372f = new x5.a(f10);
            return this;
        }

        public b J(d dVar) {
            this.f18372f = dVar;
            return this;
        }

        public o m() {
            return new o(this);
        }

        public b o(float f10) {
            return E(f10).I(f10).z(f10).v(f10);
        }

        public b p(d dVar) {
            return F(dVar).J(dVar).A(dVar).w(dVar);
        }

        public b q(int i10, float f10) {
            return r(j.a(i10)).o(f10);
        }

        public b r(e eVar) {
            return D(eVar).H(eVar).y(eVar).u(eVar);
        }

        public b s(g gVar) {
            this.f18377k = gVar;
            return this;
        }

        public b t(int i10, d dVar) {
            return u(j.a(i10)).w(dVar);
        }

        public b u(e eVar) {
            this.f18370d = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                v(fN);
            }
            return this;
        }

        public b v(float f10) {
            this.f18374h = new x5.a(f10);
            return this;
        }

        public b w(d dVar) {
            this.f18374h = dVar;
            return this;
        }

        public b x(int i10, d dVar) {
            return y(j.a(i10)).A(dVar);
        }

        public b y(e eVar) {
            this.f18369c = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                z(fN);
            }
            return this;
        }

        public b z(float f10) {
            this.f18373g = new x5.a(f10);
            return this;
        }

        public b(o oVar) {
            this.f18367a = j.b();
            this.f18368b = j.b();
            this.f18369c = j.b();
            this.f18370d = j.b();
            this.f18371e = new x5.a(0.0f);
            this.f18372f = new x5.a(0.0f);
            this.f18373g = new x5.a(0.0f);
            this.f18374h = new x5.a(0.0f);
            this.f18375i = j.c();
            this.f18376j = j.c();
            this.f18377k = j.c();
            this.f18378l = j.c();
            this.f18367a = oVar.f18355a;
            this.f18368b = oVar.f18356b;
            this.f18369c = oVar.f18357c;
            this.f18370d = oVar.f18358d;
            this.f18371e = oVar.f18359e;
            this.f18372f = oVar.f18360f;
            this.f18373g = oVar.f18361g;
            this.f18374h = oVar.f18362h;
            this.f18375i = oVar.f18363i;
            this.f18376j = oVar.f18364j;
            this.f18377k = oVar.f18365k;
            this.f18378l = oVar.f18366l;
        }
    }

    public o() {
        this.f18355a = j.b();
        this.f18356b = j.b();
        this.f18357c = j.b();
        this.f18358d = j.b();
        this.f18359e = new x5.a(0.0f);
        this.f18360f = new x5.a(0.0f);
        this.f18361g = new x5.a(0.0f);
        this.f18362h = new x5.a(0.0f);
        this.f18363i = j.c();
        this.f18364j = j.c();
        this.f18365k = j.c();
        this.f18366l = j.c();
    }
}
