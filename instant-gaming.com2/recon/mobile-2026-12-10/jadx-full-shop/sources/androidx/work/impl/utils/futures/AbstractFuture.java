package androidx.work.impl.utils.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFuture implements ListenableFuture {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final boolean f5791h = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Logger f5792i = Logger.getLogger(AbstractFuture.class.getName());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final b f5793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f5794k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f5795a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile d f5796c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile g f5797e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class Failure {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Failure f5798b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.work.impl.utils.futures.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f5799a;

        Failure(Throwable th) {
            this.f5799a = (Throwable) AbstractFuture.d(th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(AbstractFuture abstractFuture, d dVar, d dVar2);

        abstract boolean b(AbstractFuture abstractFuture, Object obj, Object obj2);

        abstract boolean c(AbstractFuture abstractFuture, g gVar, g gVar2);

        abstract void d(g gVar, g gVar2);

        abstract void e(g gVar, Thread thread);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f5800c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f5801d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f5802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f5803b;

        static {
            if (AbstractFuture.f5791h) {
                f5801d = null;
                f5800c = null;
            } else {
                f5801d = new c(false, null);
                f5800c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f5802a = z10;
            this.f5803b = th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final d f5804d = new d(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f5805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f5806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        d f5807c;

        d(Runnable runnable, Executor executor) {
            this.f5805a = runnable;
            this.f5806b = executor;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class e extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5811d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5812e;

        e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f5808a = atomicReferenceFieldUpdater;
            this.f5809b = atomicReferenceFieldUpdater2;
            this.f5810c = atomicReferenceFieldUpdater3;
            this.f5811d = atomicReferenceFieldUpdater4;
            this.f5812e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean a(AbstractFuture abstractFuture, d dVar, d dVar2) {
            return androidx.concurrent.futures.a.a(this.f5811d, abstractFuture, dVar, dVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return androidx.concurrent.futures.a.a(this.f5812e, abstractFuture, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean c(AbstractFuture abstractFuture, g gVar, g gVar2) {
            return androidx.concurrent.futures.a.a(this.f5810c, abstractFuture, gVar, gVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        void d(g gVar, g gVar2) {
            this.f5809b.lazySet(gVar, gVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        void e(g gVar, Thread thread) {
            this.f5808a.lazySet(gVar, thread);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class f extends b {
        f() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean a(AbstractFuture abstractFuture, d dVar, d dVar2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f5796c != dVar) {
                        return false;
                    }
                    abstractFuture.f5796c = dVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f5795a != obj) {
                        return false;
                    }
                    abstractFuture.f5795a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean c(AbstractFuture abstractFuture, g gVar, g gVar2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f5797e != gVar) {
                        return false;
                    }
                    abstractFuture.f5797e = gVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        void d(g gVar, g gVar2) {
            gVar.f5815b = gVar2;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        void e(g gVar, Thread thread) {
            gVar.f5814a = thread;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final g f5813c = new g(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f5814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile g f5815b;

        g(boolean z10) {
        }

        void a(g gVar) {
            AbstractFuture.f5793j.d(this, gVar);
        }

        void b() {
            Thread thread = this.f5814a;
            if (thread != null) {
                this.f5814a = null;
                LockSupport.unpark(thread);
            }
        }

        g() {
            AbstractFuture.f5793j.e(this, Thread.currentThread());
        }
    }

    static {
        b fVar;
        try {
            fVar = new e(AtomicReferenceFieldUpdater.newUpdater(g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g.class, g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, g.class, "e"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, d.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            fVar = new f();
        }
        f5793j = fVar;
        if (th != null) {
            f5792i.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f5794k = new Object();
    }

    protected AbstractFuture() {
    }

    private void a(StringBuilder sb) {
        try {
            Object objI = i(this);
            sb.append("SUCCESS, result=[");
            sb.append(p(objI));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e10.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb.append("FAILURE, cause=[");
            sb.append(e11.getCause());
            sb.append("]");
        }
    }

    private static CancellationException c(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static Object d(Object obj) {
        obj.getClass();
        return obj;
    }

    private d e(d dVar) {
        d dVar2;
        do {
            dVar2 = this.f5796c;
        } while (!f5793j.a(this, dVar2, d.f5804d));
        d dVar3 = dVar;
        d dVar4 = dVar2;
        while (dVar4 != null) {
            d dVar5 = dVar4.f5807c;
            dVar4.f5807c = dVar3;
            dVar3 = dVar4;
            dVar4 = dVar5;
        }
        return dVar3;
    }

    static void f(AbstractFuture abstractFuture) {
        abstractFuture.l();
        abstractFuture.b();
        d dVarE = abstractFuture.e(null);
        while (dVarE != null) {
            d dVar = dVarE.f5807c;
            g(dVarE.f5805a, dVarE.f5806b);
            dVarE = dVar;
        }
    }

    private static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f5792i.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private Object h(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw c("Task was cancelled.", ((c) obj).f5803b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f5799a);
        }
        if (obj == f5794k) {
            return null;
        }
        return obj;
    }

    private static Object i(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void l() {
        g gVar;
        do {
            gVar = this.f5797e;
        } while (!f5793j.c(this, gVar, g.f5813c));
        while (gVar != null) {
            gVar.b();
            gVar = gVar.f5815b;
        }
    }

    private void m(g gVar) {
        gVar.f5814a = null;
        while (true) {
            g gVar2 = this.f5797e;
            if (gVar2 == g.f5813c) {
                return;
            }
            g gVar3 = null;
            while (gVar2 != null) {
                g gVar4 = gVar2.f5815b;
                if (gVar2.f5814a != null) {
                    gVar3 = gVar2;
                } else if (gVar3 != null) {
                    gVar3.f5815b = gVar4;
                    if (gVar3.f5814a == null) {
                    }
                } else if (!f5793j.c(this, gVar2, gVar4)) {
                }
                gVar2 = gVar4;
            }
            return;
        }
    }

    private String p(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        d(runnable);
        d(executor);
        d dVar = this.f5796c;
        if (dVar != d.f5804d) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.f5807c = dVar;
                if (f5793j.a(this, dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.f5796c;
                }
            } while (dVar != d.f5804d);
        }
        g(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f5795a;
        if (obj == null) {
            if (f5791h) {
                cVar = new c(z10, new CancellationException("Future.cancel() was called."));
            } else {
                cVar = z10 ? c.f5800c : c.f5801d;
            }
            if (f5793j.b(this, obj, cVar)) {
                if (z10) {
                    j();
                }
                f(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f5795a;
        if (obj != null) {
            return h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            g gVar = this.f5797e;
            if (gVar != g.f5813c) {
                g gVar2 = new g();
                while (true) {
                    gVar2.a(gVar);
                    if (f5793j.c(this, gVar, gVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m(gVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f5795a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m(gVar2);
                        break;
                    }
                    gVar = this.f5797e;
                    if (gVar == g.f5813c) {
                    }
                }
            }
            return h(this.f5795a);
        }
        while (nanos > 0) {
            Object obj3 = this.f5795a;
            if (obj3 != null) {
                return h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5795a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f5795a != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String k() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean n(Object obj) {
        if (obj == null) {
            obj = f5794k;
        }
        if (!f5793j.b(this, null, obj)) {
            return false;
        }
        f(this);
        return true;
    }

    protected boolean o(Throwable th) {
        if (!f5793j.b(this, null, new Failure((Throwable) d(th)))) {
            return false;
        }
        f(this);
        return true;
    }

    public String toString() {
        String strK;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strK = k();
            } catch (RuntimeException e10) {
                strK = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strK != null && !strK.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strK);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    protected void b() {
    }

    protected void j() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f5795a;
            if (obj2 != null) {
                return h(obj2);
            }
            g gVar = this.f5797e;
            if (gVar != g.f5813c) {
                g gVar2 = new g();
                do {
                    gVar2.a(gVar);
                    if (f5793j.c(this, gVar, gVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f5795a;
                            } else {
                                m(gVar2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return h(obj);
                    }
                    gVar = this.f5797e;
                } while (gVar != g.f5813c);
            }
            return h(this.f5795a);
        }
        throw new InterruptedException();
    }
}
