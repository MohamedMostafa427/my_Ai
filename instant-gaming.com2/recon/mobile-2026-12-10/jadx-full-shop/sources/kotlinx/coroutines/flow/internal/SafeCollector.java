package kotlinx.coroutines.flow.internal;

import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.w1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class SafeCollector<T> extends ContinuationImpl implements kotlinx.coroutines.flow.c, kotlin.coroutines.jvm.internal.c {
    public final kotlin.coroutines.d collectContext;
    public final int collectContextSize;
    public final kotlinx.coroutines.flow.c collector;
    private e8.c completion_;
    private kotlin.coroutines.d lastEmissionContext;

    public SafeCollector(kotlinx.coroutines.flow.c cVar, kotlin.coroutines.d dVar) {
        super(k.f15239a, EmptyCoroutineContext.f14994a);
        this.collector = cVar;
        this.collectContext = dVar;
        this.collectContextSize = ((Number) dVar.j0(0, new m8.p() { // from class: kotlinx.coroutines.flow.internal.n
            @Override // m8.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(SafeCollector.h(((Integer) obj).intValue(), (kotlin.coroutines.d.b) obj2));
            }
        })).intValue();
    }

    private final void d(kotlin.coroutines.d dVar, kotlin.coroutines.d dVar2, Object obj) {
        if (dVar2 instanceof f) {
            k((f) dVar2, obj);
        }
        p.b(this, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(int i10, kotlin.coroutines.d.b bVar) {
        return i10 + 1;
    }

    private final Object i(e8.c cVar, Object obj) {
        kotlin.coroutines.d context = cVar.getContext();
        w1.e(context);
        kotlin.coroutines.d dVar = this.lastEmissionContext;
        if (dVar != context) {
            d(context, dVar, obj);
            this.lastEmissionContext = context;
        }
        this.completion_ = cVar;
        m8.q qVar = SafeCollectorKt.f15228a;
        kotlinx.coroutines.flow.c cVar2 = this.collector;
        kotlin.jvm.internal.j.d(cVar2, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        kotlin.jvm.internal.j.d(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = qVar.invoke(cVar2, obj, this);
        if (!kotlin.jvm.internal.j.a(objInvoke, kotlin.coroutines.intrinsics.a.f())) {
            this.completion_ = null;
        }
        return objInvoke;
    }

    private final void k(f fVar, Object obj) {
        throw new IllegalStateException(kotlin.text.f.n("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + fVar.f15238c + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // kotlinx.coroutines.flow.c
    public Object emit(Object obj, e8.c cVar) {
        try {
            Object objI = i(cVar, obj);
            if (objI == kotlin.coroutines.intrinsics.a.f()) {
                kotlin.coroutines.jvm.internal.f.c(cVar);
            }
            return objI == kotlin.coroutines.intrinsics.a.f() ? objI : z7.m.f18844a;
        } catch (Throwable th) {
            this.lastEmissionContext = new f(th, cVar.getContext());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.jvm.internal.c
    public kotlin.coroutines.jvm.internal.c getCallerFrame() {
        e8.c cVar = this.completion_;
        if (cVar instanceof kotlin.coroutines.jvm.internal.c) {
            return (kotlin.coroutines.jvm.internal.c) cVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, e8.c
    public kotlin.coroutines.d getContext() {
        kotlin.coroutines.d dVar = this.lastEmissionContext;
        return dVar == null ? EmptyCoroutineContext.f14994a : dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    protected Object invokeSuspend(Object obj) {
        Throwable thD = Result.d(obj);
        if (thD != null) {
            this.lastEmissionContext = new f(thD, getContext());
        }
        e8.c cVar = this.completion_;
        if (cVar != null) {
            cVar.resumeWith(obj);
        }
        return kotlin.coroutines.intrinsics.a.f();
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
