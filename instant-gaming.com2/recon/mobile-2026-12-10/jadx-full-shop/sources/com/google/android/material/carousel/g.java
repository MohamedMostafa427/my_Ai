package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f9495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9498f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f9499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9500b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f9502d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f9503e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f9501c = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9504f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f9505g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f9506h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f9507i = -1;

        public b(float f10, int i10) {
            this.f9499a = f10;
            this.f9500b = i10;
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
            int i10 = this.f9500b;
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
                int i10 = this.f9507i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f9507i = this.f9501c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            if (z10) {
                if (this.f9502d == null) {
                    this.f9502d = cVar;
                    this.f9504f = this.f9501c.size();
                }
                if (this.f9505g != -1 && this.f9501c.size() - this.f9505g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f9502d.f9511d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f9503e = cVar;
                this.f9505g = this.f9501c.size();
            } else {
                if (this.f9502d == null && cVar.f9511d < this.f9506h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f9503e != null && cVar.f9511d > this.f9506h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f9506h = cVar.f9511d;
            this.f9501c.add(cVar);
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
            if (this.f9502d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f9501c.size(); i10++) {
                c cVar = (c) this.f9501c.get(i10);
                arrayList.add(new c(j(this.f9502d.f9509b, this.f9499a, this.f9504f, i10), cVar.f9509b, cVar.f9510c, cVar.f9511d, cVar.f9512e, cVar.f9513f, cVar.f9514g, cVar.f9515h));
            }
            return new g(this.f9499a, arrayList, this.f9504f, this.f9505g, this.f9500b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f9508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f9509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f9510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f9511d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f9512e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final float f9513f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final float f9514g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final float f9515h;

        c(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, 0.0f, 0.0f, 0.0f);
        }

        static c a(c cVar, c cVar2, float f10) {
            return new c(l5.a.a(cVar.f9508a, cVar2.f9508a, f10), l5.a.a(cVar.f9509b, cVar2.f9509b, f10), l5.a.a(cVar.f9510c, cVar2.f9510c, f10), l5.a.a(cVar.f9511d, cVar2.f9511d, f10));
        }

        c(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.f9508a = f10;
            this.f9509b = f11;
            this.f9510c = f12;
            this.f9511d = f13;
            this.f9512e = z10;
            this.f9513f = f14;
            this.f9514g = f15;
            this.f9515h = f16;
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
        return new g(gVar.g(), arrayList, l5.a.c(gVar.c(), gVar2.c(), f10), l5.a.c(gVar.j(), gVar2.j(), f10), gVar.f9498f);
    }

    static g p(g gVar, int i10) {
        b bVar = new b(gVar.g(), i10);
        float f10 = (i10 - gVar.k().f9509b) - (gVar.k().f9511d / 2.0f);
        int size = gVar.h().size() - 1;
        while (size >= 0) {
            c cVar = (c) gVar.h().get(size);
            bVar.d((cVar.f9511d / 2.0f) + f10, cVar.f9510c, cVar.f9511d, size >= gVar.c() && size <= gVar.j(), cVar.f9512e);
            f10 += cVar.f9511d;
            size--;
        }
        return bVar.i();
    }

    int a() {
        return this.f9498f;
    }

    c b() {
        return (c) this.f9495c.get(this.f9496d);
    }

    int c() {
        return this.f9496d;
    }

    c d() {
        return (c) this.f9495c.get(0);
    }

    c e() {
        for (int i10 = 0; i10 < this.f9495c.size(); i10++) {
            c cVar = (c) this.f9495c.get(i10);
            if (!cVar.f9512e) {
                return cVar;
            }
        }
        return null;
    }

    List f() {
        return this.f9495c.subList(this.f9496d, this.f9497e + 1);
    }

    float g() {
        return this.f9493a;
    }

    List h() {
        return this.f9495c;
    }

    c i() {
        return (c) this.f9495c.get(this.f9497e);
    }

    int j() {
        return this.f9497e;
    }

    c k() {
        List list = this.f9495c;
        return (c) list.get(list.size() - 1);
    }

    c l() {
        for (int size = this.f9495c.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f9495c.get(size);
            if (!cVar.f9512e) {
                return cVar;
            }
        }
        return null;
    }

    int m() {
        Iterator it = this.f9495c.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((c) it.next()).f9512e) {
                i10++;
            }
        }
        return this.f9495c.size() - i10;
    }

    int n() {
        return this.f9494b;
    }

    private g(float f10, List list, int i10, int i11, int i12) {
        this.f9493a = f10;
        this.f9495c = Collections.unmodifiableList(list);
        this.f9496d = i10;
        this.f9497e = i11;
        while (i10 <= i11) {
            if (((c) list.get(i10)).f9513f == 0.0f) {
                this.f9494b++;
            }
            i10++;
        }
        this.f9498f = i12;
    }
}
