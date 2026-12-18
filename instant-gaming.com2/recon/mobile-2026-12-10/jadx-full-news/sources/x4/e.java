package x4;

import android.content.Context;
import f5.n0;
import f5.w0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b implements v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f18229a;

        private b() {
        }

        @Override // x4.v.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.f18229a = (Context) z4.d.b(context);
            return this;
        }

        @Override // x4.v.a
        public v build() {
            z4.d.a(this.f18229a, Context.class);
            return new c(this.f18229a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c extends v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f18230a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private y7.a f18231c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private y7.a f18232e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private y7.a f18233h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private y7.a f18234i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private y7.a f18235j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private y7.a f18236k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private y7.a f18237l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private y7.a f18238m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private y7.a f18239n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private y7.a f18240o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private y7.a f18241p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private y7.a f18242q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private y7.a f18243r;

        private void d(Context context) {
            this.f18231c = z4.a.a(k.a());
            z4.b bVarA = z4.c.a(context);
            this.f18232e = bVarA;
            y4.h hVarA = y4.h.a(bVarA, h5.c.a(), h5.d.a());
            this.f18233h = hVarA;
            this.f18234i = z4.a.a(y4.j.a(this.f18232e, hVarA));
            this.f18235j = w0.a(this.f18232e, f5.g.a(), f5.i.a());
            this.f18236k = z4.a.a(f5.h.a(this.f18232e));
            this.f18237l = z4.a.a(n0.a(h5.c.a(), h5.d.a(), f5.j.a(), this.f18235j, this.f18236k));
            d5.g gVarB = d5.g.b(h5.c.a());
            this.f18238m = gVarB;
            d5.i iVarA = d5.i.a(this.f18232e, this.f18237l, gVarB, h5.d.a());
            this.f18239n = iVarA;
            y7.a aVar = this.f18231c;
            y7.a aVar2 = this.f18234i;
            y7.a aVar3 = this.f18237l;
            this.f18240o = d5.d.a(aVar, aVar2, iVarA, aVar3, aVar3);
            y7.a aVar4 = this.f18232e;
            y7.a aVar5 = this.f18234i;
            y7.a aVar6 = this.f18237l;
            this.f18241p = e5.p.a(aVar4, aVar5, aVar6, this.f18239n, this.f18231c, aVar6, h5.c.a(), h5.d.a(), this.f18237l);
            y7.a aVar7 = this.f18231c;
            y7.a aVar8 = this.f18237l;
            this.f18242q = e5.t.a(aVar7, aVar8, this.f18239n, aVar8);
            this.f18243r = z4.a.a(w.a(h5.c.a(), h5.d.a(), this.f18240o, this.f18241p, this.f18242q));
        }

        @Override // x4.v
        f5.d a() {
            return (f5.d) this.f18237l.get();
        }

        @Override // x4.v
        u b() {
            return (u) this.f18243r.get();
        }

        private c(Context context) {
            this.f18230a = this;
            d(context);
        }
    }

    public static v.a a() {
        return new b();
    }
}
