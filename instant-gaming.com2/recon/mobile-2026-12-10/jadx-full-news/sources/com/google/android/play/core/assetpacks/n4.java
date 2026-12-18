package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class n4 implements c6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c6.r f11008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c6.r f11009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c6.r f11010c;

    public n4(c6.r rVar, c6.r rVar2, c6.r rVar3) {
        this.f11008a = rVar;
        this.f11009b = rVar2;
        this.f11010c = rVar3;
    }

    @Override // c6.r
    public final /* bridge */ /* synthetic */ Object a() {
        t4 t4Var = j4.b(((o4) this.f11008a).b()) == null ? (t4) c6.m.c(c6.q.a(this.f11009b)).a() : (t4) c6.m.c(c6.q.a(this.f11010c)).a();
        c6.n.a(t4Var);
        return t4Var;
    }
}
