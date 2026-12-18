package com.google.common.util.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class d extends n.a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ListenableFuture f11457a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object f11458c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a extends d {
        a(ListenableFuture listenableFuture, i iVar) {
            super(listenableFuture, iVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.d
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public ListenableFuture t(i iVar, Object obj) {
            ListenableFuture listenableFutureApply = iVar.apply(obj);
            com.google.common.base.j.l(listenableFutureApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", iVar);
            return listenableFutureApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.d
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public void u(ListenableFuture listenableFuture) {
            setFuture(listenableFuture);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b extends d {
        b(ListenableFuture listenableFuture, com.google.common.base.c cVar) {
            super(listenableFuture, cVar);
        }

        @Override // com.google.common.util.concurrent.d
        void u(Object obj) {
            set(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.d
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Object t(com.google.common.base.c cVar, Object obj) {
            return cVar.apply(obj);
        }
    }

    d(ListenableFuture listenableFuture, Object obj) {
        this.f11457a = (ListenableFuture) com.google.common.base.j.j(listenableFuture);
        this.f11458c = com.google.common.base.j.j(obj);
    }

    static ListenableFuture r(ListenableFuture listenableFuture, com.google.common.base.c cVar, Executor executor) {
        com.google.common.base.j.j(cVar);
        b bVar = new b(listenableFuture, cVar);
        listenableFuture.addListener(bVar, a0.d(executor, bVar));
        return bVar;
    }

    static ListenableFuture s(ListenableFuture listenableFuture, i iVar, Executor executor) {
        com.google.common.base.j.j(executor);
        a aVar = new a(listenableFuture, iVar);
        listenableFuture.addListener(aVar, a0.d(executor, aVar));
        return aVar;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void afterDone() {
        maybePropagateCancellationTo(this.f11457a);
        this.f11457a = null;
        this.f11458c = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected String pendingToString() {
        String string;
        ListenableFuture listenableFuture = this.f11457a;
        Object obj = this.f11458c;
        String strPendingToString = super.pendingToString();
        if (listenableFuture != null) {
            String strValueOf = String.valueOf(listenableFuture);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 16);
            sb.append("inputFuture=[");
            sb.append(strValueOf);
            sb.append("], ");
            string = sb.toString();
        } else {
            string = "";
        }
        if (obj == null) {
            if (strPendingToString == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strPendingToString.length() != 0 ? strValueOf2.concat(strPendingToString) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 11 + strValueOf3.length());
        sb2.append(string);
        sb2.append("function=[");
        sb2.append(strValueOf3);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.f11457a;
        Object obj = this.f11458c;
        if ((isCancelled() | (listenableFuture == null)) || (obj == null)) {
            return;
        }
        this.f11457a = null;
        if (listenableFuture.isCancelled()) {
            setFuture(listenableFuture);
            return;
        }
        try {
            try {
                Object objT = t(obj, t.d(listenableFuture));
                this.f11458c = null;
                u(objT);
            } catch (Throwable th) {
                try {
                    setException(th);
                } finally {
                    this.f11458c = null;
                }
            }
        } catch (Error e10) {
            setException(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e11) {
            setException(e11);
        } catch (ExecutionException e12) {
            setException(e12.getCause());
        }
    }

    abstract Object t(Object obj, Object obj2);

    abstract void u(Object obj);
}
