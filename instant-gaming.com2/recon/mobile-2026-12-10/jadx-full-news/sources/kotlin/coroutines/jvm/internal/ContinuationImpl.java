package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        k.c(dVar);
        return dVar;
    }

    public final e8.c intercepted() {
        e8.c cVarC0 = this.intercepted;
        if (cVarC0 == null) {
            kotlin.coroutines.c cVar = (kotlin.coroutines.c) getContext().a(kotlin.coroutines.c.f14981b);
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
            kotlin.coroutines.d.b bVarA = getContext().a(kotlin.coroutines.c.f14981b);
            k.c(bVarA);
            ((kotlin.coroutines.c) bVarA).E(cVar);
        }
        this.intercepted = b.f14988a;
    }

    public ContinuationImpl(e8.c cVar) {
        this(cVar, cVar != null ? cVar.getContext() : null);
    }
}
