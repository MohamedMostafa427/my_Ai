package f1;

import android.util.AndroidRuntimeException;
import android.view.View;
import java.util.ArrayList;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements f1.c.InterfaceC0166c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f13286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final f1.i f13287e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f13292j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f1.c f13295m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p f13270n = new f("translationX");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p f13271o = new g("translationY");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p f13272p = new C0167h("translationZ");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final p f13273q = new i("scaleX");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final p f13274r = new j("scaleY");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p f13275s = new k("rotation");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p f13276t = new l("rotationX");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final p f13277u = new m("rotationY");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p f13278v = new n("x");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final p f13279w = new a("y");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p f13280x = new b("z");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final p f13281y = new c("alpha");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final p f13282z = new d("scrollX");
    public static final p A = new e("scrollY");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f13283a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f13284b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f13285c = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f13288f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f13289g = Float.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f13290h = -Float.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f13291i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayList f13293k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList f13294l = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class C0167h extends p {
        C0167h(String str) {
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f13296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f13297b;

        o() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class p extends f1.i {
        /* synthetic */ p(String str, f fVar) {
            this(str);
        }

        private p(String str) {
            super(str);
        }
    }

    h(Object obj, f1.i iVar) {
        this.f13286d = obj;
        this.f13287e = iVar;
        if (iVar == f13275s || iVar == f13276t || iVar == f13277u) {
            this.f13292j = 0.1f;
            return;
        }
        if (iVar == f13281y) {
            this.f13292j = 0.00390625f;
        } else if (iVar == f13273q || iVar == f13274r) {
            this.f13292j = 0.002f;
        } else {
            this.f13292j = 1.0f;
        }
    }

    private void b(boolean z10) {
        this.f13288f = false;
        c().k(this);
        this.f13291i = 0L;
        this.f13285c = false;
        for (int i10 = 0; i10 < this.f13293k.size(); i10++) {
            if (this.f13293k.get(i10) != null) {
                android.support.v4.media.a.a(this.f13293k.get(i10));
                throw null;
            }
        }
        g(this.f13293k);
    }

    private float d() {
        return this.f13287e.a(this.f13286d);
    }

    private static void g(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void m() {
        if (this.f13288f) {
            return;
        }
        this.f13288f = true;
        if (!this.f13285c) {
            this.f13284b = d();
        }
        float f10 = this.f13284b;
        if (f10 > this.f13289g || f10 < this.f13290h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        c().d(this, 0L);
    }

    @Override // f1.c.InterfaceC0166c
    public boolean a(long j10) {
        long j11 = this.f13291i;
        if (j11 == 0) {
            this.f13291i = j10;
            i(this.f13284b);
            return false;
        }
        long j12 = j10 - j11;
        this.f13291i = j10;
        float fG = c().g();
        boolean zN = n(fG == 0.0f ? 2147483647L : (long) (j12 / fG));
        float fMin = Math.min(this.f13284b, this.f13289g);
        this.f13284b = fMin;
        float fMax = Math.max(fMin, this.f13290h);
        this.f13284b = fMax;
        i(fMax);
        if (zN) {
            b(false);
        }
        return zN;
    }

    public f1.c c() {
        f1.c cVar = this.f13295m;
        return cVar != null ? cVar : f1.c.h();
    }

    float e() {
        return this.f13292j * 0.75f;
    }

    public boolean f() {
        return this.f13288f;
    }

    public h h(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f13292j = f10;
        k(f10 * 0.75f);
        return this;
    }

    void i(float f10) {
        this.f13287e.b(this.f13286d, f10);
        for (int i10 = 0; i10 < this.f13294l.size(); i10++) {
            if (this.f13294l.get(i10) != null) {
                android.support.v4.media.a.a(this.f13294l.get(i10));
                throw null;
            }
        }
        g(this.f13294l);
    }

    public h j(float f10) {
        this.f13284b = f10;
        this.f13285c = true;
        return this;
    }

    abstract void k(float f10);

    public void l() {
        if (!c().j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f13288f) {
            return;
        }
        m();
    }

    abstract boolean n(long j10);
}
