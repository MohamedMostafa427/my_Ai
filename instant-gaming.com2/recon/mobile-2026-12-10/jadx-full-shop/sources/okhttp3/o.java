package okhttp3;

import com.google.android.gms.common.api.Api;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f16383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExecutorService f16384d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16381a = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16382b = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque f16385e = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f16386f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f16387g = new ArrayDeque();

    private final okhttp3.internal.connection.e.a d(String str) {
        for (okhttp3.internal.connection.e.a aVar : this.f16386f) {
            if (kotlin.jvm.internal.j.a(aVar.d(), str)) {
                return aVar;
            }
        }
        for (okhttp3.internal.connection.e.a aVar2 : this.f16385e) {
            if (kotlin.jvm.internal.j.a(aVar2.d(), str)) {
                return aVar2;
            }
        }
        return null;
    }

    private final void e(Deque deque, Object obj) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f16383c;
            z7.m mVar = z7.m.f18844a;
        }
        if (h() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private final boolean h() {
        int i10;
        boolean z10;
        if (l9.d.f15546h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f16385e.iterator();
                kotlin.jvm.internal.j.e(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    okhttp3.internal.connection.e.a asyncCall = (okhttp3.internal.connection.e.a) it.next();
                    if (this.f16386f.size() >= this.f16381a) {
                        break;
                    }
                    if (asyncCall.c().get() < this.f16382b) {
                        it.remove();
                        asyncCall.c().incrementAndGet();
                        kotlin.jvm.internal.j.e(asyncCall, "asyncCall");
                        arrayList.add(asyncCall);
                        this.f16386f.add(asyncCall);
                    }
                }
                z10 = i() > 0;
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (i10 = 0; i10 < size; i10++) {
            ((okhttp3.internal.connection.e.a) arrayList.get(i10)).a(c());
        }
        return z10;
    }

    public final void a(okhttp3.internal.connection.e.a call) {
        okhttp3.internal.connection.e.a aVarD;
        kotlin.jvm.internal.j.f(call, "call");
        synchronized (this) {
            try {
                this.f16385e.add(call);
                if (!call.b().p() && (aVarD = d(call.d())) != null) {
                    call.e(aVarD);
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
        h();
    }

    public final synchronized void b(okhttp3.internal.connection.e call) {
        kotlin.jvm.internal.j.f(call, "call");
        this.f16387g.add(call);
    }

    public final synchronized ExecutorService c() {
        ExecutorService executorService;
        try {
            if (this.f16384d == null) {
                this.f16384d = new ThreadPoolExecutor(0, Api.BaseClientBuilder.API_PRIORITY_OTHER, 60L, TimeUnit.SECONDS, new SynchronousQueue(), l9.d.M(l9.d.f15547i + " Dispatcher", false));
            }
            executorService = this.f16384d;
            kotlin.jvm.internal.j.c(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    public final void f(okhttp3.internal.connection.e.a call) {
        kotlin.jvm.internal.j.f(call, "call");
        call.c().decrementAndGet();
        e(this.f16386f, call);
    }

    public final void g(okhttp3.internal.connection.e call) {
        kotlin.jvm.internal.j.f(call, "call");
        e(this.f16387g, call);
    }

    public final synchronized int i() {
        return this.f16386f.size() + this.f16387g.size();
    }
}
