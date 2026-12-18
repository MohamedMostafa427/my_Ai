package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f3922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f3923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f3924c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o f3925a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Lifecycle.Event f3926c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3927e;

        public a(o registry, Lifecycle.Event event) {
            kotlin.jvm.internal.k.f(registry, "registry");
            kotlin.jvm.internal.k.f(event, "event");
            this.f3925a = registry;
            this.f3926c = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3927e) {
                return;
            }
            this.f3925a.h(this.f3926c);
            this.f3927e = true;
        }
    }

    public m0(n provider) {
        kotlin.jvm.internal.k.f(provider, "provider");
        this.f3922a = new o(provider);
        this.f3923b = new Handler();
    }

    private final void f(Lifecycle.Event event) {
        a aVar = this.f3924c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.f3922a, event);
        this.f3924c = aVar2;
        Handler handler = this.f3923b;
        kotlin.jvm.internal.k.c(aVar2);
        handler.postAtFrontOfQueue(aVar2);
    }

    public Lifecycle a() {
        return this.f3922a;
    }

    public void b() {
        f(Lifecycle.Event.ON_START);
    }

    public void c() {
        f(Lifecycle.Event.ON_CREATE);
    }

    public void d() {
        f(Lifecycle.Event.ON_STOP);
        f(Lifecycle.Event.ON_DESTROY);
    }

    public void e() {
        f(Lifecycle.Event.ON_START);
    }
}
