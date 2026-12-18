package f1;

import android.util.AndroidRuntimeException;
import android.view.View;
import java.util.ArrayList;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements f1.c.InterfaceC0165c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f13269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final f1.i f13270e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f13275j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f1.c f13278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p f13253n = new f("translationX");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p f13254o = new g("translationY");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p f13255p = new C0166h("translationZ");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final p f13256q = new i("scaleX");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final p f13257r = new j("scaleY");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p f13258s = new k("rotation");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p f13259t = new l("rotationX");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final p f13260u = new m("rotationY");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p f13261v = new n("x");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final p f13262w = new a("y");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p f13263x = new b("z");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final p f13264y = new c("alpha");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final p f13265z = new d("scrollX");
    public static final p A = new e("scrollY");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f13266a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f13267b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f13268c = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f13271f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f13272g = Float.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f13273h = -Float.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f13274i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayList f13276k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList f13277l = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends p {
        a(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getY();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setY(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends p {
        b(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return y0.K(view);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            y0.C0(view, f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends p {
        c(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getAlpha();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d extends p {
        d(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollX();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class e extends p {
        e(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollY();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class f extends p {
        f(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationX();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class g extends p {
        g(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationY();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    /* JADX INFO: renamed from: f1.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0166h extends p {
        C0166h(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return y0.H(view);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            y0.A0(view, f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class i extends p {
        i(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleX();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class j extends p {
        j(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleY();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class k extends p {
        k(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotation();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setRotation(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class l extends p {
        l(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationX();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class m extends p {
        m(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationY();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class n extends p {
        n(String str) {
            super(str, null);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getX();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setX(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f13279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f13280b;

        o() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class p extends f1.i {
        /* synthetic */ p(String str, f fVar) {
            this(str);
        }

        private p(String str) {
            super(str);
        }
    }

    h(Object obj, f1.i iVar) {
        this.f13269d = obj;
        this.f13270e = iVar;
        if (iVar == f13258s || iVar == f13259t || iVar == f13260u) {
            this.f13275j = 0.1f;
            return;
        }
        if (iVar == f13264y) {
            this.f13275j = 0.00390625f;
        } else if (iVar == f13256q || iVar == f13257r) {
            this.f13275j = 0.002f;
        } else {
            this.f13275j = 1.0f;
        }
    }

    private void b(boolean z10) {
        this.f13271f = false;
        c().k(this);
        this.f13274i = 0L;
        this.f13268c = false;
        for (int i10 = 0; i10 < this.f13276k.size(); i10++) {
            if (this.f13276k.get(i10) != null) {
                android.support.v4.media.a.a(this.f13276k.get(i10));
                throw null;
            }
        }
        g(this.f13276k);
    }

    private float d() {
        return this.f13270e.a(this.f13269d);
    }

    private static void g(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void m() {
        if (this.f13271f) {
            return;
        }
        this.f13271f = true;
        if (!this.f13268c) {
            this.f13267b = d();
        }
        float f10 = this.f13267b;
        if (f10 > this.f13272g || f10 < this.f13273h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        c().d(this, 0L);
    }

    @Override // f1.c.InterfaceC0165c
    public boolean a(long j10) {
        long j11 = this.f13274i;
        if (j11 == 0) {
            this.f13274i = j10;
            i(this.f13267b);
            return false;
        }
        long j12 = j10 - j11;
        this.f13274i = j10;
        float fG = c().g();
        boolean zN = n(fG == 0.0f ? 2147483647L : (long) (j12 / fG));
        float fMin = Math.min(this.f13267b, this.f13272g);
        this.f13267b = fMin;
        float fMax = Math.max(fMin, this.f13273h);
        this.f13267b = fMax;
        i(fMax);
        if (zN) {
            b(false);
        }
        return zN;
    }

    public f1.c c() {
        f1.c cVar = this.f13278m;
        return cVar != null ? cVar : f1.c.h();
    }

    float e() {
        return this.f13275j * 0.75f;
    }

    public boolean f() {
        return this.f13271f;
    }

    public h h(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f13275j = f10;
        k(f10 * 0.75f);
        return this;
    }

    void i(float f10) {
        this.f13270e.b(this.f13269d, f10);
        for (int i10 = 0; i10 < this.f13277l.size(); i10++) {
            if (this.f13277l.get(i10) != null) {
                android.support.v4.media.a.a(this.f13277l.get(i10));
                throw null;
            }
        }
        g(this.f13277l);
    }

    public h j(float f10) {
        this.f13267b = f10;
        this.f13268c = true;
        return this;
    }

    abstract void k(float f10);

    public void l() {
        if (!c().j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f13271f) {
            return;
        }
        m();
    }

    abstract boolean n(long j10);
}
