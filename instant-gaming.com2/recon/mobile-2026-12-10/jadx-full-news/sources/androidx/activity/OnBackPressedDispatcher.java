package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.a f422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.collections.d f423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e0 f424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OnBackInvokedCallback f425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OnBackInvokedDispatcher f426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f428h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f429a = new a();

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(m8.a aVar) {
            aVar.invoke();
        }

        public final OnBackInvokedCallback b(final m8.a onBackInvoked) {
            kotlin.jvm.internal.k.f(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.f0
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.a.c(onBackInvoked);
                }
            };
        }

        public final void d(Object dispatcher, int i10, Object callback) {
            kotlin.jvm.internal.k.f(dispatcher, "dispatcher");
            kotlin.jvm.internal.k.f(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) callback);
        }

        public final void e(Object dispatcher, Object callback) {
            kotlin.jvm.internal.k.f(dispatcher, "dispatcher");
            kotlin.jvm.internal.k.f(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f430a = new b();

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ m8.l f431a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m8.l f432b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m8.a f433c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ m8.a f434d;

            a(m8.l lVar, m8.l lVar2, m8.a aVar, m8.a aVar2) {
                this.f431a = lVar;
                this.f432b = lVar2;
                this.f433c = aVar;
                this.f434d = aVar2;
            }

            public void onBackCancelled() {
                this.f434d.invoke();
            }

            public void onBackInvoked() {
                this.f433c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                kotlin.jvm.internal.k.f(backEvent, "backEvent");
                this.f432b.invoke(new androidx.activity.b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                kotlin.jvm.internal.k.f(backEvent, "backEvent");
                this.f431a.invoke(new androidx.activity.b(backEvent));
            }
        }

        private b() {
        }

        public final OnBackInvokedCallback a(m8.l onBackStarted, m8.l onBackProgressed, m8.a onBackInvoked, m8.a onBackCancelled) {
            kotlin.jvm.internal.k.f(onBackStarted, "onBackStarted");
            kotlin.jvm.internal.k.f(onBackProgressed, "onBackProgressed");
            kotlin.jvm.internal.k.f(onBackInvoked, "onBackInvoked");
            kotlin.jvm.internal.k.f(onBackCancelled, "onBackCancelled");
            return new a(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class c implements androidx.lifecycle.l, androidx.activity.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lifecycle f435a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f436c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.activity.c f437e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f438h;

        public c(OnBackPressedDispatcher onBackPressedDispatcher, Lifecycle lifecycle, e0 onBackPressedCallback) {
            kotlin.jvm.internal.k.f(lifecycle, "lifecycle");
            kotlin.jvm.internal.k.f(onBackPressedCallback, "onBackPressedCallback");
            this.f438h = onBackPressedDispatcher;
            this.f435a = lifecycle;
            this.f436c = onBackPressedCallback;
            lifecycle.a(this);
        }

        @Override // androidx.activity.c
        public void cancel() {
            this.f435a.c(this);
            this.f436c.i(this);
            androidx.activity.c cVar = this.f437e;
            if (cVar != null) {
                cVar.cancel();
            }
            this.f437e = null;
        }

        @Override // androidx.lifecycle.l
        public void d(androidx.lifecycle.n source, Lifecycle.Event event) {
            kotlin.jvm.internal.k.f(source, "source");
            kotlin.jvm.internal.k.f(event, "event");
            if (event == Lifecycle.Event.ON_START) {
                this.f437e = this.f438h.i(this.f436c);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.c cVar = this.f437e;
                if (cVar != null) {
                    cVar.cancel();
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class d implements androidx.activity.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e0 f439a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f440c;

        public d(OnBackPressedDispatcher onBackPressedDispatcher, e0 onBackPressedCallback) {
            kotlin.jvm.internal.k.f(onBackPressedCallback, "onBackPressedCallback");
            this.f440c = onBackPressedDispatcher;
            this.f439a = onBackPressedCallback;
        }

        @Override // androidx.activity.c
        public void cancel() {
            this.f440c.f423c.remove(this.f439a);
            if (kotlin.jvm.internal.k.a(this.f440c.f424d, this.f439a)) {
                this.f439a.c();
                this.f440c.f424d = null;
            }
            this.f439a.i(this);
            m8.a aVarB = this.f439a.b();
            if (aVarB != null) {
                aVarB.invoke();
            }
            this.f439a.k(null);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable, p0.a aVar) {
        this.f421a = runnable;
        this.f422b = aVar;
        this.f423c = new kotlin.collections.d();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.f425e = i10 >= 34 ? b.f430a.a(new m8.l() { // from class: androidx.activity.OnBackPressedDispatcher.1
                {
                    super(1);
                }

                public final void a(androidx.activity.b backEvent) {
                    kotlin.jvm.internal.k.f(backEvent, "backEvent");
                    OnBackPressedDispatcher.this.m(backEvent);
                }

                @Override // m8.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((androidx.activity.b) obj);
                    return z7.m.f18828a;
                }
            }, new m8.l() { // from class: androidx.activity.OnBackPressedDispatcher.2
                {
                    super(1);
                }

                public final void a(androidx.activity.b backEvent) {
                    kotlin.jvm.internal.k.f(backEvent, "backEvent");
                    OnBackPressedDispatcher.this.l(backEvent);
                }

                @Override // m8.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((androidx.activity.b) obj);
                    return z7.m.f18828a;
                }
            }, new m8.a() { // from class: androidx.activity.OnBackPressedDispatcher.3
                {
                    super(0);
                }

                public final void a() {
                    OnBackPressedDispatcher.this.k();
                }

                @Override // m8.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    a();
                    return z7.m.f18828a;
                }
            }, new m8.a() { // from class: androidx.activity.OnBackPressedDispatcher.4
                {
                    super(0);
                }

                public final void a() {
                    OnBackPressedDispatcher.this.j();
                }

                @Override // m8.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    a();
                    return z7.m.f18828a;
                }
            }) : a.f429a.b(new m8.a() { // from class: androidx.activity.OnBackPressedDispatcher.5
                {
                    super(0);
                }

                public final void a() {
                    OnBackPressedDispatcher.this.k();
                }

                @Override // m8.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    a();
                    return z7.m.f18828a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Object objPrevious;
        e0 e0Var = this.f424d;
        if (e0Var == null) {
            kotlin.collections.d dVar = this.f423c;
            ListIterator<E> listIterator = dVar.listIterator(dVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((e0) objPrevious).g());
            e0Var = (e0) objPrevious;
        }
        this.f424d = null;
        if (e0Var != null) {
            e0Var.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(androidx.activity.b bVar) {
        Object objPrevious;
        e0 e0Var = this.f424d;
        if (e0Var == null) {
            kotlin.collections.d dVar = this.f423c;
            ListIterator<E> listIterator = dVar.listIterator(dVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((e0) objPrevious).g());
            e0Var = (e0) objPrevious;
        }
        if (e0Var != null) {
            e0Var.e(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(androidx.activity.b bVar) {
        Object objPrevious;
        kotlin.collections.d dVar = this.f423c;
        ListIterator<E> listIterator = dVar.listIterator(dVar.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((e0) objPrevious).g());
        e0 e0Var = (e0) objPrevious;
        if (this.f424d != null) {
            j();
        }
        this.f424d = e0Var;
        if (e0Var != null) {
            e0Var.f(bVar);
        }
    }

    private final void o(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f426f;
        OnBackInvokedCallback onBackInvokedCallback = this.f425e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.f427g) {
            a.f429a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f427g = true;
        } else {
            if (z10 || !this.f427g) {
                return;
            }
            a.f429a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f427g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        boolean z10 = this.f428h;
        kotlin.collections.d dVar = this.f423c;
        boolean z11 = false;
        if (dVar == null || !dVar.isEmpty()) {
            Iterator<E> it = dVar.iterator();
            while (it.hasNext()) {
                if (((e0) it.next()).g()) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f428h = z11;
        if (z11 != z10) {
            p0.a aVar = this.f422b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z11);
            }
        }
    }

    public final void h(androidx.lifecycle.n owner, e0 onBackPressedCallback) {
        kotlin.jvm.internal.k.f(owner, "owner");
        kotlin.jvm.internal.k.f(onBackPressedCallback, "onBackPressedCallback");
        Lifecycle lifecycle = owner.getLifecycle();
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            return;
        }
        onBackPressedCallback.a(new c(this, lifecycle, onBackPressedCallback));
        p();
        onBackPressedCallback.k(new OnBackPressedDispatcher$addCallback$1(this));
    }

    public final androidx.activity.c i(e0 onBackPressedCallback) {
        kotlin.jvm.internal.k.f(onBackPressedCallback, "onBackPressedCallback");
        this.f423c.add(onBackPressedCallback);
        d dVar = new d(this, onBackPressedCallback);
        onBackPressedCallback.a(dVar);
        p();
        onBackPressedCallback.k(new OnBackPressedDispatcher$addCancellableCallback$1(this));
        return dVar;
    }

    public final void k() {
        Object objPrevious;
        e0 e0Var = this.f424d;
        if (e0Var == null) {
            kotlin.collections.d dVar = this.f423c;
            ListIterator<E> listIterator = dVar.listIterator(dVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((e0) objPrevious).g());
            e0Var = (e0) objPrevious;
        }
        this.f424d = null;
        if (e0Var != null) {
            e0Var.d();
            return;
        }
        Runnable runnable = this.f421a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(OnBackInvokedDispatcher invoker) {
        kotlin.jvm.internal.k.f(invoker, "invoker");
        this.f426f = invoker;
        o(this.f428h);
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }
}
