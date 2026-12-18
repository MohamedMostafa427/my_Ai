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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f16704a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WindowInsets f16707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16708b;

        public b(int i10) {
            this.f16708b = i10;
        }

        public final int a() {
            return this.f16708b;
        }

        public abstract void b(k1 k1Var);

        public abstract void c(k1 k1Var);

        public abstract x1 d(x1 x1Var, List list);

        public abstract a e(k1 k1Var, a aVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Interpolator f16709e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Interpolator f16710f = new l1.a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f16711g = new DecelerateInterpolator();

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f16712a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private x1 f16713b;

            /* JADX INFO: renamed from: q0.k1$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            class C0227a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ k1 f16714a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ x1 f16715b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ x1 f16716c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f16717d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f16718e;

                C0227a(k1 k1Var, x1 x1Var, x1 x1Var2, int i10, View view) {
                    this.f16714a = k1Var;
                    this.f16715b = x1Var;
                    this.f16716c = x1Var2;
                    this.f16717d = i10;
                    this.f16718e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f16714a.e(valueAnimator.getAnimatedFraction());
                    c.k(this.f16718e, c.o(this.f16715b, this.f16716c, this.f16714a.b(), this.f16717d), Collections.singletonList(this.f16714a));
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ k1 f16720a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f16721b;

                b(k1 k1Var, View view) {
                    this.f16720a = k1Var;
                    this.f16721b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f16720a.e(1.0f);
                    c.i(this.f16721b, this.f16720a);
                }
            }

            /* JADX INFO: renamed from: q0.k1$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            class RunnableC0228c implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f16723a;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ k1 f16724c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ a f16725e;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f16726h;

                RunnableC0228c(View view, k1 k1Var, a aVar, ValueAnimator valueAnimator) {
                    this.f16723a = view;
                    this.f16724c = k1Var;
                    this.f16725e = aVar;
                    this.f16726h = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.l(this.f16723a, this.f16724c, this.f16725e);
                    this.f16726h.start();
                }
            }

            a(View view, b bVar) {
                this.f16712a = bVar;
                x1 x1VarE = y0.E(view);
                this.f16713b = x1VarE != null ? new x1.a(x1VarE).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f16713b = x1.x(windowInsets, view);
                    return c.m(view, windowInsets);
                }
                x1 x1VarX = x1.x(windowInsets, view);
                if (this.f16713b == null) {
                    this.f16713b = y0.E(view);
                }
                if (this.f16713b == null) {
                    this.f16713b = x1VarX;
                    return c.m(view, windowInsets);
                }
                b bVarN = c.n(view);
                if (bVarN != null && Objects.equals(bVarN.f16707a, windowInsets)) {
                    return c.m(view, windowInsets);
                }
                int iE = c.e(x1VarX, this.f16713b);
                if (iE == 0) {
                    return c.m(view, windowInsets);
                }
                x1 x1Var = this.f16713b;
                k1 k1Var = new k1(iE, c.g(iE, x1VarX, x1Var), 160L);
                k1Var.e(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(k1Var.a());
                a aVarF = c.f(x1VarX, x1Var, iE);
                c.j(view, k1Var, windowInsets, false);
                duration.addUpdateListener(new C0227a(k1Var, x1VarX, x1Var, iE, view));
                duration.addListener(new b(k1Var, view));
                k0.a(view, new RunnableC0228c(view, k1Var, aVarF, duration));
                this.f16713b = x1VarX;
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
            return new a(g0.b.b(Math.min(bVarF.f13423a, bVarF2.f13423a), Math.min(bVarF.f13424b, bVarF2.f13424b), Math.min(bVarF.f13425c, bVarF2.f13425c), Math.min(bVarF.f13426d, bVarF2.f13426d)), g0.b.b(Math.max(bVarF.f13423a, bVarF2.f13423a), Math.max(bVarF.f13424b, bVarF2.f13424b), Math.max(bVarF.f13425c, bVarF2.f13425c), Math.max(bVarF.f13426d, bVarF2.f13426d)));
        }

        static Interpolator g(int i10, x1 x1Var, x1 x1Var2) {
            if ((i10 & 8) != 0) {
                return x1Var.f(x1.l.b()).f13426d > x1Var2.f(x1.l.b()).f13426d ? f16709e : f16710f;
            }
            return f16711g;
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
                bVarN.f16707a = windowInsets;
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
                return ((a) tag).f16712a;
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
                    aVar.b(i11, x1.o(bVarF, (int) (((double) ((bVarF.f13423a - bVarF2.f13423a) * f11)) + 0.5d), (int) (((double) ((bVarF.f13424b - bVarF2.f13424b) * f11)) + 0.5d), (int) (((double) ((bVarF.f13425c - bVarF2.f13425c) * f11)) + 0.5d), (int) (((double) ((bVarF.f13426d - bVarF2.f13426d) * f11)) + 0.5d)));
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f16733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f16734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Interpolator f16735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f16736d;

        e(int i10, Interpolator interpolator, long j10) {
            this.f16733a = i10;
            this.f16735c = interpolator;
            this.f16736d = j10;
        }

        public long a() {
            return this.f16736d;
        }

        public float b() {
            Interpolator interpolator = this.f16735c;
            return interpolator != null ? interpolator.getInterpolation(this.f16734b) : this.f16734b;
        }

        public int c() {
            return this.f16733a;
        }

        public void d(float f10) {
            this.f16734b = f10;
        }
    }

    public k1(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f16704a = new d(i10, interpolator, j10);
        } else {
            this.f16704a = new c(i10, interpolator, j10);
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
        return this.f16704a.a();
    }

    public float b() {
        return this.f16704a.b();
    }

    public int c() {
        return this.f16704a.c();
    }

    public void e(float f10) {
        this.f16704a.d(f10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final WindowInsetsAnimation f16728e;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f16729a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List f16730b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ArrayList f16731c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final HashMap f16732d;

            a(b bVar) {
                super(bVar.a());
                this.f16732d = new HashMap();
                this.f16729a = bVar;
            }

            private k1 a(WindowInsetsAnimation windowInsetsAnimation) {
                k1 k1Var = (k1) this.f16732d.get(windowInsetsAnimation);
                if (k1Var != null) {
                    return k1Var;
                }
                k1 k1VarF = k1.f(windowInsetsAnimation);
                this.f16732d.put(windowInsetsAnimation, k1VarF);
                return k1VarF;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f16729a.b(a(windowInsetsAnimation));
                this.f16732d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f16729a.c(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.f16731c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.f16731c = arrayList2;
                    this.f16730b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = v1.a(list.get(size));
                    k1 k1VarA = a(windowInsetsAnimationA);
                    k1VarA.e(windowInsetsAnimationA.getFraction());
                    this.f16731c.add(k1VarA);
                }
                return this.f16729a.d(x1.w(windowInsets), this.f16730b).v();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f16729a.e(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f16728e = windowInsetsAnimation;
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
            return this.f16728e.getDurationMillis();
        }

        @Override // q0.k1.e
        public float b() {
            return this.f16728e.getInterpolatedFraction();
        }

        @Override // q0.k1.e
        public int c() {
            return this.f16728e.getTypeMask();
        }

        @Override // q0.k1.e
        public void d(float f10) {
            this.f16728e.setFraction(f10);
        }

        d(int i10, Interpolator interpolator, long j10) {
            this(q1.a(i10, interpolator, j10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g0.b f16705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g0.b f16706b;

        public a(g0.b bVar, g0.b bVar2) {
            this.f16705a = bVar;
            this.f16706b = bVar2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public g0.b a() {
            return this.f16705a;
        }

        public g0.b b() {
            return this.f16706b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f16705a + " upper=" + this.f16706b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f16705a = d.g(bounds);
            this.f16706b = d.f(bounds);
        }
    }

    private k1(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f16704a = new d(windowInsetsAnimation);
        }
    }
}
