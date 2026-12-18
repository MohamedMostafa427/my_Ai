package k1;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f14273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f14274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f14275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f14276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f14277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f14278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f14279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f14280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f14281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f14282j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f14283k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f14284l;

    public /* synthetic */ t(long j10, long j11, long j12, c cVar, kotlin.jvm.internal.f fVar) {
        this(j10, j11, j12, cVar);
    }

    private final float a(float f10) {
        if (f10 > e()) {
            return this.f14280h;
        }
        float f11 = this.f14283k;
        if (f10 > f11) {
            return (this.f14280h * (f10 - f11)) / (e() - this.f14283k);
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
        return this.f14284l;
    }

    public final List d(float f10, float f11) {
        float fMin = Math.min(f10, f11);
        float f12 = this.f14283k;
        if (f12 < 1.0E-4f || fMin < 1.0E-4f || this.f14279g < 1.0E-4f) {
            long j10 = this.f14274b;
            this.f14284l = j10;
            return kotlin.collections.k.e(d.f14246b.b(p.g(j10), p.h(this.f14274b), p.g(this.f14274b), p.h(this.f14274b)));
        }
        float fMin2 = Math.min(fMin, f12);
        float fA = a(f10);
        float fA2 = a(f11);
        float f13 = (this.f14279g * fMin2) / this.f14283k;
        this.f14284l = p.k(this.f14274b, p.l(p.e(p.b(p.k(this.f14277e, this.f14278f), 2.0f)), (float) Math.sqrt(y.n(f13) + y.n(fMin2))));
        long jK = p.k(this.f14274b, p.l(this.f14277e, fMin2));
        long jK2 = p.k(this.f14274b, p.l(this.f14278f, fMin2));
        d dVarB = b(fMin2, fA, this.f14274b, this.f14273a, jK, jK2, this.f14284l, f13);
        d dVarL = b(fMin2, fA2, this.f14274b, this.f14275c, jK2, jK, this.f14284l, f13).l();
        return kotlin.collections.k.o(dVarB, d.f14246b.a(p.g(this.f14284l), p.h(this.f14284l), dVarB.d(), dVarB.e(), dVarL.b(), dVarL.c()), dVarL);
    }

    public final float e() {
        return (1 + this.f14280h) * this.f14283k;
    }

    public final float f() {
        return this.f14283k;
    }

    private t(long j10, long j11, long j12, c cVar) {
        this.f14273a = j10;
        this.f14274b = j11;
        this.f14275c = j12;
        this.f14276d = cVar;
        long jE = p.e(p.j(j10, j11));
        this.f14277e = jE;
        long jE2 = p.e(p.j(j12, j11));
        this.f14278f = jE2;
        float fA = cVar != null ? cVar.a() : 0.0f;
        this.f14279g = fA;
        this.f14280h = cVar != null ? cVar.b() : 0.0f;
        float fD = p.d(jE, jE2);
        this.f14281i = fD;
        float f10 = 1;
        float fSqrt = (float) Math.sqrt(f10 - y.n(fD));
        this.f14282j = fSqrt;
        this.f14283k = ((double) fSqrt) > 0.001d ? (fA * (fD + f10)) / fSqrt : 0.0f;
        this.f14284l = androidx.collection.g.b(0.0f, 0.0f);
    }
}
