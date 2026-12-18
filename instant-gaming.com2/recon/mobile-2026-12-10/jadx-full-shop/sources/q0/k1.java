package q0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f16720a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WindowInsets f16723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16724b;

        public b(int i10) {
            this.f16724b = i10;
        }

        public final int a() {
            return this.f16724b;
        }

        public abstract void b(k1 k1Var);

        public abstract void c(k1 k1Var);

        public abstract x1 d(x1 x1Var, List list);

        public abstract a e(k1 k1Var, a aVar);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Interpolator f16725e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Interpolator f16726f = new l1.a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f16727g = new DecelerateInterpolator();

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f16728a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private x1 f16729b;

            /* JADX INFO: renamed from: q0.k1$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
            class C0228a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ k1 f16730a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ x1 f16731b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ x1 f16732c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f16733d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f16734e;

                C0228a(k1 k1Var, x1 x1Var, x1 x1Var2, int i10, View view) {
                    this.f16730a = k1Var;
                    this.f16731b = x1Var;
                    this.f16732c = x1Var2;
                    this.f16733d = i10;
                    this.f16734e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f16730a.e(valueAnimator.getAnimatedFraction());
                    c.k(this.f16734e, c.o(this.f16731b, this.f16732c, this.f16730a.b(), this.f16733d), Collections.singletonList(this.f16730a));
                }
            }

            /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ k1 f16736a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f16737b;

                b(k1 k1Var, View view) {
                    this.f16736a = k1Var;
                    this.f16737b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f16736a.e(1.0f);
                    c.i(this.f16737b, this.f16736a);
                }
            }

            /* JADX INFO: renamed from: q0.k1$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
            class RunnableC0229c implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f16739a;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ k1 f16740c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ a f16741e;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f16742h;

                RunnableC0229c(View view, k1 k1Var, a aVar, ValueAnimator valueAnimator) {
                    this.f16739a = view;
                    this.f16740c = k1Var;
                    this.f16741e = aVar;
                    this.f16742h = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.l(this.f16739a, this.f16740c, this.f16741e);
                    this.f16742h.start();
                }
            }

            a(View view, b bVar) {
                this.f16728a = bVar;
                x1 x1VarE = y0.E(view);
                this.f16729b = x1VarE != null ? new x1.a(x1VarE).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f16729b = x1.x(windowInsets, view);
                    return c.m(view, windowInsets);
                }
                x1 x1VarX = x1.x(windowInsets, view);
                if (this.f16729b == null) {
                    this.f16729b = y0.E(view);
                }
                if (this.f16729b == null) {
                    this.f16729b = x1VarX;
                    return c.m(view, windowInsets);
                }
                b bVarN = c.n(view);
                if (bVarN != null && Objects.equals(bVarN.f16723a, windowInsets)) {
                    return c.m(view, windowInsets);
                }
                int iE = c.e(x1VarX, this.f16729b);
                if (iE == 0) {
                    return c.m(view, windowInsets);
                }
                x1 x1Var = this.f16729b;
                k1 k1Var = new k1(iE, c.g(iE, x1VarX, x1Var), 160L);
                k1Var.e(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(k1Var.a());
                a aVarF = c.f(x1VarX, x1Var, iE);
                c.j(view, k1Var, windowInsets, false);
                duration.addUpdateListener(new C0228a(k1Var, x1VarX, x1Var, iE, view));
                duration.addListener(new b(k1Var, view));
                k0.a(view, new RunnableC0229c(view, k1Var, aVarF, duration));
                this.f16729b = x1VarX;
                return c.m(view, windowInsets);
            }
        }

        c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        static int e(x1 x1Var, x1 x1Var2) {
            int i10 = 0;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if (!x1Var.f(i11).equals(x1Var2.f(i11))) {
                    i10 |= i11;
                }
            }
            return i10;
        }

        static a f(x1 x1Var, x1 x1Var2, int i10) {
            g0.b bVarF = x1Var.f(i10);
            g0.b bVarF2 = x1Var2.f(i10);
            return new a(g0.b.b(Math.min(bVarF.f13440a, bVarF2.f13440a), Math.min(bVarF.f13441b, bVarF2.f13441b), Math.min(bVarF.f13442c, bVarF2.f13442c), Math.min(bVarF.f13443d, bVarF2.f13443d)), g0.b.b(Math.max(bVarF.f13440a, bVarF2.f13440a), Math.max(bVarF.f13441b, bVarF2.f13441b), Math.max(bVarF.f13442c, bVarF2.f13442c), Math.max(bVarF.f13443d, bVarF2.f13443d)));
        }

        static Interpolator g(int i10, x1 x1Var, x1 x1Var2) {
            if ((i10 & 8) != 0) {
                return x1Var.f(x1.l.b()).f13443d > x1Var2.f(x1.l.b()).f13443d ? f16725e : f16726f;
            }
            return f16727g;
        }

        private static View.OnApplyWindowInsetsListener h(View view, b bVar) {
            return new a(view, bVar);
        }

        static void i(View view, k1 k1Var) {
            b bVarN = n(view);
            if (bVarN != null) {
                bVarN.b(k1Var);
                if (bVarN.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    i(viewGroup.getChildAt(i10), k1Var);
                }
            }
        }

        static void j(View view, k1 k1Var, WindowInsets windowInsets, boolean z10) {
            b bVarN = n(view);
            if (bVarN != null) {
                bVarN.f16723a = windowInsets;
                if (!z10) {
                    bVarN.c(k1Var);
                    z10 = bVarN.a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    j(viewGroup.getChildAt(i10), k1Var, windowInsets, z10);
                }
            }
        }

        static void k(View view, x1 x1Var, List list) {
            b bVarN = n(view);
            if (bVarN != null) {
                x1Var = bVarN.d(x1Var, list);
                if (bVarN.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    k(viewGroup.getChildAt(i10), x1Var, list);
                }
            }
        }

        static void l(View view, k1 k1Var, a aVar) {
            b bVarN = n(view);
            if (bVarN != null) {
                bVarN.e(k1Var, aVar);
                if (bVarN.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    l(viewGroup.getChildAt(i10), k1Var, aVar);
                }
            }
        }

        static WindowInsets m(View view, WindowInsets windowInsets) {
            return view.getTag(c0.b.L) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b n(View view) {
            Object tag = view.getTag(c0.b.S);
            if (tag instanceof a) {
                return ((a) tag).f16728a;
            }
            return null;
        }

        static x1 o(x1 x1Var, x1 x1Var2, float f10, int i10) {
            x1.a aVar = new x1.a(x1Var);
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    aVar.b(i11, x1Var.f(i11));
                } else {
                    g0.b bVarF = x1Var.f(i11);
                    g0.b bVarF2 = x1Var2.f(i11);
                    float f11 = 1.0f - f10;
                    aVar.b(i11, x1.o(bVarF, (int) (((double) ((bVarF.f13440a - bVarF2.f13440a) * f11)) + 0.5d), (int) (((double) ((bVarF.f13441b - bVarF2.f13441b) * f11)) + 0.5d), (int) (((double) ((bVarF.f13442c - bVarF2.f13442c) * f11)) + 0.5d), (int) (((double) ((bVarF.f13443d - bVarF2.f13443d) * f11)) + 0.5d)));
                }
            }
            return aVar.a();
        }

        static void p(View view, b bVar) {
            Object tag = view.getTag(c0.b.L);
            if (bVar == null) {
                view.setTag(c0.b.S, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerH = h(view, bVar);
            view.setTag(c0.b.S, onApplyWindowInsetsListenerH);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerH);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f16749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f16750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Interpolator f16751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f16752d;

        e(int i10, Interpolator interpolator, long j10) {
            this.f16749a = i10;
            this.f16751c = interpolator;
            this.f16752d = j10;
        }

        public long a() {
            return this.f16752d;
        }

        public float b() {
            Interpolator interpolator = this.f16751c;
            return interpolator != null ? interpolator.getInterpolation(this.f16750b) : this.f16750b;
        }

        public int c() {
            return this.f16749a;
        }

        public void d(float f10) {
            this.f16750b = f10;
        }
    }

    public k1(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f16720a = new d(i10, interpolator, j10);
        } else {
            this.f16720a = new c(i10, interpolator, j10);
        }
    }

    static void d(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.h(view, bVar);
        } else {
            c.p(view, bVar);
        }
    }

    static k1 f(WindowInsetsAnimation windowInsetsAnimation) {
        return new k1(windowInsetsAnimation);
    }

    public long a() {
        return this.f16720a.a();
    }

    public float b() {
        return this.f16720a.b();
    }

    public int c() {
        return this.f16720a.c();
    }

    public void e(float f10) {
        this.f16720a.d(f10);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final WindowInsetsAnimation f16744e;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f16745a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List f16746b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ArrayList f16747c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final HashMap f16748d;

            a(b bVar) {
                super(bVar.a());
                this.f16748d = new HashMap();
                this.f16745a = bVar;
            }

            private k1 a(WindowInsetsAnimation windowInsetsAnimation) {
                k1 k1Var = (k1) this.f16748d.get(windowInsetsAnimation);
                if (k1Var != null) {
                    return k1Var;
                }
                k1 k1VarF = k1.f(windowInsetsAnimation);
                this.f16748d.put(windowInsetsAnimation, k1VarF);
                return k1VarF;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f16745a.b(a(windowInsetsAnimation));
                this.f16748d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f16745a.c(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.f16747c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.f16747c = arrayList2;
                    this.f16746b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = v1.a(list.get(size));
                    k1 k1VarA = a(windowInsetsAnimationA);
                    k1VarA.e(windowInsetsAnimationA.getFraction());
                    this.f16747c.add(k1VarA);
                }
                return this.f16745a.d(x1.w(windowInsets), this.f16746b).v();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f16745a.e(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f16744e = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds e(a aVar) {
            s1.a();
            return r1.a(aVar.a().e(), aVar.b().e());
        }

        public static g0.b f(WindowInsetsAnimation.Bounds bounds) {
            return g0.b.d(bounds.getUpperBound());
        }

        public static g0.b g(WindowInsetsAnimation.Bounds bounds) {
            return g0.b.d(bounds.getLowerBound());
        }

        public static void h(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // q0.k1.e
        public long a() {
            return this.f16744e.getDurationMillis();
        }

        @Override // q0.k1.e
        public float b() {
            return this.f16744e.getInterpolatedFraction();
        }

        @Override // q0.k1.e
        public int c() {
            return this.f16744e.getTypeMask();
        }

        @Override // q0.k1.e
        public void d(float f10) {
            this.f16744e.setFraction(f10);
        }

        d(int i10, Interpolator interpolator, long j10) {
            this(q1.a(i10, interpolator, j10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g0.b f16721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g0.b f16722b;

        public a(g0.b bVar, g0.b bVar2) {
            this.f16721a = bVar;
            this.f16722b = bVar2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public g0.b a() {
            return this.f16721a;
        }

        public g0.b b() {
            return this.f16722b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f16721a + " upper=" + this.f16722b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f16721a = d.g(bounds);
            this.f16722b = d.f(bounds);
        }
    }

    private k1(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f16720a = new d(windowInsetsAnimation);
        }
    }
}
