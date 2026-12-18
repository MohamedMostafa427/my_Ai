package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends RecyclerView.o implements com.google.android.material.carousel.b, RecyclerView.y.b {
    private int A;
    private Map B;
    private e C;
    private final View.OnLayoutChangeListener D;
    private int E;
    private int F;
    private int G;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f9458s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f9459t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f9460u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f9461v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c f9462w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CarouselStrategy f9463x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private h f9464y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private g f9465z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends androidx.recyclerview.widget.g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.y
        public PointF a(int i10) {
            return CarouselLayoutManager.this.c(i10);
        }

        @Override // androidx.recyclerview.widget.g
        public int t(View view, int i10) {
            if (CarouselLayoutManager.this.f9464y == null || !CarouselLayoutManager.this.f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.g2(carouselLayoutManager.l0(view));
        }

        @Override // androidx.recyclerview.widget.g
        public int u(View view, int i10) {
            if (CarouselLayoutManager.this.f9464y == null || CarouselLayoutManager.this.f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.g2(carouselLayoutManager.l0(view));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final View f9467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f9468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f9469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final d f9470d;

        b(View view, float f10, float f11, d dVar) {
            this.f9467a = view;
            this.f9468b = f10;
            this.f9469c = f11;
            this.f9470d = dVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c extends RecyclerView.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Paint f9471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f9472b;

        c() {
            Paint paint = new Paint();
            this.f9471a = paint;
            this.f9472b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
            super.i(canvas, recyclerView, zVar);
            this.f9471a.setStrokeWidth(recyclerView.getResources().getDimension(k5.e.D));
            for (g.c cVar : this.f9472b) {
                this.f9471a.setColor(g0.a.c(-65281, -16776961, cVar.f9510c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).f()) {
                    canvas.drawLine(cVar.f9509b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).A2(), cVar.f9509b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).w2(), this.f9471a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).x2(), cVar.f9509b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).y2(), cVar.f9509b, this.f9471a);
                }
            }
        }

        void j(List list) {
            this.f9472b = Collections.unmodifiableList(list);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g.c f9473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final g.c f9474b;

        d(g.c cVar, g.c cVar2) {
            p0.g.a(cVar.f9508a <= cVar2.f9508a);
            this.f9473a = cVar;
            this.f9474b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int A2() {
        return this.C.j();
    }

    private int B2() {
        if (R()) {
            return 0;
        }
        return v2() == 1 ? h0() : j0();
    }

    private int C2(int i10, g gVar) {
        return F2() ? (int) (((n2() - gVar.i().f9508a) - (i10 * gVar.g())) - (gVar.g() / 2.0f)) : (int) (((i10 * gVar.g()) - gVar.b().f9508a) + (gVar.g() / 2.0f));
    }

    private int D2(int i10, g gVar) {
        int i11 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        for (g.c cVar : gVar.f()) {
            float fG = (i10 * gVar.g()) + (gVar.g() / 2.0f);
            int iN2 = (F2() ? (int) ((n2() - cVar.f9508a) - fG) : (int) (fG - cVar.f9508a)) - this.f9458s;
            if (Math.abs(i11) > Math.abs(iN2)) {
                i11 = iN2;
            }
        }
        return i11;
    }

    private static d E2(List list, float f10, boolean z10) {
        float f11 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f12 = -3.4028235E38f;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            g.c cVar = (g.c) list.get(i14);
            float f15 = z10 ? cVar.f9509b : cVar.f9508a;
            float fAbs = Math.abs(f15 - f10);
            if (f15 <= f10 && fAbs <= f11) {
                i10 = i14;
                f11 = fAbs;
            }
            if (f15 > f10 && fAbs <= f13) {
                i12 = i14;
                f13 = fAbs;
            }
            if (f15 <= f14) {
                i11 = i14;
                f14 = f15;
            }
            if (f15 > f12) {
                i13 = i14;
                f12 = f15;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new d((g.c) list.get(i10), (g.c) list.get(i12));
    }

    private boolean G2(float f10, d dVar) {
        float fZ1 = Z1(f10, t2(f10, dVar) / 2.0f);
        if (F2()) {
            return fZ1 < 0.0f;
        }
        return fZ1 > ((float) n2());
    }

    private boolean H2(float f10, d dVar) {
        float fY1 = Y1(f10, t2(f10, dVar) / 2.0f);
        if (F2()) {
            return fY1 > ((float) n2());
        }
        return fY1 < 0.0f;
    }

    private void I2() {
        if (this.f9461v && Log.isLoggable("CarouselLayoutManager", 3)) {
            for (int i10 = 0; i10 < O(); i10++) {
                View viewN = N(i10);
                o2(viewN);
                l0(viewN);
            }
        }
    }

    private b J2(RecyclerView.v vVar, float f10, int i10) {
        View viewO = vVar.o(i10);
        E0(viewO, 0, 0);
        float fY1 = Y1(f10, this.f9465z.g() / 2.0f);
        d dVarE2 = E2(this.f9465z.h(), fY1, false);
        return new b(viewO, fY1, d2(fY1, dVarE2), dVarE2);
    }

    private float K2(View view, float f10, float f11, Rect rect) {
        float fY1 = Y1(f10, f11);
        d dVarE2 = E2(this.f9465z.h(), fY1, false);
        float fD2 = d2(fY1, dVarE2);
        super.U(view, rect);
        U2(view, fY1, dVarE2);
        this.C.m(view, rect, f11, fD2);
        return fD2;
    }

    private void L2(RecyclerView.v vVar) {
        View viewO = vVar.o(0);
        E0(viewO, 0, 0);
        g gVarG = this.f9463x.g(this, viewO);
        if (F2()) {
            gVarG = g.p(gVarG, n2());
        }
        this.f9464y = h.f(this, gVarG, p2(), s2(), B2(), this.f9463x.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M2() {
        this.f9464y = null;
        x1();
    }

    private void N2(RecyclerView.v vVar) {
        while (O() > 0) {
            View viewN = N(0);
            float fO2 = o2(viewN);
            if (!H2(fO2, E2(this.f9465z.h(), fO2, true))) {
                break;
            } else {
                q1(viewN, vVar);
            }
        }
        while (O() - 1 >= 0) {
            View viewN2 = N(O() - 1);
            float fO3 = o2(viewN2);
            if (!G2(fO3, E2(this.f9465z.h(), fO3, true))) {
                return;
            } else {
                q1(viewN2, vVar);
            }
        }
    }

    private int O2(int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        if (O() == 0 || i10 == 0) {
            return 0;
        }
        if (this.f9464y == null) {
            L2(vVar);
        }
        if (e() <= q2(this.f9464y).n()) {
            return 0;
        }
        int iH2 = h2(i10, this.f9458s, this.f9459t, this.f9460u);
        this.f9458s += iH2;
        V2(this.f9464y);
        float fG = this.f9465z.g() / 2.0f;
        float fE2 = e2(l0(N(0)));
        Rect rect = new Rect();
        float f10 = F2() ? this.f9465z.i().f9509b : this.f9465z.b().f9509b;
        float f11 = Float.MAX_VALUE;
        for (int i11 = 0; i11 < O(); i11++) {
            View viewN = N(i11);
            float fAbs = Math.abs(f10 - K2(viewN, fE2, fG, rect));
            if (viewN != null && fAbs < f11) {
                this.F = l0(viewN);
                f11 = fAbs;
            }
            fE2 = Y1(fE2, this.f9465z.g());
        }
        k2(vVar, zVar);
        return iH2;
    }

    private void P2(RecyclerView recyclerView, int i10) {
        if (f()) {
            recyclerView.scrollBy(i10, 0);
        } else {
            recyclerView.scrollBy(0, i10);
        }
    }

    public static /* synthetic */ void R1(final CarouselLayoutManager carouselLayoutManager, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        carouselLayoutManager.getClass();
        if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
            return;
        }
        view.post(new Runnable() { // from class: com.google.android.material.carousel.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f9489a.M2();
            }
        });
    }

    private void R2(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k5.m.f14666c1);
            Q2(typedArrayObtainStyledAttributes.getInt(k5.m.f14678d1, 0));
            T2(typedArrayObtainStyledAttributes.getInt(t1.c.f17413g, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void U2(View view, float f10, d dVar) {
        if (view instanceof i) {
            g.c cVar = dVar.f9473a;
            float f11 = cVar.f9510c;
            g.c cVar2 = dVar.f9474b;
            float fB = l5.a.b(f11, cVar2.f9510c, cVar.f9508a, cVar2.f9508a, f10);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFE = this.C.e(height, width, l5.a.b(0.0f, height / 2.0f, 0.0f, 1.0f, fB), l5.a.b(0.0f, width / 2.0f, 0.0f, 1.0f, fB));
            float fD2 = d2(f10, dVar);
            RectF rectF = new RectF(fD2 - (rectFE.width() / 2.0f), fD2 - (rectFE.height() / 2.0f), fD2 + (rectFE.width() / 2.0f), (rectFE.height() / 2.0f) + fD2);
            RectF rectF2 = new RectF(x2(), A2(), y2(), w2());
            if (this.f9463x.e() == CarouselStrategy.StrategyType.CONTAINED) {
                this.C.a(rectFE, rectF, rectF2);
            }
            this.C.l(rectFE, rectF, rectF2);
            ((i) view).setMaskRectF(rectFE);
        }
    }

    private void V2(h hVar) {
        int i10 = this.f9460u;
        int i11 = this.f9459t;
        if (i10 <= i11) {
            this.f9465z = q2(hVar);
        } else {
            this.f9465z = hVar.j(this.f9458s, i11, i10);
        }
        this.f9462w.j(this.f9465z.h());
    }

    private void W2() {
        int iE = e();
        int i10 = this.E;
        if (iE == i10 || this.f9464y == null) {
            return;
        }
        if (this.f9463x.h(this, i10)) {
            M2();
        }
        this.E = iE;
    }

    private void X1(View view, int i10, b bVar) {
        float fG = this.f9465z.g() / 2.0f;
        j(view, i10);
        E0(view, 0, 0);
        float f10 = bVar.f9469c;
        this.C.k(view, (int) (f10 - fG), (int) (f10 + fG));
        U2(view, bVar.f9468b, bVar.f9470d);
    }

    private void X2() {
        if (!this.f9461v || O() < 1) {
            return;
        }
        int i10 = 0;
        while (i10 < O() - 1) {
            int iL0 = l0(N(i10));
            int i11 = i10 + 1;
            int iL1 = l0(N(i11));
            if (iL0 > iL1) {
                I2();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i10 + "] had adapter position [" + iL0 + "] and child at index [" + i11 + "] had adapter position [" + iL1 + "].");
            }
            i10 = i11;
        }
    }

    private float Y1(float f10, float f11) {
        return F2() ? f10 - f11 : f10 + f11;
    }

    private float Z1(float f10, float f11) {
        return F2() ? f10 + f11 : f10 - f11;
    }

    private void a2(RecyclerView.v vVar, int i10, int i11) {
        if (i10 < 0 || i10 >= e()) {
            return;
        }
        b bVarJ2 = J2(vVar, e2(i10), i10);
        X1(bVarJ2.f9467a, i11, bVarJ2);
    }

    private void b2(RecyclerView.v vVar, RecyclerView.z zVar, int i10) {
        float fE2 = e2(i10);
        while (i10 < zVar.b()) {
            float fY1 = Y1(fE2, this.f9465z.g() / 2.0f);
            d dVarE2 = E2(this.f9465z.h(), fY1, false);
            float fD2 = d2(fY1, dVarE2);
            if (G2(fD2, dVarE2)) {
                return;
            }
            fE2 = Y1(fE2, this.f9465z.g());
            if (!H2(fD2, dVarE2)) {
                View viewO = vVar.o(i10);
                X1(viewO, -1, new b(viewO, fY1, fD2, dVarE2));
            }
            i10++;
        }
    }

    private void c2(RecyclerView.v vVar, int i10) {
        float fE2 = e2(i10);
        while (i10 >= 0) {
            float fY1 = Y1(fE2, this.f9465z.g() / 2.0f);
            d dVarE2 = E2(this.f9465z.h(), fY1, false);
            float fD2 = d2(fY1, dVarE2);
            if (H2(fD2, dVarE2)) {
                return;
            }
            fE2 = Z1(fE2, this.f9465z.g());
            if (!G2(fD2, dVarE2)) {
                View viewO = vVar.o(i10);
                X1(viewO, 0, new b(viewO, fY1, fD2, dVarE2));
            }
            i10--;
        }
    }

    private float d2(float f10, d dVar) {
        g.c cVar = dVar.f9473a;
        float f11 = cVar.f9509b;
        g.c cVar2 = dVar.f9474b;
        float fB = l5.a.b(f11, cVar2.f9509b, cVar.f9508a, cVar2.f9508a, f10);
        if (dVar.f9474b != this.f9465z.d() && dVar.f9473a != this.f9465z.k()) {
            return fB;
        }
        g.c cVar3 = dVar.f9474b;
        return fB + ((f10 - cVar3.f9508a) * (1.0f - cVar3.f9510c));
    }

    private float e2(int i10) {
        return Y1(z2() - this.f9458s, this.f9465z.g() * i10);
    }

    private int f2(RecyclerView.z zVar, h hVar) {
        boolean zF2 = F2();
        g gVarL = zF2 ? hVar.l() : hVar.h();
        g.c cVarB = zF2 ? gVarL.b() : gVarL.i();
        int iB = (int) (((((zVar.b() - 1) * gVarL.g()) * (zF2 ? -1.0f : 1.0f)) - (cVarB.f9508a - z2())) + (((zF2 ? -1 : 1) * cVarB.f9511d) / 2.0f));
        return zF2 ? Math.min(0, iB) : Math.max(0, iB);
    }

    private static int h2(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        if (i14 < i12) {
            return i12 - i11;
        }
        return i14 > i13 ? i13 - i11 : i10;
    }

    private int i2(h hVar) {
        boolean zF2 = F2();
        g gVarH = zF2 ? hVar.h() : hVar.l();
        return (int) (z2() - Z1((zF2 ? gVarH.i() : gVarH.b()).f9508a, gVarH.g() / 2.0f));
    }

    private int j2(int i10) {
        int iV2 = v2();
        if (i10 == 1) {
            return -1;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 17) {
            if (iV2 == 0) {
                return F2() ? 1 : -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i10 == 33) {
            if (iV2 == 1) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i10 == 66) {
            if (iV2 == 0) {
                return F2() ? -1 : 1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i10 == 130 && iV2 == 1) {
            return 1;
        }
        return RecyclerView.UNDEFINED_DURATION;
    }

    private void k2(RecyclerView.v vVar, RecyclerView.z zVar) {
        N2(vVar);
        if (O() == 0) {
            c2(vVar, this.A - 1);
            b2(vVar, zVar, this.A);
        } else {
            int iL0 = l0(N(0));
            int iL1 = l0(N(O() - 1));
            c2(vVar, iL0 - 1);
            b2(vVar, zVar, iL1 + 1);
        }
        X2();
    }

    private View l2() {
        return N(F2() ? 0 : O() - 1);
    }

    private View m2() {
        return N(F2() ? O() - 1 : 0);
    }

    private int n2() {
        return f() ? a() : b();
    }

    private float o2(View view) {
        Rect rect = new Rect();
        super.U(view, rect);
        return f() ? rect.centerX() : rect.centerY();
    }

    private int p2() {
        int i10;
        int i11;
        if (O() <= 0) {
            return 0;
        }
        RecyclerView.p pVar = (RecyclerView.p) N(0).getLayoutParams();
        if (this.C.f9490a == 0) {
            i10 = ((ViewGroup.MarginLayoutParams) pVar).leftMargin;
            i11 = ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        } else {
            i10 = ((ViewGroup.MarginLayoutParams) pVar).topMargin;
            i11 = ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }
        return i10 + i11;
    }

    private g q2(h hVar) {
        return F2() ? hVar.h() : hVar.l();
    }

    private g r2(int i10) {
        g gVar;
        Map map = this.B;
        return (map == null || (gVar = (g) map.get(Integer.valueOf(j0.a.b(i10, 0, Math.max(0, e() + (-1)))))) == null) ? this.f9464y.g() : gVar;
    }

    private int s2() {
        if (R()) {
            return 0;
        }
        return v2() == 1 ? k0() : i0();
    }

    private float t2(float f10, d dVar) {
        g.c cVar = dVar.f9473a;
        float f11 = cVar.f9511d;
        g.c cVar2 = dVar.f9474b;
        return l5.a.b(f11, cVar2.f9511d, cVar.f9509b, cVar2.f9509b, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int w2() {
        return this.C.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int x2() {
        return this.C.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int y2() {
        return this.C.h();
    }

    private int z2() {
        return this.C.i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A(RecyclerView.z zVar) {
        return this.f9460u - this.f9459t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A1(int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        if (p()) {
            return O2(i10, vVar, zVar);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void B1(int i10) {
        this.F = i10;
        if (this.f9464y == null) {
            return;
        }
        this.f9458s = C2(i10, r2(i10));
        this.A = j0.a.b(i10, 0, Math.max(0, e() - 1));
        V2(this.f9464y);
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int C1(int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        if (q()) {
            return O2(i10, vVar, zVar);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void E0(View view, int i10, int i11) {
        if (!(view instanceof i)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        Rect rect = new Rect();
        o(view, rect);
        int i12 = i10 + rect.left + rect.right;
        int i13 = i11 + rect.top + rect.bottom;
        h hVar = this.f9464y;
        float fG = (hVar == null || this.C.f9490a != 0) ? ((ViewGroup.MarginLayoutParams) pVar).width : hVar.g().g();
        h hVar2 = this.f9464y;
        view.measure(RecyclerView.o.P(s0(), t0(), i0() + j0() + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin + i12, (int) fG, p()), RecyclerView.o.P(b0(), c0(), k0() + h0() + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin + i13, (int) ((hVar2 == null || this.C.f9490a != 1) ? ((ViewGroup.MarginLayoutParams) pVar).height : hVar2.g().g()), q()));
    }

    boolean F2() {
        return f() && d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p I() {
        return new RecyclerView.p(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void K0(RecyclerView recyclerView) {
        super.K0(recyclerView);
        this.f9463x.f(recyclerView.getContext());
        M2();
        recyclerView.addOnLayoutChangeListener(this.D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.M0(recyclerView, vVar);
        recyclerView.removeOnLayoutChangeListener(this.D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M1(RecyclerView recyclerView, RecyclerView.z zVar, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.p(i10);
        N1(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View N0(View view, int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        int iJ2;
        if (O() == 0 || (iJ2 = j2(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iJ2 == -1) {
            if (l0(view) == 0) {
                return null;
            }
            a2(vVar, l0(N(0)) - 1, 0);
            return m2();
        }
        if (l0(view) == e() - 1) {
            return null;
        }
        a2(vVar, l0(N(O() - 1)) + 1, -1);
        return l2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            accessibilityEvent.setFromIndex(l0(N(0)));
            accessibilityEvent.setToIndex(l0(N(O() - 1)));
        }
    }

    public void Q2(int i10) {
        this.G = i10;
        M2();
    }

    public void S2(CarouselStrategy carouselStrategy) {
        this.f9463x = carouselStrategy;
        M2();
    }

    public void T2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        l(null);
        e eVar = this.C;
        if (eVar == null || i10 != eVar.f9490a) {
            this.C = e.c(this, i10);
            M2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void U(View view, Rect rect) {
        super.U(view, rect);
        float fCenterY = rect.centerY();
        if (f()) {
            fCenterY = rect.centerX();
        }
        float fT2 = t2(fCenterY, E2(this.f9465z.h(), fCenterY, true));
        float fWidth = f() ? (rect.width() - fT2) / 2.0f : 0.0f;
        float fHeight = f() ? 0.0f : (rect.height() - fT2) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void V0(RecyclerView recyclerView, int i10, int i11) {
        super.V0(recyclerView, i10, i11);
        W2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void W0(RecyclerView recyclerView) {
        super.W0(recyclerView);
        W2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView recyclerView, int i10, int i11) {
        super.Y0(recyclerView, i10, i11);
        W2();
    }

    @Override // com.google.android.material.carousel.b
    public int a() {
        return s0();
    }

    @Override // com.google.android.material.carousel.b
    public int b() {
        return b0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView.v vVar, RecyclerView.z zVar) {
        if (zVar.b() <= 0 || n2() <= 0.0f) {
            o1(vVar);
            this.A = 0;
            return;
        }
        boolean zF2 = F2();
        h hVar = this.f9464y;
        boolean z10 = hVar == null;
        if (z10 || hVar.g().a() != n2()) {
            L2(vVar);
        }
        int iI2 = i2(this.f9464y);
        int iF2 = f2(zVar, this.f9464y);
        this.f9459t = zF2 ? iF2 : iI2;
        if (zF2) {
            iF2 = iI2;
        }
        this.f9460u = iF2;
        if (z10) {
            this.f9458s = iI2;
            this.B = this.f9464y.i(e(), this.f9459t, this.f9460u, F2());
            int i10 = this.F;
            if (i10 != -1) {
                this.f9458s = C2(i10, r2(i10));
            }
        }
        int i11 = this.f9458s;
        this.f9458s = i11 + h2(0, i11, this.f9459t, this.f9460u);
        this.A = j0.a.b(this.A, 0, zVar.b());
        V2(this.f9464y);
        B(vVar);
        k2(vVar, zVar);
        this.E = e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y.b
    public PointF c(int i10) {
        if (this.f9464y == null) {
            return null;
        }
        int iU2 = u2(i10, r2(i10));
        return f() ? new PointF(iU2, 0.0f) : new PointF(0.0f, iU2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(RecyclerView.z zVar) {
        super.c1(zVar);
        if (O() == 0) {
            this.A = 0;
        } else {
            this.A = l0(N(0));
        }
        X2();
    }

    @Override // com.google.android.material.carousel.b
    public int d() {
        return this.G;
    }

    @Override // com.google.android.material.carousel.b
    public boolean f() {
        return this.C.f9490a == 0;
    }

    int g2(int i10) {
        return (int) (this.f9458s - C2(i10, r2(i10)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean p() {
        return f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean q() {
        return !f();
    }

    int u2(int i10, g gVar) {
        return C2(i10, gVar) - this.f9458s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.z zVar) {
        if (O() == 0 || this.f9464y == null || e() <= 1) {
            return 0;
        }
        return (int) (s0() * (this.f9464y.g().g() / x(zVar)));
    }

    public int v2() {
        return this.C.f9490a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.z zVar) {
        return this.f9458s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean w0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean w1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        int iD2;
        if (this.f9464y == null || (iD2 = D2(l0(view), r2(l0(view)))) == 0) {
            return false;
        }
        P2(recyclerView, D2(l0(view), this.f9464y.j(this.f9458s + h2(iD2, this.f9458s, this.f9459t, this.f9460u), this.f9459t, this.f9460u)));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int x(RecyclerView.z zVar) {
        return this.f9460u - this.f9459t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int y(RecyclerView.z zVar) {
        if (O() == 0 || this.f9464y == null || e() <= 1) {
            return 0;
        }
        return (int) (b0() * (this.f9464y.g().g() / A(zVar)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z(RecyclerView.z zVar) {
        return this.f9458s;
    }

    public CarouselLayoutManager(CarouselStrategy carouselStrategy) {
        this(carouselStrategy, 0);
    }

    public CarouselLayoutManager(CarouselStrategy carouselStrategy, int i10) {
        this.f9461v = false;
        this.f9462w = new c();
        this.A = 0;
        this.D = new View.OnLayoutChangeListener() { // from class: com.google.android.material.carousel.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                CarouselLayoutManager.R1(this.f9488a, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        };
        this.F = -1;
        this.G = 0;
        S2(carouselStrategy);
        T2(i10);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f9461v = false;
        this.f9462w = new c();
        this.A = 0;
        this.D = new View.OnLayoutChangeListener() { // from class: com.google.android.material.carousel.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager.R1(this.f9488a, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.F = -1;
        this.G = 0;
        S2(new l());
        R2(context, attributeSet);
    }
}
