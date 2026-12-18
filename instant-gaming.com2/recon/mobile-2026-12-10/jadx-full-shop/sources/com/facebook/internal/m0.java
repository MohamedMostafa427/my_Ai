package com.facebook.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f8192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile CountDownLatch f8193b;

    public m0(final Callable callable) {
        kotlin.jvm.internal.j.f(callable, "callable");
        this.f8193b = new CountDownLatch(1);
        com.facebook.z.w().execute(new FutureTask(new Callable() { // from class: com.facebook.internal.l0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return m0.b(this.f8188a, callable);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void b(m0 this$0, Callable callable) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        kotlin.jvm.internal.j.f(callable, "$callable");
        try {
            this$0.f8192a = callable.call();
        } finally {
            CountDownLatch countDownLatch = this$0.f8193b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    private final void d() {
        CountDownLatch countDownLatch = this.f8193b;
        if (countDownLatch == null) {
            return;
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
        }
    }

    public final Object c() {
        d();
        return this.f8192a;
    }
}
