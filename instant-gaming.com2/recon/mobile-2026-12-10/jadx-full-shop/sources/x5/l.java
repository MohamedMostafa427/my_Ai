package x5;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f18366a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f18367c;

    public l(g gVar, float f10) {
        this.f18366a = gVar;
        this.f18367c = f10;
    }

    @Override // x5.g
    boolean d() {
        return this.f18366a.d();
    }

    @Override // x5.g
    public void e(float f10, float f11, float f12, q qVar) {
        this.f18366a.e(f10, f11 - this.f18367c, f12, qVar);
    }
}
