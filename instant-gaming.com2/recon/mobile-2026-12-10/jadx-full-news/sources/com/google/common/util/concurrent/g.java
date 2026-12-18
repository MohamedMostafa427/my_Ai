package com.google.common.util.concurrent;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class g extends AbstractFuture.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f11464e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Logger f11465h = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set f11466a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f11467c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static abstract class b {
        private b() {
        }

        abstract void a(g gVar, Set set, Set set2);

        abstract int b(g gVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f11468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicIntegerFieldUpdater f11469b;

        c(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
            super();
            this.f11468a = atomicReferenceFieldUpdater;
            this.f11469b = atomicIntegerFieldUpdater;
        }

        @Override // com.google.common.util.concurrent.g.b
        void a(g gVar, Set set, Set set2) {
            androidx.concurrent.futures.a.a(this.f11468a, gVar, set, set2);
        }

        @Override // com.google.common.util.concurrent.g.b
        int b(g gVar) {
            return this.f11469b.decrementAndGet(gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class d extends b {
        private d() {
            super();
        }

        @Override // com.google.common.util.concurrent.g.b
        void a(g gVar, Set set, Set set2) {
            synchronized (gVar) {
                try {
                    if (gVar.f11466a == set) {
                        gVar.f11466a = set2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.g.b
        int b(g gVar) {
            int iP;
            synchronized (gVar) {
                iP = g.p(gVar);
            }
            return iP;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        b dVar;
        Throwable th = null;
        Object[] objArr = 0;
        try {
            dVar = new c(AtomicReferenceFieldUpdater.newUpdater(g.class, Set.class, "a"), AtomicIntegerFieldUpdater.newUpdater(g.class, "c"));
        } catch (Throwable th2) {
            dVar = new d();
            th = th2;
        }
        f11464e = dVar;
        if (th != null) {
            f11465h.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    g(int i10) {
        this.f11467c = i10;
    }

    static /* synthetic */ int p(g gVar) {
        int i10 = gVar.f11467c - 1;
        gVar.f11467c = i10;
        return i10;
    }

    abstract void q(Set set);

    final void r() {
        this.f11466a = null;
    }

    final int s() {
        return f11464e.b(this);
    }

    final Set t() {
        Set set = this.f11466a;
        if (set != null) {
            return set;
        }
        Set setC = com.google.common.collect.m.c();
        q(setC);
        f11464e.a(this, null, setC);
        Set set2 = this.f11466a;
        Objects.requireNonNull(set2);
        return set2;
    }
}
