package androidx.concurrent.futures;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.q0;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class SuspendToFutureAdapter$launchFuture$1$1 extends FunctionReferenceImpl implements l {
    SuspendToFutureAdapter$launchFuture$1$1(Object obj) {
        super(1, obj, q0.class, "await", "await(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // m8.l
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Object invoke(e8.c cVar) {
        return ((q0) this.receiver).F(cVar);
    }
}
