package androidx.concurrent.futures;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.q0;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
