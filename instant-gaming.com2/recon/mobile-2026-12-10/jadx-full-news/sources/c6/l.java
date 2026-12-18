package c6;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o f6407a;

    public static void b(o oVar, o oVar2) {
        l lVar = (l) oVar;
        if (lVar.f6407a != null) {
            throw new IllegalStateException();
        }
        lVar.f6407a = oVar2;
    }

    @Override // c6.r
    public final Object a() {
        o oVar = this.f6407a;
        if (oVar != null) {
            return oVar.a();
        }
        throw new IllegalStateException();
    }
}
