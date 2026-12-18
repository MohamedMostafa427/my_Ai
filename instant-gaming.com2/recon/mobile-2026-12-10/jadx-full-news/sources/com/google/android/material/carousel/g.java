package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f9481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9484f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f9485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9486b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f9488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f9489e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f9487c = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9490f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f9491g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f9492h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f9493i = -1;

        public b(float f10, int i10) {
            this.f9485a = f10;
            this.f9486b = i10;
        }

        private static float j(float f10, float f11, int i10, int i11) {
            return (f10 - (i10 * f11)) + (i11 * f11);
        }

        public b a(float f10, float f11, float f12) {
            return d(f10, f11, f12, false, true);
        }

        public b b(float f10, float f11, float f12) {
            return c(f10, f11, f12, false);
        }

        public b c(float f10, float f11, float f12, boolean z10) {
            return d(f10, f11, f12, z10, false);
        }

        public b d(float f10, float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            int i10 = this.f9486b;
            if (f15 > i10) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, i10));
            } else {
                fAbs = 0.0f;
                if (f14 < 0.0f) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, 0.0f));
                }
            }
            return e(f10, f11, f12, z10, z11, fAbs);
        }

        public b e(float f10, float f11, float f12, boolean z10, boolean z11, float f13) {
            return f(f10, f11, f12, z10, z11, f13, 0.0f, 0.0f);
        }

        public b f(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, float f15) {
            if (f12 <= 0.0f) {
                return this;
            }
            if (z11) {
                if (z10) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.f9493i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f9493i = this.f9487c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            if (z10) {
                if (this.f9488d == null) {
                    this.f9488d = cVar;
                    this.f9490f = this.f9487c.size();
                }
                if (this.f9491g != -1 && this.f9487c.size() - this.f9491g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f9488d.f9497d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f9489e = cVar;
                this.f9491g = this.f9487c.size();
            } else {
                if (this.f9488d == null && cVar.f9497d < this.f9492h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f9489e != null && cVar.f9497d > this.f9492h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f9492h = cVar.f9497d;
            this.f9487c.add(cVar);
            return this;
        }

        public b g(float f10, float f11, float f12, int i10) {
            return h(f10, f11, f12, i10, false);
        }

        public b h(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    c((i11 * f12) + f10, f11, f12, z10);
                }
            }
            return this;
        }

        public g i() {
            if (this.f9488d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f9487c.size(); i10++) {
                c cVar = (c) this.f9487c.get(i10);
                arrayList.add(new c(j(this.f9488d.f9495b, this.f9485a, this.f9490f, i10), cVar.f9495b, cVar.f9496c, cVar.f9497d, cVar.f9498e, cVar.f9499f, cVar.f9500g, cVar.f9501h));
            }
            return new g(this.f9485a, arrayList, this.f9490f, this.f9491g, this.f9486b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f9494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f9495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f9496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f9497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f9498e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final float f9499f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final float f9500g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final float f9501h;

        c(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, 0.0f, 0.0f, 0.0f);
        }

        static c a(c cVar, c cVar2, float f10) {
            return new c(l5.a.a(cVar.f9494a, cVar2.f9494a, f10), l5.a.a(cVar.f9495b, cVar2.f9495b, f10), l5.a.a(cVar.f9496c, cVar2.f9496c, f10), l5.a.a(cVar.f9497d, cVar2.f9497d, f10));
        }

        c(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.f9494a = f10;
            this.f9495b = f11;
            this.f9496c = f12;
            this.f9497d = f13;
            this.f9498e = z10;
            this.f9499f = f14;
            this.f9500g = f15;
            this.f9501h = f16;
        }
    }

    static g o(g gVar, g gVar2, float f10) {
        if (gVar.g() != gVar2.g()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List listH = gVar.h();
        List listH2 = gVar2.h();
        if (listH.size() != listH2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < gVar.h().size(); i10++) {
            arrayList.add(c.a((c) listH.get(i10), (c) listH2.get(i10), f10));
        }
        return new g(gVar.g(), arrayList, l5.a.c(gVar.c(), gVar2.c(), f10), l5.a.c(gVar.j(), gVar2.j(), f10), gVar.f9484f);
    }

    static g p(g gVar, int i10) {
        b bVar = new b(gVar.g(), i10);
        float f10 = (i10 - gVar.k().f9495b) - (gVar.k().f9497d / 2.0f);
        int size = gVar.h().size() - 1;
        while (size >= 0) {
            c cVar = (c) gVar.h().get(size);
            bVar.d((cVar.f9497d / 2.0f) + f10, cVar.f9496c, cVar.f9497d, size >= gVar.c() && size <= gVar.j(), cVar.f9498e);
            f10 += cVar.f9497d;
            size--;
        }
        return bVar.i();
    }

    int a() {
        return this.f9484f;
    }

    c b() {
        return (c) this.f9481c.get(this.f9482d);
    }

    int c() {
        return this.f9482d;
    }

    c d() {
        return (c) this.f9481c.get(0);
    }

    c e() {
        for (int i10 = 0; i10 < this.f9481c.size(); i10++) {
            c cVar = (c) this.f9481c.get(i10);
            if (!cVar.f9498e) {
                return cVar;
            }
        }
        return null;
    }

    List f() {
        return this.f9481c.subList(this.f9482d, this.f9483e + 1);
    }

    float g() {
        return this.f9479a;
    }

    List h() {
        return this.f9481c;
    }

    c i() {
        return (c) this.f9481c.get(this.f9483e);
    }

    int j() {
        return this.f9483e;
    }

    c k() {
        List list = this.f9481c;
        return (c) list.get(list.size() - 1);
    }

    c l() {
        for (int size = this.f9481c.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f9481c.get(size);
            if (!cVar.f9498e) {
                return cVar;
            }
        }
        return null;
    }

    int m() {
        Iterator it = this.f9481c.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((c) it.next()).f9498e) {
                i10++;
            }
        }
        return this.f9481c.size() - i10;
    }

    int n() {
        return this.f9480b;
    }

    private g(float f10, List list, int i10, int i11, int i12) {
        this.f9479a = f10;
        this.f9481c = Collections.unmodifiableList(list);
        this.f9482d = i10;
        this.f9483e = i11;
        while (i10 <= i11) {
            if (((c) list.get(i10)).f9499f == 0.0f) {
                this.f9480b++;
            }
            i10++;
        }
        this.f9484f = i12;
    }
}
