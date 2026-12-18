package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.g;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.y0;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class SuspendToFutureAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SuspendToFutureAdapter f1435a = new SuspendToFutureAdapter();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f1436b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h0 f1437c = y0.d();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a implements ListenableFuture, e8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q0 f1438a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.concurrent.futures.b f1439c = androidx.concurrent.futures.b.k();

        public a(q0 q0Var) {
            this.f1438a = q0Var;
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public void addListener(Runnable runnable, Executor executor) {
            this.f1439c.addListener(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            boolean zCancel = this.f1439c.cancel(z10);
            if (zCancel) {
                u1.a.a(this.f1438a, null, 1, null);
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f1439c.get();
        }

        @Override // e8.c
        public d getContext() {
            return SuspendToFutureAdapter.f1437c;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f1439c.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f1439c.isDone();
        }

        @Override // e8.c
        public void resumeWith(Object obj) {
            Throwable thD = Result.d(obj);
            if (thD == null) {
                this.f1439c.set(obj);
            } else if (thD instanceof CancellationException) {
                this.f1439c.cancel(false);
            } else {
                this.f1439c.setException(thD);
            }
        }

        @Override // java.util.concurrent.Future
        public Object get(long j10, TimeUnit timeUnit) {
            return this.f1439c.get(j10, timeUnit);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f1440a = y0.c();

        b() {
        }

        @Override // kotlinx.coroutines.l0
        public d q() {
            return this.f1440a;
        }
    }

    private SuspendToFutureAdapter() {
    }

    public static /* synthetic */ ListenableFuture c(SuspendToFutureAdapter suspendToFutureAdapter, d dVar, boolean z10, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = EmptyCoroutineContext.f14977a;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return suspendToFutureAdapter.b(dVar, z10, pVar);
    }

    public final ListenableFuture b(d dVar, boolean z10, p pVar) {
        q0 q0VarA = g.a(f1436b, dVar, z10 ? CoroutineStart.UNDISPATCHED : CoroutineStart.DEFAULT, pVar);
        a aVar = new a(q0VarA);
        e8.c cVarA = e8.d.a(new SuspendToFutureAdapter$launchFuture$1$1(q0VarA), aVar);
        Result.a aVar2 = Result.f14927a;
        cVarA.resumeWith(Result.b(m.f18828a));
        return aVar;
    }
}
