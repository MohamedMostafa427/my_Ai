package com.facebook.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f8176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile CountDownLatch f8177b;

    public l0(final Callable callable) {
        kotlin.jvm.internal.k.f(callable, "callable");
        this.f8177b = new CountDownLatch(1);
        com.facebook.z.w().execute(new FutureTask(new Callable() { // from class: com.facebook.internal.k0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return l0.b(this.f8172a, callable);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void b(l0 this$0, Callable callable) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(callable, "$callable");
        try {
            this$0.f8176a = callable.call();
        } finally {
            CountDownLatch countDownLatch = this$0.f8177b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    private final void d() {
        CountDownLatch countDownLatch = this.f8177b;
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
        return this.f8176a;
    }
}
