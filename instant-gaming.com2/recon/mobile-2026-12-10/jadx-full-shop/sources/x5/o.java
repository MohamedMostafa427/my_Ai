package x5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f18370m = new m(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e f18371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f18372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e f18373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    e f18374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f18375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    d f18376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    d f18377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    d f18378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f18379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    g f18380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    g f18381k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f18382l;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(k5.m.f14799n9);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(k5.m.f14810o9, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(k5.m.f14843r9, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(k5.m.f14854s9, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(k5.m.f14832q9, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(k5.m.f14821p9, i12);
            d dVarM = m(typedArrayObtainStyledAttributes, k5.m.f14865t9, dVar);
            d dVarM2 = m(typedArrayObtainStyledAttributes, k5.m.f14898w9, dVarM);
            d dVarM3 = m(typedArrayObtainStyledAttributes, k5.m.f14909x9, dVarM);
            d dVarM4 = m(typedArrayObtainStyledAttributes, k5.m.f14887v9, dVarM);
            return new b().C(i13, dVarM2).G(i14, dVarM3).x(i15, dVarM4).t(i16, m(typedArrayObtainStyledAttributes, k5.m.f14876u9, dVarM));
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k5.m.f14730h6, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(k5.m.f14741i6, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(k5.m.f14752j6, 0);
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
        return this.f18381k;
    }

    public e i() {
        return this.f18374d;
    }

    public d j() {
        return this.f18378h;
    }

    public e k() {
        return this.f18373c;
    }

    public d l() {
        return this.f18377g;
    }

    public g n() {
        return this.f18382l;
    }

    public g o() {
        return this.f18380j;
    }

    public g p() {
        return this.f18379i;
    }

    public e q() {
        return this.f18371a;
    }

    public d r() {
        return this.f18375e;
    }

    public e s() {
        return this.f18372b;
    }

    public d t() {
        return this.f18376f;
    }

    public String toString() {
        return "[" + r() + ", " + t() + ", " + l() + ", " + j() + "]";
    }

    public boolean u() {
        return (this.f18372b instanceof n) && (this.f18371a instanceof n) && (this.f18373c instanceof n) && (this.f18374d instanceof n);
    }

    public boolean v(RectF rectF) {
        boolean z10 = this.f18382l.getClass().equals(g.class) && this.f18380j.getClass().equals(g.class) && this.f18379i.getClass().equals(g.class) && this.f18381k.getClass().equals(g.class);
        float fA = this.f18375e.a(rectF);
        return z10 && ((this.f18376f.a(rectF) > fA ? 1 : (this.f18376f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f18378h.a(rectF) > fA ? 1 : (this.f18378h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f18377g.a(rectF) > fA ? 1 : (this.f18377g.a(rectF) == fA ? 0 : -1)) == 0) && u();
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
        this.f18371a = bVar.f18383a;
        this.f18372b = bVar.f18384b;
        this.f18373c = bVar.f18385c;
        this.f18374d = bVar.f18386d;
        this.f18375e = bVar.f18387e;
        this.f18376f = bVar.f18388f;
        this.f18377g = bVar.f18389g;
        this.f18378h = bVar.f18390h;
        this.f18379i = bVar.f18391i;
        this.f18380j = bVar.f18392j;
        this.f18381k = bVar.f18393k;
        this.f18382l = bVar.f18394l;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f18383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f18384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e f18385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e f18386d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f18387e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d f18388f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f18389g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f18390h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private g f18391i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private g f18392j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private g f18393k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private g f18394l;

        public b() {
            this.f18383a = j.b();
            this.f18384b = j.b();
            this.f18385c = j.b();
            this.f18386d = j.b();
            this.f18387e = new x5.a(0.0f);
            this.f18388f = new x5.a(0.0f);
            this.f18389g = new x5.a(0.0f);
            this.f18390h = new x5.a(0.0f);
            this.f18391i = j.c();
            this.f18392j = j.c();
            this.f18393k = j.c();
            this.f18394l = j.c();
        }

        private static float n(e eVar) {
            if (eVar instanceof n) {
                return ((n) eVar).f18369a;
            }
            if (eVar instanceof f) {
                return ((f) eVar).f18288a;
            }
            return -1.0f;
        }

        public b A(d dVar) {
            this.f18389g = dVar;
            return this;
        }

        public b B(g gVar) {
            this.f18391i = gVar;
            return this;
        }

        public b C(int i10, d dVar) {
            return D(j.a(i10)).F(dVar);
        }

        public b D(e eVar) {
            this.f18383a = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                E(fN);
            }
            return this;
        }

        public b E(float f10) {
            this.f18387e = new x5.a(f10);
            return this;
        }

        public b F(d dVar) {
            this.f18387e = dVar;
            return this;
        }

        public b G(int i10, d dVar) {
            return H(j.a(i10)).J(dVar);
        }

        public b H(e eVar) {
            this.f18384b = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                I(fN);
            }
            return this;
        }

        public b I(float f10) {
            this.f18388f = new x5.a(f10);
            return this;
        }

        public b J(d dVar) {
            this.f18388f = dVar;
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
            this.f18393k = gVar;
            return this;
        }

        public b t(int i10, d dVar) {
            return u(j.a(i10)).w(dVar);
        }

        public b u(e eVar) {
            this.f18386d = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                v(fN);
            }
            return this;
        }

        public b v(float f10) {
            this.f18390h = new x5.a(f10);
            return this;
        }

        public b w(d dVar) {
            this.f18390h = dVar;
            return this;
        }

        public b x(int i10, d dVar) {
            return y(j.a(i10)).A(dVar);
        }

        public b y(e eVar) {
            this.f18385c = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                z(fN);
            }
            return this;
        }

        public b z(float f10) {
            this.f18389g = new x5.a(f10);
            return this;
        }

        public b(o oVar) {
            this.f18383a = j.b();
            this.f18384b = j.b();
            this.f18385c = j.b();
            this.f18386d = j.b();
            this.f18387e = new x5.a(0.0f);
            this.f18388f = new x5.a(0.0f);
            this.f18389g = new x5.a(0.0f);
            this.f18390h = new x5.a(0.0f);
            this.f18391i = j.c();
            this.f18392j = j.c();
            this.f18393k = j.c();
            this.f18394l = j.c();
            this.f18383a = oVar.f18371a;
            this.f18384b = oVar.f18372b;
            this.f18385c = oVar.f18373c;
            this.f18386d = oVar.f18374d;
            this.f18387e = oVar.f18375e;
            this.f18388f = oVar.f18376f;
            this.f18389g = oVar.f18377g;
            this.f18390h = oVar.f18378h;
            this.f18391i = oVar.f18379i;
            this.f18392j = oVar.f18380j;
            this.f18393k = oVar.f18381k;
            this.f18394l = oVar.f18382l;
        }
    }

    public o() {
        this.f18371a = j.b();
        this.f18372b = j.b();
        this.f18373c = j.b();
        this.f18374d = j.b();
        this.f18375e = new x5.a(0.0f);
        this.f18376f = new x5.a(0.0f);
        this.f18377g = new x5.a(0.0f);
        this.f18378h = new x5.a(0.0f);
        this.f18379i = j.c();
        this.f18380j = j.c();
        this.f18381k = j.c();
        this.f18382l = j.c();
    }
}
