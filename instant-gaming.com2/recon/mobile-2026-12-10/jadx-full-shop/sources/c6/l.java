package c6;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o f6420a;

    public static void b(o oVar, o oVar2) {
        l lVar = (l) oVar;
        if (lVar.f6420a != null) {
            throw new IllegalStateException();
        }
        lVar.f6420a = oVar2;
    }

    @Override // c6.r
    public final Object a() {
        o oVar = this.f6420a;
        if (oVar != null) {
            return oVar.a();
        }
        throw new IllegalStateException();
    }
}
