package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f3917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f3918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f3919c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o f3920a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Lifecycle.Event f3921c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3922e;

        public a(o registry, Lifecycle.Event event) {
            kotlin.jvm.internal.j.f(registry, "registry");
            kotlin.jvm.internal.j.f(event, "event");
            this.f3920a = registry;
            this.f3921c = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3922e) {
                return;
            }
            this.f3920a.h(this.f3921c);
            this.f3922e = true;
        }
    }

    public m0(n provider) {
        kotlin.jvm.internal.j.f(provider, "provider");
        this.f3917a = new o(provider);
        this.f3918b = new Handler();
    }

    private final void f(Lifecycle.Event event) {
        a aVar = this.f3919c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.f3917a, event);
        this.f3919c = aVar2;
        Handler handler = this.f3918b;
        kotlin.jvm.internal.j.c(aVar2);
        handler.postAtFrontOfQueue(aVar2);
    }

    public Lifecycle a() {
        return this.f3917a;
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
