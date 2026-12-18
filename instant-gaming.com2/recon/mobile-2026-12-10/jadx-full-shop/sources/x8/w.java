package x8;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class w extends kotlinx.coroutines.a implements kotlin.coroutines.jvm.internal.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e8.c f18600h;

    public w(kotlin.coroutines.d dVar, e8.c cVar) {
        super(dVar, true, true);
        this.f18600h = cVar;
    }

    @Override // kotlinx.coroutines.y1
    protected void D(Object obj) {
        i.b(kotlin.coroutines.intrinsics.a.d(this.f18600h), kotlinx.coroutines.b0.a(obj, this.f18600h));
    }

    @Override // kotlinx.coroutines.a
    protected void R0(Object obj) {
        e8.c cVar = this.f18600h;
        cVar.resumeWith(kotlinx.coroutines.b0.a(obj, cVar));
    }

    @Override // kotlin.coroutines.jvm.internal.c
    public final kotlin.coroutines.jvm.internal.c getCallerFrame() {
        e8.c cVar = this.f18600h;
        if (cVar instanceof kotlin.coroutines.jvm.internal.c) {
            return (kotlin.coroutines.jvm.internal.c) cVar;
        }
        return null;
    }

    @Override // kotlinx.coroutines.y1
    protected final boolean p0() {
        return true;
    }

    public void V0() {
    }
}
