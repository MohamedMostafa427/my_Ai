package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class AggregateFuture extends g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Logger f11422l = Logger.getLogger(AggregateFuture.class.getName());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImmutableCollection f11423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f11424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f11425k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    enum ReleaseResourcesReason {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    AggregateFuture(ImmutableCollection immutableCollection, boolean z10, boolean z11) {
        super(immutableCollection.size());
        this.f11423i = (ImmutableCollection) com.google.common.base.j.j(immutableCollection);
        this.f11424j = z10;
        this.f11425k = z11;
    }

    private void B(Throwable th) {
        com.google.common.base.j.j(th);
        if (this.f11424j && !setException(th) && w(t(), th)) {
            D(th);
        } else if (th instanceof Error) {
            D(th);
        }
    }

    private static void D(Throwable th) {
        f11422l.log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
    }

    private void E(ImmutableCollection immutableCollection) {
        if (immutableCollection != null) {
            com.google.common.collect.q it = immutableCollection.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Future future = (Future) it.next();
                if (!future.isCancelled()) {
                    y(i10, future);
                }
                i10++;
            }
        }
        r();
        A();
        F(ReleaseResourcesReason.ALL_INPUT_FUTURES_PROCESSED);
    }

    public static /* synthetic */ void v(AggregateFuture aggregateFuture, ListenableFuture listenableFuture, int i10) {
        aggregateFuture.getClass();
        try {
            if (listenableFuture.isCancelled()) {
                aggregateFuture.f11423i = null;
                aggregateFuture.cancel(false);
            } else {
                aggregateFuture.y(i10, listenableFuture);
            }
        } finally {
            aggregateFuture.z(null);
        }
    }

    private static boolean w(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    private void y(int i10, Future future) {
        try {
            x(i10, t.d(future));
        } catch (ExecutionException e10) {
            B(e10.getCause());
        } catch (Throwable th) {
            B(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(ImmutableCollection immutableCollection) {
        int iS = s();
        com.google.common.base.j.q(iS >= 0, "Less than 0 remaining futures");
        if (iS == 0) {
            E(immutableCollection);
        }
    }

    abstract void A();

    final void C() {
        Objects.requireNonNull(this.f11423i);
        if (this.f11423i.isEmpty()) {
            A();
            return;
        }
        if (!this.f11424j) {
            final ImmutableCollection immutableCollection = this.f11425k ? this.f11423i : null;
            Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f11476a.z(immutableCollection);
                }
            };
            com.google.common.collect.q it = this.f11423i.iterator();
            while (it.hasNext()) {
                ((ListenableFuture) it.next()).addListener(runnable, a0.a());
            }
            return;
        }
        com.google.common.collect.q it2 = this.f11423i.iterator();
        final int i10 = 0;
        while (it2.hasNext()) {
            final ListenableFuture listenableFuture = (ListenableFuture) it2.next();
            listenableFuture.addListener(new Runnable() { // from class: com.google.common.util.concurrent.e
                @Override // java.lang.Runnable
                public final void run() {
                    AggregateFuture.v(this.f11473a, listenableFuture, i10);
                }
            }, a0.a());
            i10++;
        }
    }

    void F(ReleaseResourcesReason releaseResourcesReason) {
        com.google.common.base.j.j(releaseResourcesReason);
        this.f11423i = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void afterDone() {
        super.afterDone();
        ImmutableCollection immutableCollection = this.f11423i;
        F(ReleaseResourcesReason.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (immutableCollection != null)) {
            boolean zWasInterrupted = wasInterrupted();
            com.google.common.collect.q it = immutableCollection.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zWasInterrupted);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final String pendingToString() {
        ImmutableCollection immutableCollection = this.f11423i;
        if (immutableCollection == null) {
            return super.pendingToString();
        }
        String strValueOf = String.valueOf(immutableCollection);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 8);
        sb.append("futures=");
        sb.append(strValueOf);
        return sb.toString();
    }

    @Override // com.google.common.util.concurrent.g
    final void q(Set set) {
        com.google.common.base.j.j(set);
        if (isCancelled()) {
            return;
        }
        Throwable thTryInternalFastPathGetFailure = tryInternalFastPathGetFailure();
        Objects.requireNonNull(thTryInternalFastPathGetFailure);
        w(set, thTryInternalFastPathGetFailure);
    }

    abstract void x(int i10, Object obj);
}
