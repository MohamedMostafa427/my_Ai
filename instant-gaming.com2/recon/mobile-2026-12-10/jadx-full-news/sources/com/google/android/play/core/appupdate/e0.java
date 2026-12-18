package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class e0 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f10714a = this;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b6.g f10715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b6.g f10716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b6.g f10717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b6.g f10718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b6.g f10719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b6.g f10720g;

    /* synthetic */ e0(n nVar, d0 d0Var) {
        p pVar = new p(nVar);
        this.f10715b = pVar;
        b6.g gVarA = b6.e.a(new z(pVar));
        this.f10716c = gVarA;
        b6.g gVarA2 = b6.e.a(new x(pVar, gVarA));
        this.f10717d = gVarA2;
        b6.g gVarA3 = b6.e.a(new j(pVar));
        this.f10718e = gVarA3;
        b6.g gVarA4 = b6.e.a(new m(gVarA2, gVarA3, pVar));
        this.f10719f = gVarA4;
        this.f10720g = b6.e.a(new o(gVarA4));
    }

    @Override // com.google.android.play.core.appupdate.e
    public final b zza() {
        return (b) this.f10720g.zza();
    }
}
