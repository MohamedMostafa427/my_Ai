package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class a extends n.a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ListenableFuture f11462a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Class f11463c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f11464e;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0138a extends a {
        C0138a(ListenableFuture listenableFuture, Class cls, i iVar) {
            super(listenableFuture, cls, iVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public ListenableFuture t(i iVar, Throwable th) {
            ListenableFuture listenableFutureApply = iVar.apply(th);
            com.google.common.base.j.l(listenableFutureApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", iVar);
            return listenableFutureApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public void u(ListenableFuture listenableFuture) {
            setFuture(listenableFuture);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b extends a {
        b(ListenableFuture listenableFuture, Class cls, com.google.common.base.c cVar) {
            super(listenableFuture, cls, cVar);
        }

        @Override // com.google.common.util.concurrent.a
        void u(Object obj) {
            set(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Object t(com.google.common.base.c cVar, Throwable th) {
            return cVar.apply(th);
        }
    }

    a(ListenableFuture listenableFuture, Class cls, Object obj) {
        this.f11462a = (ListenableFuture) com.google.common.base.j.j(listenableFuture);
        this.f11463c = (Class) com.google.common.base.j.j(cls);
        this.f11464e = com.google.common.base.j.j(obj);
    }

    static ListenableFuture r(ListenableFuture listenableFuture, Class cls, com.google.common.base.c cVar, Executor executor) {
        b bVar = new b(listenableFuture, cls, cVar);
        listenableFuture.addListener(bVar, a0.d(executor, bVar));
        return bVar;
    }

    static ListenableFuture s(ListenableFuture listenableFuture, Class cls, i iVar, Executor executor) {
        C0138a c0138a = new C0138a(listenableFuture, cls, iVar);
        listenableFuture.addListener(c0138a, a0.d(executor, c0138a));
        return c0138a;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void afterDone() {
        maybePropagateCancellationTo(this.f11462a);
        this.f11462a = null;
        this.f11463c = null;
        this.f11464e = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected String pendingToString() {
        String string;
        ListenableFuture listenableFuture = this.f11462a;
        Class cls = this.f11463c;
        Object obj = this.f11464e;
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
        if (cls == null || obj == null) {
            if (strPendingToString == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strPendingToString.length() != 0 ? strValueOf2.concat(strPendingToString) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(cls);
        String strValueOf4 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 29 + strValueOf3.length() + strValueOf4.length());
        sb2.append(string);
        sb2.append("exceptionType=[");
        sb2.append(strValueOf3);
        sb2.append("], fallback=[");
        sb2.append(strValueOf4);
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objD;
        ListenableFuture listenableFuture = this.f11462a;
        Class cls = this.f11463c;
        Object obj = this.f11464e;
        if (((obj == null) || ((listenableFuture == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.f11462a = null;
        try {
            th = listenableFuture instanceof o6.a ? o6.b.a((o6.a) listenableFuture) : null;
            objD = th == null ? t.d(listenableFuture) : null;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(listenableFuture.getClass());
                String strValueOf2 = String.valueOf(e10.getClass());
                StringBuilder sb = new StringBuilder(strValueOf.length() + 35 + strValueOf2.length());
                sb.append("Future type ");
                sb.append(strValueOf);
                sb.append(" threw ");
                sb.append(strValueOf2);
                sb.append(" without a cause");
                cause = new NullPointerException(sb.toString());
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            set(b0.a(objD));
            return;
        }
        if (!d0.a(th, cls)) {
            setFuture(listenableFuture);
            return;
        }
        try {
            Object objT = t(obj, th);
            this.f11463c = null;
            this.f11464e = null;
            u(objT);
        } catch (Throwable th2) {
            try {
                setException(th2);
            } finally {
                this.f11463c = null;
                this.f11464e = null;
            }
        }
    }

    abstract Object t(Object obj, Throwable th);

    abstract void u(Object obj);
}
