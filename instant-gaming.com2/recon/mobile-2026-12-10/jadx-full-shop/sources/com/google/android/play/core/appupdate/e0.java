package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class e0 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f10728a = this;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b6.g f10729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b6.g f10730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b6.g f10731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b6.g f10732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b6.g f10733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b6.g f10734g;

    /* synthetic */ e0(n nVar, d0 d0Var) {
        p pVar = new p(nVar);
        this.f10729b = pVar;
        b6.g gVarA = b6.e.a(new z(pVar));
        this.f10730c = gVarA;
        b6.g gVarA2 = b6.e.a(new x(pVar, gVarA));
        this.f10731d = gVarA2;
        b6.g gVarA3 = b6.e.a(new j(pVar));
        this.f10732e = gVarA3;
        b6.g gVarA4 = b6.e.a(new m(gVarA2, gVarA3, pVar));
        this.f10733f = gVarA4;
        this.f10734g = b6.e.a(new o(gVarA4));
    }

    @Override // com.google.android.play.core.appupdate.e
    public final b zza() {
        return (b) this.f10734g.zza();
    }
}
