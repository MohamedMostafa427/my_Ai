package x8;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class w extends kotlinx.coroutines.a implements kotlin.coroutines.jvm.internal.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e8.c f18584h;

    public w(kotlin.coroutines.d dVar, e8.c cVar) {
        super(dVar, true, true);
        this.f18584h = cVar;
    }

    @Override // kotlinx.coroutines.y1
    protected void D(Object obj) {
        i.b(kotlin.coroutines.intrinsics.a.d(this.f18584h), kotlinx.coroutines.b0.a(obj, this.f18584h));
    }

    @Override // kotlinx.coroutines.a
    protected void R0(Object obj) {
        e8.c cVar = this.f18584h;
        cVar.resumeWith(kotlinx.coroutines.b0.a(obj, cVar));
    }

    @Override // kotlin.coroutines.jvm.internal.c
    public final kotlin.coroutines.jvm.internal.c getCallerFrame() {
        e8.c cVar = this.f18584h;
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
