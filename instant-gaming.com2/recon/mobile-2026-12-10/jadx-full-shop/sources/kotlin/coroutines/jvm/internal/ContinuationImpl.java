package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final kotlin.coroutines.d _context;
    private transient e8.c intercepted;

    public ContinuationImpl(e8.c cVar, kotlin.coroutines.d dVar) {
        super(cVar);
        this._context = dVar;
    }

    @Override // e8.c
    public kotlin.coroutines.d getContext() {
        kotlin.coroutines.d dVar = this._context;
        j.c(dVar);
        return dVar;
    }

    public final e8.c intercepted() {
        e8.c cVarC0 = this.intercepted;
        if (cVarC0 == null) {
            kotlin.coroutines.c cVar = (kotlin.coroutines.c) getContext().a(kotlin.coroutines.c.f14998b);
            if (cVar == null || (cVarC0 = cVar.c0(this)) == null) {
                cVarC0 = this;
            }
            this.intercepted = cVarC0;
        }
        return cVarC0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    protected void releaseIntercepted() {
        e8.c cVar = this.intercepted;
        if (cVar != null && cVar != this) {
            kotlin.coroutines.d.b bVarA = getContext().a(kotlin.coroutines.c.f14998b);
            j.c(bVarA);
            ((kotlin.coroutines.c) bVarA).E(cVar);
        }
        this.intercepted = b.f15005a;
    }

    public ContinuationImpl(e8.c cVar) {
        this(cVar, cVar != null ? cVar.getContext() : null);
    }
}
