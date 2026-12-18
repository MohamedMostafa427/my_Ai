package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t extends v {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future f11492a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final r f11493c;

        a(Future future, r rVar) {
            this.f11492a = future;
            this.f11493c = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Object obj = this.f11492a;
            if ((obj instanceof o6.a) && (thA = o6.b.a((o6.a) obj)) != null) {
                this.f11493c.onFailure(thA);
                return;
            }
            try {
                this.f11493c.onSuccess(t.d(this.f11492a));
            } catch (Error e10) {
                e = e10;
                this.f11493c.onFailure(e);
            } catch (RuntimeException e11) {
                e = e11;
                this.f11493c.onFailure(e);
            } catch (ExecutionException e12) {
                this.f11493c.onFailure(e12.getCause());
            }
        }

        public String toString() {
            return com.google.common.base.e.a(this).c(this.f11493c).toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f11494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImmutableList f11495b;

        /* synthetic */ b(boolean z10, ImmutableList immutableList, s sVar) {
            this(z10, immutableList);
        }

        public ListenableFuture a(Callable callable, Executor executor) {
            return new CombinedFuture(this.f11495b, this.f11494a, executor, callable);
        }

        public ListenableFuture b(h hVar, Executor executor) {
            return new CombinedFuture(this.f11495b, this.f11494a, executor, hVar);
        }

        private b(boolean z10, ImmutableList immutableList) {
            this.f11494a = z10;
            this.f11495b = immutableList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c extends AbstractFuture.i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ListenableFuture f11496a;

        c(ListenableFuture listenableFuture) {
            this.f11496a = listenableFuture;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        protected void afterDone() {
            this.f11496a = null;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        protected String pendingToString() {
            ListenableFuture listenableFuture = this.f11496a;
            if (listenableFuture == null) {
                return null;
            }
            String strValueOf = String.valueOf(listenableFuture);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 11);
            sb.append("delegate=[");
            sb.append(strValueOf);
            sb.append("]");
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            ListenableFuture listenableFuture = this.f11496a;
            if (listenableFuture != null) {
                setFuture(listenableFuture);
            }
        }
    }

    public static void a(ListenableFuture listenableFuture, r rVar, Executor executor) {
        com.google.common.base.j.j(rVar);
        listenableFuture.addListener(new a(listenableFuture, rVar), executor);
    }

    public static ListenableFuture b(ListenableFuture listenableFuture, Class cls, com.google.common.base.c cVar, Executor executor) {
        return com.google.common.util.concurrent.a.r(listenableFuture, cls, cVar, executor);
    }

    public static ListenableFuture c(ListenableFuture listenableFuture, Class cls, i iVar, Executor executor) {
        return com.google.common.util.concurrent.a.s(listenableFuture, cls, iVar, executor);
    }

    public static Object d(Future future) {
        com.google.common.base.j.s(future.isDone(), "Future was expected to be done: %s", future);
        return f0.a(future);
    }

    public static ListenableFuture e() {
        w.a aVar = w.a.f11500a;
        return aVar != null ? aVar : new w.a();
    }

    public static ListenableFuture f(Throwable th) {
        com.google.common.base.j.j(th);
        return new w.b(th);
    }

    public static ListenableFuture g(Object obj) {
        return obj == null ? w.f11497c : new w(obj);
    }

    public static ListenableFuture h() {
        return w.f11497c;
    }

    public static ListenableFuture i(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        c cVar = new c(listenableFuture);
        listenableFuture.addListener(cVar, a0.a());
        return cVar;
    }

    public static ListenableFuture j(Callable callable, Executor executor) {
        TrustedListenableFutureTask trustedListenableFutureTaskT = TrustedListenableFutureTask.t(callable);
        executor.execute(trustedListenableFutureTaskT);
        return trustedListenableFutureTaskT;
    }

    public static ListenableFuture k(h hVar, Executor executor) {
        TrustedListenableFutureTask trustedListenableFutureTaskR = TrustedListenableFutureTask.r(hVar);
        executor.execute(trustedListenableFutureTaskR);
        return trustedListenableFutureTaskR;
    }

    public static ListenableFuture l(ListenableFuture listenableFuture, com.google.common.base.c cVar, Executor executor) {
        return d.r(listenableFuture, cVar, executor);
    }

    public static ListenableFuture m(ListenableFuture listenableFuture, i iVar, Executor executor) {
        return d.s(listenableFuture, iVar, executor);
    }

    public static b n(Iterable iterable) {
        return new b(false, ImmutableList.s(iterable), null);
    }

    public static b o(Iterable iterable) {
        return new b(true, ImmutableList.s(iterable), null);
    }
}
