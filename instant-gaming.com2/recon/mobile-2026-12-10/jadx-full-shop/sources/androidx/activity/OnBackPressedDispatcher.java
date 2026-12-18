package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.a f417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.collections.d f418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e0 f419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OnBackInvokedCallback f420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OnBackInvokedDispatcher f421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f423h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f424a = new a();

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(m8.a aVar) {
            aVar.invoke();
        }

        public final OnBackInvokedCallback b(final m8.a onBackInvoked) {
            kotlin.jvm.internal.j.f(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.f0
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.a.c(onBackInvoked);
                }
            };
        }

        public final void d(Object dispatcher, int i10, Object callback) {
            kotlin.jvm.internal.j.f(dispatcher, "dispatcher");
            kotlin.jvm.internal.j.f(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) callback);
        }

        public final void e(Object dispatcher, Object callback) {
            kotlin.jvm.internal.j.f(dispatcher, "dispatcher");
            kotlin.jvm.internal.j.f(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f425a = new b();

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ m8.l f426a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m8.l f427b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m8.a f428c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ m8.a f429d;

            a(m8.l lVar, m8.l lVar2, m8.a aVar, m8.a aVar2) {
                this.f426a = lVar;
                this.f427b = lVar2;
                this.f428c = aVar;
                this.f429d = aVar2;
            }

            public void onBackCancelled() {
                this.f429d.invoke();
            }

            public void onBackInvoked() {
                this.f428c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                kotlin.jvm.internal.j.f(backEvent, "backEvent");
                this.f427b.invoke(new androidx.activity.b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                kotlin.jvm.internal.j.f(backEvent, "backEvent");
                this.f426a.invoke(new androidx.activity.b(backEvent));
            }
        }

        private b() {
        }

        public final OnBackInvokedCallback a(m8.l onBackStarted, m8.l onBackProgressed, m8.a onBackInvoked, m8.a onBackCancelled) {
            kotlin.jvm.internal.j.f(onBackStarted, "onBackStarted");
            kotlin.jvm.internal.j.f(onBackProgressed, "onBackProgressed");
            kotlin.jvm.internal.j.f(onBackInvoked, "onBackInvoked");
            kotlin.jvm.internal.j.f(onBackCancelled, "onBackCancelled");
            return new a(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class c implements androidx.lifecycle.l, androidx.activity.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lifecycle f430a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f431c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.activity.c f432e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f433h;

        public c(OnBackPressedDispatcher onBackPressedDispatcher, Lifecycle lifecycle, e0 onBackPressedCallback) {
            kotlin.jvm.internal.j.f(lifecycle, "lifecycle");
            kotlin.jvm.internal.j.f(onBackPressedCallback, "onBackPressedCallback");
            this.f433h = onBackPressedDispatcher;
            this.f430a = lifecycle;
            this.f431c = onBackPressedCallback;
            lifecycle.a(this);
        }

        @Override // androidx.activity.c
        public void cancel() {
            this.f430a.c(this);
            this.f431c.i(this);
            androidx.activity.c cVar = this.f432e;
            if (cVar != null) {
                cVar.cancel();
            }
            this.f432e = null;
        }

        @Override // androidx.lifecycle.l
        public void d(androidx.lifecycle.n source, Lifecycle.Event event) {
            kotlin.jvm.internal.j.f(source, "source");
            kotlin.jvm.internal.j.f(event, "event");
            if (event == Lifecycle.Event.ON_START) {
                this.f432e = this.f433h.i(this.f431c);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.c cVar = this.f432e;
                if (cVar != null) {
                    cVar.cancel();
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class d implements androidx.activity.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e0 f434a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f435c;

        public d(OnBackPressedDispatcher onBackPressedDispatcher, e0 onBackPressedCallback) {
            kotlin.jvm.internal.j.f(onBackPressedCallback, "onBackPressedCallback");
            this.f435c = onBackPressedDispatcher;
            this.f434a = onBackPressedCallback;
        }

        @Override // androidx.activity.c
        public void cancel() {
            this.f435c.f418c.remove(this.f434a);
            if (kotlin.jvm.internal.j.a(this.f435c.f419d, this.f434a)) {
                this.f434a.c();
                this.f435c.f419d = null;
            }
            this.f434a.i(this);
            m8.a aVarB = this.f434a.b();
            if (aVarB != null) {
                aVarB.invoke();
            }
            this.f434a.k(null);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable, p0.a aVar) {
        this.f416a = runnable;
        this.f417b = aVar;
        this.f418c = new kotlin.collections.d();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.f420e = i10 >= 34 ? b.f425a.a(new m8.l() { // from class: androidx.activity.OnBackPressedDispatcher.1
                {
                    super(1);
                }

                public final void a(androidx.activity.b backEvent) {
                    kotlin.jvm.internal.j.f(backEvent, "backEvent");
                    OnBackPressedDispatcher.this.m(backEvent);
                }

                @Override // m8.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((androidx.activity.b) obj);
                    return z7.m.f18844a;
                }
            }, new m8.l() { // from class: androidx.activity.OnBackPressedDispatcher.2
                {
                    super(1);
                }

                public final void a(androidx.activity.b backEvent) {
                    kotlin.jvm.internal.j.f(backEvent, "backEvent");
                    OnBackPressedDispatcher.this.l(backEvent);
                }

                @Override // m8.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((androidx.activity.b) obj);
                    return z7.m.f18844a;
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
                    return z7.m.f18844a;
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
                    return z7.m.f18844a;
                }
            }) : a.f424a.b(new m8.a() { // from class: androidx.activity.OnBackPressedDispatcher.5
                {
                    super(0);
                }

                public final void a() {
                    OnBackPressedDispatcher.this.k();
                }

                @Override // m8.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    a();
                    return z7.m.f18844a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Object objPrevious;
        e0 e0Var = this.f419d;
        if (e0Var == null) {
            kotlin.collections.d dVar = this.f418c;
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
        this.f419d = null;
        if (e0Var != null) {
            e0Var.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(androidx.activity.b bVar) {
        Object objPrevious;
        e0 e0Var = this.f419d;
        if (e0Var == null) {
            kotlin.collections.d dVar = this.f418c;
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
        kotlin.collections.d dVar = this.f418c;
        ListIterator<E> listIterator = dVar.listIterator(dVar.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((e0) objPrevious).g());
        e0 e0Var = (e0) objPrevious;
        if (this.f419d != null) {
            j();
        }
        this.f419d = e0Var;
        if (e0Var != null) {
            e0Var.f(bVar);
        }
    }

    private final void o(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f421f;
        OnBackInvokedCallback onBackInvokedCallback = this.f420e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.f422g) {
            a.f424a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f422g = true;
        } else {
            if (z10 || !this.f422g) {
                return;
            }
            a.f424a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f422g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        boolean z10 = this.f423h;
        kotlin.collections.d dVar = this.f418c;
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
        this.f423h = z11;
        if (z11 != z10) {
            p0.a aVar = this.f417b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z11);
            }
        }
    }

    public final void h(androidx.lifecycle.n owner, e0 onBackPressedCallback) {
        kotlin.jvm.internal.j.f(owner, "owner");
        kotlin.jvm.internal.j.f(onBackPressedCallback, "onBackPressedCallback");
        Lifecycle lifecycle = owner.getLifecycle();
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            return;
        }
        onBackPressedCallback.a(new c(this, lifecycle, onBackPressedCallback));
        p();
        onBackPressedCallback.k(new OnBackPressedDispatcher$addCallback$1(this));
    }

    public final androidx.activity.c i(e0 onBackPressedCallback) {
        kotlin.jvm.internal.j.f(onBackPressedCallback, "onBackPressedCallback");
        this.f418c.add(onBackPressedCallback);
        d dVar = new d(this, onBackPressedCallback);
        onBackPressedCallback.a(dVar);
        p();
        onBackPressedCallback.k(new OnBackPressedDispatcher$addCancellableCallback$1(this));
        return dVar;
    }

    public final void k() {
        Object objPrevious;
        e0 e0Var = this.f419d;
        if (e0Var == null) {
            kotlin.collections.d dVar = this.f418c;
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
        this.f419d = null;
        if (e0Var != null) {
            e0Var.d();
            return;
        }
        Runnable runnable = this.f416a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(OnBackInvokedDispatcher invoker) {
        kotlin.jvm.internal.j.f(invoker, "invoker");
        this.f421f = invoker;
        o(this.f423h);
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }
}
