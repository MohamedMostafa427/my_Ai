package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class CallbackToFutureAdapter {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class FutureGarbageCollectedException extends Throwable {
        FutureGarbageCollectedException(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c f1422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.concurrent.futures.b f1423c = androidx.concurrent.futures.b.k();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1424d;

        a() {
        }

        private void e() {
            this.f1421a = null;
            this.f1422b = null;
            this.f1423c = null;
        }

        public void a(Runnable runnable, Executor executor) {
            androidx.concurrent.futures.b bVar = this.f1423c;
            if (bVar != null) {
                bVar.addListener(runnable, executor);
            }
        }

        void b() {
            this.f1421a = null;
            this.f1422b = null;
            this.f1423c.set(null);
        }

        public boolean c(Object obj) {
            this.f1424d = true;
            c cVar = this.f1422b;
            boolean z10 = cVar != null && cVar.b(obj);
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean d() {
            this.f1424d = true;
            c cVar = this.f1422b;
            boolean z10 = cVar != null && cVar.a(true);
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean f(Throwable th) {
            this.f1424d = true;
            c cVar = this.f1422b;
            boolean z10 = cVar != null && cVar.c(th);
            if (z10) {
                e();
            }
            return z10;
        }

        protected void finalize() {
            androidx.concurrent.futures.b bVar;
            c cVar = this.f1422b;
            if (cVar != null && !cVar.isDone()) {
                cVar.c(new FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f1421a));
            }
            if (this.f1424d || (bVar = this.f1423c) == null) {
                return;
            }
            bVar.set(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        Object a(a aVar);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c implements ListenableFuture {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference f1425a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AbstractResolvableFuture f1426c = new a();

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a extends AbstractResolvableFuture {
            a() {
            }

            @Override // androidx.concurrent.futures.AbstractResolvableFuture
            protected String pendingToString() {
                a aVar = (a) c.this.f1425a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f1421a + "]";
            }
        }

        c(a aVar) {
            this.f1425a = new WeakReference(aVar);
        }

        boolean a(boolean z10) {
            return this.f1426c.cancel(z10);
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public void addListener(Runnable runnable, Executor executor) {
            this.f1426c.addListener(runnable, executor);
        }

        boolean b(Object obj) {
            return this.f1426c.set(obj);
        }

        boolean c(Throwable th) {
            return this.f1426c.setException(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            a aVar = (a) this.f1425a.get();
            boolean zCancel = this.f1426c.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.b();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f1426c.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f1426c.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f1426c.isDone();
        }

        public String toString() {
            return this.f1426c.toString();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j10, TimeUnit timeUnit) {
            return this.f1426c.get(j10, timeUnit);
        }
    }

    public static ListenableFuture a(b bVar) {
        a aVar = new a();
        c cVar = new c(aVar);
        aVar.f1422b = cVar;
        aVar.f1421a = bVar.getClass();
        try {
            Object objA = bVar.a(aVar);
            if (objA == null) {
                return cVar;
            }
            aVar.f1421a = objA;
            return cVar;
        } catch (Exception e10) {
            cVar.c(e10);
            return cVar;
        }
    }
}
