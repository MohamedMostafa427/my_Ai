package x4;

import android.content.Context;
import f5.n0;
import f5.w0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f18245a;

        private b() {
        }

        @Override // x4.v.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.f18245a = (Context) z4.d.b(context);
            return this;
        }

        @Override // x4.v.a
        public v build() {
            z4.d.a(this.f18245a, Context.class);
            return new c(this.f18245a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c extends v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f18246a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private y7.a f18247c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private y7.a f18248e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private y7.a f18249h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private y7.a f18250i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private y7.a f18251j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private y7.a f18252k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private y7.a f18253l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private y7.a f18254m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private y7.a f18255n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private y7.a f18256o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private y7.a f18257p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private y7.a f18258q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private y7.a f18259r;

        private void d(Context context) {
            this.f18247c = z4.a.a(k.a());
            z4.b bVarA = z4.c.a(context);
            this.f18248e = bVarA;
            y4.h hVarA = y4.h.a(bVarA, h5.c.a(), h5.d.a());
            this.f18249h = hVarA;
            this.f18250i = z4.a.a(y4.j.a(this.f18248e, hVarA));
            this.f18251j = w0.a(this.f18248e, f5.g.a(), f5.i.a());
            this.f18252k = z4.a.a(f5.h.a(this.f18248e));
            this.f18253l = z4.a.a(n0.a(h5.c.a(), h5.d.a(), f5.j.a(), this.f18251j, this.f18252k));
            d5.g gVarB = d5.g.b(h5.c.a());
            this.f18254m = gVarB;
            d5.i iVarA = d5.i.a(this.f18248e, this.f18253l, gVarB, h5.d.a());
            this.f18255n = iVarA;
            y7.a aVar = this.f18247c;
            y7.a aVar2 = this.f18250i;
            y7.a aVar3 = this.f18253l;
            this.f18256o = d5.d.a(aVar, aVar2, iVarA, aVar3, aVar3);
            y7.a aVar4 = this.f18248e;
            y7.a aVar5 = this.f18250i;
            y7.a aVar6 = this.f18253l;
            this.f18257p = e5.p.a(aVar4, aVar5, aVar6, this.f18255n, this.f18247c, aVar6, h5.c.a(), h5.d.a(), this.f18253l);
            y7.a aVar7 = this.f18247c;
            y7.a aVar8 = this.f18253l;
            this.f18258q = e5.t.a(aVar7, aVar8, this.f18255n, aVar8);
            this.f18259r = z4.a.a(w.a(h5.c.a(), h5.d.a(), this.f18256o, this.f18257p, this.f18258q));
        }

        @Override // x4.v
        f5.d a() {
            return (f5.d) this.f18253l.get();
        }

        @Override // x4.v
        u b() {
            return (u) this.f18259r.get();
        }

        private c(Context context) {
            this.f18246a = this;
            d(context);
        }
    }

    public static v.a a() {
        return new b();
    }
}
