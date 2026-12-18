package q0;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class x1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x1 f16794b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f16795a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d extends c {
        d() {
        }

        @Override // q0.x1.e
        void c(int i10, g0.b bVar) {
            this.f16803c.setInsets(m.a(i10), bVar.e());
        }

        d(x1 x1Var) {
            super(x1Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x1 f16804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g0.b[] f16805b;

        e() {
            this(new x1((x1) null));
        }

        protected final void a() {
            g0.b[] bVarArr = this.f16805b;
            if (bVarArr != null) {
                g0.b bVarF = bVarArr[l.c(1)];
                g0.b bVarF2 = this.f16805b[l.c(2)];
                if (bVarF2 == null) {
                    bVarF2 = this.f16804a.f(2);
                }
                if (bVarF == null) {
                    bVarF = this.f16804a.f(1);
                }
                g(g0.b.a(bVarF, bVarF2));
                g0.b bVar = this.f16805b[l.c(16)];
                if (bVar != null) {
                    f(bVar);
                }
                g0.b bVar2 = this.f16805b[l.c(32)];
                if (bVar2 != null) {
                    d(bVar2);
                }
                g0.b bVar3 = this.f16805b[l.c(64)];
                if (bVar3 != null) {
                    h(bVar3);
                }
            }
        }

        abstract x1 b();

        void c(int i10, g0.b bVar) {
            if (this.f16805b == null) {
                this.f16805b = new g0.b[9];
            }
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f16805b[l.c(i11)] = bVar;
                }
            }
        }

        abstract void e(g0.b bVar);

        abstract void g(g0.b bVar);

        e(x1 x1Var) {
            this.f16804a = x1Var;
        }

        void d(g0.b bVar) {
        }

        void f(g0.b bVar) {
        }

        void h(g0.b bVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class h extends g {
        h(x1 x1Var, WindowInsets windowInsets) {
            super(x1Var, windowInsets);
        }

        @Override // q0.x1.k
        x1 a() {
            return x1.w(this.f16811c.consumeDisplayCutout());
        }

        @Override // q0.x1.f, q0.x1.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f16811c, hVar.f16811c) && Objects.equals(this.f16815g, hVar.f16815g);
        }

        @Override // q0.x1.k
        r f() {
            return r.e(this.f16811c.getDisplayCutout());
        }

        @Override // q0.x1.k
        public int hashCode() {
            return this.f16811c.hashCode();
        }

        h(x1 x1Var, h hVar) {
            super(x1Var, hVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class j extends i {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final x1 f16820q = x1.w(WindowInsets.CONSUMED);

        j(x1 x1Var, WindowInsets windowInsets) {
            super(x1Var, windowInsets);
        }

        @Override // q0.x1.f, q0.x1.k
        public g0.b g(int i10) {
            return g0.b.d(this.f16811c.getInsets(m.a(i10)));
        }

        j(x1 x1Var, j jVar) {
            super(x1Var, jVar);
        }

        @Override // q0.x1.f, q0.x1.k
        final void d(View view) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class l {
        public static int a() {
            return 128;
        }

        public static int b() {
            return 8;
        }

        static int c(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
        }

        public static int d() {
            return 32;
        }

        public static int e() {
            return 7;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class m {
        static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f16794b = j.f16820q;
        } else {
            f16794b = k.f16821b;
        }
    }

    private x1(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f16795a = new j(this, windowInsets);
            return;
        }
        if (i10 >= 29) {
            this.f16795a = new i(this, windowInsets);
        } else if (i10 >= 28) {
            this.f16795a = new h(this, windowInsets);
        } else {
            this.f16795a = new g(this, windowInsets);
        }
    }

    static g0.b o(g0.b bVar, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, bVar.f13440a - i10);
        int iMax2 = Math.max(0, bVar.f13441b - i11);
        int iMax3 = Math.max(0, bVar.f13442c - i12);
        int iMax4 = Math.max(0, bVar.f13443d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? bVar : g0.b.b(iMax, iMax2, iMax3, iMax4);
    }

    public static x1 w(WindowInsets windowInsets) {
        return x(windowInsets, null);
    }

    public static x1 x(WindowInsets windowInsets, View view) {
        x1 x1Var = new x1((WindowInsets) p0.g.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            x1Var.t(y0.E(view));
            x1Var.d(view.getRootView());
        }
        return x1Var;
    }

    public x1 a() {
        return this.f16795a.a();
    }

    public x1 b() {
        return this.f16795a.b();
    }

    public x1 c() {
        return this.f16795a.c();
    }

    void d(View view) {
        this.f16795a.d(view);
    }

    public r e() {
        return this.f16795a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x1) {
            return p0.b.a(this.f16795a, ((x1) obj).f16795a);
        }
        return false;
    }

    public g0.b f(int i10) {
        return this.f16795a.g(i10);
    }

    public g0.b g() {
        return this.f16795a.i();
    }

    public g0.b h() {
        return this.f16795a.j();
    }

    public int hashCode() {
        k kVar = this.f16795a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    public int i() {
        return this.f16795a.k().f13443d;
    }

    public int j() {
        return this.f16795a.k().f13440a;
    }

    public int k() {
        return this.f16795a.k().f13442c;
    }

    public int l() {
        return this.f16795a.k().f13441b;
    }

    public boolean m() {
        return !this.f16795a.k().equals(g0.b.f13439e);
    }

    public x1 n(int i10, int i11, int i12, int i13) {
        return this.f16795a.m(i10, i11, i12, i13);
    }

    public boolean p() {
        return this.f16795a.n();
    }

    public x1 q(int i10, int i11, int i12, int i13) {
        return new a(this).d(g0.b.b(i10, i11, i12, i13)).a();
    }

    void r(g0.b[] bVarArr) {
        this.f16795a.p(bVarArr);
    }

    void s(g0.b bVar) {
        this.f16795a.q(bVar);
    }

    void t(x1 x1Var) {
        this.f16795a.r(x1Var);
    }

    void u(g0.b bVar) {
        this.f16795a.s(bVar);
    }

    public WindowInsets v() {
        k kVar = this.f16795a;
        if (kVar instanceof f) {
            return ((f) kVar).f16811c;
        }
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Field f16797e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static boolean f16798f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static Constructor f16799g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f16800h = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsets f16801c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g0.b f16802d;

        b() {
            this.f16801c = i();
        }

        private static WindowInsets i() {
            if (!f16798f) {
                try {
                    f16797e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException unused) {
                }
                f16798f = true;
            }
            Field field = f16797e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException unused2) {
                }
            }
            if (!f16800h) {
                try {
                    f16799g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException unused3) {
                }
                f16800h = true;
            }
            Constructor constructor = f16799g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException unused4) {
                }
            }
            return null;
        }

        @Override // q0.x1.e
        x1 b() {
            a();
            x1 x1VarW = x1.w(this.f16801c);
            x1VarW.r(this.f16805b);
            x1VarW.u(this.f16802d);
            return x1VarW;
        }

        @Override // q0.x1.e
        void e(g0.b bVar) {
            this.f16802d = bVar;
        }

        @Override // q0.x1.e
        void g(g0.b bVar) {
            WindowInsets windowInsets = this.f16801c;
            if (windowInsets != null) {
                this.f16801c = windowInsets.replaceSystemWindowInsets(bVar.f13440a, bVar.f13441b, bVar.f13442c, bVar.f13443d);
            }
        }

        b(x1 x1Var) {
            super(x1Var);
            this.f16801c = x1Var.v();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f16803c;

        c() {
            this.f16803c = n0.e.a();
        }

        @Override // q0.x1.e
        x1 b() {
            a();
            x1 x1VarW = x1.w(this.f16803c.build());
            x1VarW.r(this.f16805b);
            return x1VarW;
        }

        @Override // q0.x1.e
        void d(g0.b bVar) {
            this.f16803c.setMandatorySystemGestureInsets(bVar.e());
        }

        @Override // q0.x1.e
        void e(g0.b bVar) {
            this.f16803c.setStableInsets(bVar.e());
        }

        @Override // q0.x1.e
        void f(g0.b bVar) {
            this.f16803c.setSystemGestureInsets(bVar.e());
        }

        @Override // q0.x1.e
        void g(g0.b bVar) {
            this.f16803c.setSystemWindowInsets(bVar.e());
        }

        @Override // q0.x1.e
        void h(g0.b bVar) {
            this.f16803c.setTappableElementInsets(bVar.e());
        }

        c(x1 x1Var) {
            WindowInsets.Builder builderA;
            super(x1Var);
            WindowInsets windowInsetsV = x1Var.v();
            if (windowInsetsV != null) {
                builderA = d2.a(windowInsetsV);
            } else {
                builderA = n0.e.a();
            }
            this.f16803c = builderA;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class g extends f {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private g0.b f16816m;

        g(x1 x1Var, WindowInsets windowInsets) {
            super(x1Var, windowInsets);
            this.f16816m = null;
        }

        @Override // q0.x1.k
        x1 b() {
            return x1.w(this.f16811c.consumeStableInsets());
        }

        @Override // q0.x1.k
        x1 c() {
            return x1.w(this.f16811c.consumeSystemWindowInsets());
        }

        @Override // q0.x1.k
        final g0.b i() {
            if (this.f16816m == null) {
                this.f16816m = g0.b.b(this.f16811c.getStableInsetLeft(), this.f16811c.getStableInsetTop(), this.f16811c.getStableInsetRight(), this.f16811c.getStableInsetBottom());
            }
            return this.f16816m;
        }

        @Override // q0.x1.k
        boolean n() {
            return this.f16811c.isConsumed();
        }

        @Override // q0.x1.k
        public void s(g0.b bVar) {
            this.f16816m = bVar;
        }

        g(x1 x1Var, g gVar) {
            super(x1Var, gVar);
            this.f16816m = null;
            this.f16816m = gVar.f16816m;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class f extends k {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f16806h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static Method f16807i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static Class f16808j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static Field f16809k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static Field f16810l;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f16811c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g0.b[] f16812d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private g0.b f16813e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private x1 f16814f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        g0.b f16815g;

        f(x1 x1Var, WindowInsets windowInsets) {
            super(x1Var);
            this.f16813e = null;
            this.f16811c = windowInsets;
        }

        @SuppressLint({"WrongConstant"})
        private g0.b t(int i10, boolean z10) {
            g0.b bVarA = g0.b.f13439e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    bVarA = g0.b.a(bVarA, u(i11, z10));
                }
            }
            return bVarA;
        }

        private g0.b v() {
            x1 x1Var = this.f16814f;
            return x1Var != null ? x1Var.g() : g0.b.f13439e;
        }

        private g0.b w(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f16806h) {
                x();
            }
            Method method = f16807i;
            if (method != null && f16808j != null && f16809k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        return null;
                    }
                    Rect rect = (Rect) f16809k.get(f16810l.get(objInvoke));
                    if (rect != null) {
                        return g0.b.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e10) {
                    e10.getMessage();
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void x() {
            try {
                f16807i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f16808j = cls;
                f16809k = cls.getDeclaredField("mVisibleInsets");
                f16810l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f16809k.setAccessible(true);
                f16810l.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                e10.getMessage();
            }
            f16806h = true;
        }

        @Override // q0.x1.k
        void d(View view) {
            g0.b bVarW = w(view);
            if (bVarW == null) {
                bVarW = g0.b.f13439e;
            }
            q(bVarW);
        }

        @Override // q0.x1.k
        void e(x1 x1Var) {
            x1Var.t(this.f16814f);
            x1Var.s(this.f16815g);
        }

        @Override // q0.x1.k
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f16815g, ((f) obj).f16815g);
            }
            return false;
        }

        @Override // q0.x1.k
        public g0.b g(int i10) {
            return t(i10, false);
        }

        @Override // q0.x1.k
        final g0.b k() {
            if (this.f16813e == null) {
                this.f16813e = g0.b.b(this.f16811c.getSystemWindowInsetLeft(), this.f16811c.getSystemWindowInsetTop(), this.f16811c.getSystemWindowInsetRight(), this.f16811c.getSystemWindowInsetBottom());
            }
            return this.f16813e;
        }

        @Override // q0.x1.k
        x1 m(int i10, int i11, int i12, int i13) {
            a aVar = new a(x1.w(this.f16811c));
            aVar.d(x1.o(k(), i10, i11, i12, i13));
            aVar.c(x1.o(i(), i10, i11, i12, i13));
            return aVar.a();
        }

        @Override // q0.x1.k
        boolean o() {
            return this.f16811c.isRound();
        }

        @Override // q0.x1.k
        public void p(g0.b[] bVarArr) {
            this.f16812d = bVarArr;
        }

        @Override // q0.x1.k
        void q(g0.b bVar) {
            this.f16815g = bVar;
        }

        @Override // q0.x1.k
        void r(x1 x1Var) {
            this.f16814f = x1Var;
        }

        protected g0.b u(int i10, boolean z10) {
            g0.b bVarG;
            int i11;
            if (i10 == 1) {
                return z10 ? g0.b.b(0, Math.max(v().f13441b, k().f13441b), 0, 0) : g0.b.b(0, k().f13441b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    g0.b bVarV = v();
                    g0.b bVarI = i();
                    return g0.b.b(Math.max(bVarV.f13440a, bVarI.f13440a), 0, Math.max(bVarV.f13442c, bVarI.f13442c), Math.max(bVarV.f13443d, bVarI.f13443d));
                }
                g0.b bVarK = k();
                x1 x1Var = this.f16814f;
                bVarG = x1Var != null ? x1Var.g() : null;
                int iMin = bVarK.f13443d;
                if (bVarG != null) {
                    iMin = Math.min(iMin, bVarG.f13443d);
                }
                return g0.b.b(bVarK.f13440a, 0, bVarK.f13442c, iMin);
            }
            if (i10 != 8) {
                if (i10 == 16) {
                    return j();
                }
                if (i10 == 32) {
                    return h();
                }
                if (i10 == 64) {
                    return l();
                }
                if (i10 != 128) {
                    return g0.b.f13439e;
                }
                x1 x1Var2 = this.f16814f;
                r rVarE = x1Var2 != null ? x1Var2.e() : f();
                return rVarE != null ? g0.b.b(rVarE.b(), rVarE.d(), rVarE.c(), rVarE.a()) : g0.b.f13439e;
            }
            g0.b[] bVarArr = this.f16812d;
            bVarG = bVarArr != null ? bVarArr[l.c(8)] : null;
            if (bVarG != null) {
                return bVarG;
            }
            g0.b bVarK2 = k();
            g0.b bVarV2 = v();
            int i12 = bVarK2.f13443d;
            if (i12 > bVarV2.f13443d) {
                return g0.b.b(0, 0, 0, i12);
            }
            g0.b bVar = this.f16815g;
            return (bVar == null || bVar.equals(g0.b.f13439e) || (i11 = this.f16815g.f13443d) <= bVarV2.f13443d) ? g0.b.f13439e : g0.b.b(0, 0, 0, i11);
        }

        f(x1 x1Var, f fVar) {
            this(x1Var, new WindowInsets(fVar.f16811c));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class i extends h {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private g0.b f16817n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private g0.b f16818o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private g0.b f16819p;

        i(x1 x1Var, WindowInsets windowInsets) {
            super(x1Var, windowInsets);
            this.f16817n = null;
            this.f16818o = null;
            this.f16819p = null;
        }

        @Override // q0.x1.k
        g0.b h() {
            if (this.f16818o == null) {
                this.f16818o = g0.b.d(this.f16811c.getMandatorySystemGestureInsets());
            }
            return this.f16818o;
        }

        @Override // q0.x1.k
        g0.b j() {
            if (this.f16817n == null) {
                this.f16817n = g0.b.d(this.f16811c.getSystemGestureInsets());
            }
            return this.f16817n;
        }

        @Override // q0.x1.k
        g0.b l() {
            if (this.f16819p == null) {
                this.f16819p = g0.b.d(this.f16811c.getTappableElementInsets());
            }
            return this.f16819p;
        }

        @Override // q0.x1.f, q0.x1.k
        x1 m(int i10, int i11, int i12, int i13) {
            return x1.w(this.f16811c.inset(i10, i11, i12, i13));
        }

        i(x1 x1Var, i iVar) {
            super(x1Var, iVar);
            this.f16817n = null;
            this.f16818o = null;
            this.f16819p = null;
        }

        @Override // q0.x1.g, q0.x1.k
        public void s(g0.b bVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f16796a;

        public a() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f16796a = new d();
            } else if (i10 >= 29) {
                this.f16796a = new c();
            } else {
                this.f16796a = new b();
            }
        }

        public x1 a() {
            return this.f16796a.b();
        }

        public a b(int i10, g0.b bVar) {
            this.f16796a.c(i10, bVar);
            return this;
        }

        public a c(g0.b bVar) {
            this.f16796a.e(bVar);
            return this;
        }

        public a d(g0.b bVar) {
            this.f16796a.g(bVar);
            return this;
        }

        public a(x1 x1Var) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f16796a = new d(x1Var);
            } else if (i10 >= 29) {
                this.f16796a = new c(x1Var);
            } else {
                this.f16796a = new b(x1Var);
            }
        }
    }

    public x1(x1 x1Var) {
        if (x1Var != null) {
            k kVar = x1Var.f16795a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && (kVar instanceof j)) {
                this.f16795a = new j(this, (j) kVar);
            } else if (i10 >= 29 && (kVar instanceof i)) {
                this.f16795a = new i(this, (i) kVar);
            } else if (i10 >= 28 && (kVar instanceof h)) {
                this.f16795a = new h(this, (h) kVar);
            } else if (kVar instanceof g) {
                this.f16795a = new g(this, (g) kVar);
            } else if (kVar instanceof f) {
                this.f16795a = new f(this, (f) kVar);
            } else {
                this.f16795a = new k(this);
            }
            kVar.e(this);
            return;
        }
        this.f16795a = new k(this);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final x1 f16821b = new a().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final x1 f16822a;

        k(x1 x1Var) {
            this.f16822a = x1Var;
        }

        x1 a() {
            return this.f16822a;
        }

        x1 b() {
            return this.f16822a;
        }

        x1 c() {
            return this.f16822a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return o() == kVar.o() && n() == kVar.n() && p0.b.a(k(), kVar.k()) && p0.b.a(i(), kVar.i()) && p0.b.a(f(), kVar.f());
        }

        r f() {
            return null;
        }

        g0.b g(int i10) {
            return g0.b.f13439e;
        }

        g0.b h() {
            return k();
        }

        public int hashCode() {
            return p0.b.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        g0.b i() {
            return g0.b.f13439e;
        }

        g0.b j() {
            return k();
        }

        g0.b k() {
            return g0.b.f13439e;
        }

        g0.b l() {
            return k();
        }

        x1 m(int i10, int i11, int i12, int i13) {
            return f16821b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        void d(View view) {
        }

        void e(x1 x1Var) {
        }

        public void p(g0.b[] bVarArr) {
        }

        void q(g0.b bVar) {
        }

        void r(x1 x1Var) {
        }

        public void s(g0.b bVar) {
        }
    }
}
