package k1;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f14290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f14291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f14292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f14293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f14294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f14295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f14296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f14297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f14298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f14299j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f14300k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f14301l;

    public /* synthetic */ t(long j10, long j11, long j12, c cVar, kotlin.jvm.internal.f fVar) {
        this(j10, j11, j12, cVar);
    }

    private final float a(float f10) {
        if (f10 > e()) {
            return this.f14297h;
        }
        float f11 = this.f14300k;
        if (f10 > f11) {
            return (this.f14297h * (f10 - f11)) / (e() - this.f14300k);
        }
        return 0.0f;
    }

    private final d b(float f10, float f11, long j10, long j11, long j12, long j13, long j14, float f12) {
        long jE = p.e(p.j(j11, j10));
        long jK = p.k(j10, p.l(p.l(jE, f10), 1 + f11));
        long jG = j12;
        long jI = p.i(jG, p.b(p.k(j12, j13), 2.0f), f11);
        long jK2 = p.k(j14, p.l(y.c(p.g(jI) - p.g(j14), p.h(jI) - p.h(j14)), f12));
        androidx.collection.g gVarG = g(j11, jE, jK2, y.m(p.j(jK2, j14)));
        if (gVarG != null) {
            jG = gVarG.g();
        }
        return new d(jK, p.b(p.k(jK, p.l(jG, 2.0f)), 3.0f), jG, jK2, null);
    }

    private final androidx.collection.g g(long j10, long j11, long j12, long j13) {
        long jM = y.m(j13);
        float fD = p.d(j11, jM);
        if (Math.abs(fD) < 1.0E-4f) {
            return null;
        }
        float fD2 = p.d(p.j(j12, j10), jM);
        if (Math.abs(fD) < Math.abs(fD2) * 1.0E-4f) {
            return null;
        }
        return androidx.collection.g.a(p.k(j10, p.l(j11, fD2 / fD)));
    }

    public final long c() {
        return this.f14301l;
    }

    public final List d(float f10, float f11) {
        float fMin = Math.min(f10, f11);
        float f12 = this.f14300k;
        if (f12 < 1.0E-4f || fMin < 1.0E-4f || this.f14296g < 1.0E-4f) {
            long j10 = this.f14291b;
            this.f14301l = j10;
            return kotlin.collections.k.e(d.f14263b.b(p.g(j10), p.h(this.f14291b), p.g(this.f14291b), p.h(this.f14291b)));
        }
        float fMin2 = Math.min(fMin, f12);
        float fA = a(f10);
        float fA2 = a(f11);
        float f13 = (this.f14296g * fMin2) / this.f14300k;
        this.f14301l = p.k(this.f14291b, p.l(p.e(p.b(p.k(this.f14294e, this.f14295f), 2.0f)), (float) Math.sqrt(y.n(f13) + y.n(fMin2))));
        long jK = p.k(this.f14291b, p.l(this.f14294e, fMin2));
        long jK2 = p.k(this.f14291b, p.l(this.f14295f, fMin2));
        d dVarB = b(fMin2, fA, this.f14291b, this.f14290a, jK, jK2, this.f14301l, f13);
        d dVarL = b(fMin2, fA2, this.f14291b, this.f14292c, jK2, jK, this.f14301l, f13).l();
        return kotlin.collections.k.o(dVarB, d.f14263b.a(p.g(this.f14301l), p.h(this.f14301l), dVarB.d(), dVarB.e(), dVarL.b(), dVarL.c()), dVarL);
    }

    public final float e() {
        return (1 + this.f14297h) * this.f14300k;
    }

    public final float f() {
        return this.f14300k;
    }

    private t(long j10, long j11, long j12, c cVar) {
        this.f14290a = j10;
        this.f14291b = j11;
        this.f14292c = j12;
        this.f14293d = cVar;
        long jE = p.e(p.j(j10, j11));
        this.f14294e = jE;
        long jE2 = p.e(p.j(j12, j11));
        this.f14295f = jE2;
        float fA = cVar != null ? cVar.a() : 0.0f;
        this.f14296g = fA;
        this.f14297h = cVar != null ? cVar.b() : 0.0f;
        float fD = p.d(jE, jE2);
        this.f14298i = fD;
        float f10 = 1;
        float fSqrt = (float) Math.sqrt(f10 - y.n(fD));
        this.f14299j = fSqrt;
        this.f14300k = ((double) fSqrt) > 0.001d ? (fA * (fD + f10)) / fSqrt : 0.0f;
        this.f14301l = androidx.collection.g.b(0.0f, 0.0f);
    }
}
