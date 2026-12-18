package t5;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f17500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t5.b f17501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f17502c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private OnBackInvokedCallback f17503a;

        private b() {
        }

        @Override // t5.c.d
        public void a(View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f17503a == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f17503a);
            this.f17503a = null;
        }

        @Override // t5.c.d
        public void b(t5.b bVar, View view, boolean z10) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f17503a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackC = c(bVar);
                this.f17503a = onBackInvokedCallbackC;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z10 ? 1000000 : 0, onBackInvokedCallbackC);
            }
        }

        OnBackInvokedCallback c(final t5.b bVar) {
            Objects.requireNonNull(bVar);
            return new OnBackInvokedCallback() { // from class: t5.e
                public final void onBackInvoked() {
                    bVar.handleBackInvoked();
                }
            };
        }

        boolean d() {
            return this.f17503a != null;
        }
    }

    /* JADX INFO: renamed from: t5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class C0249c extends b {

        /* JADX INFO: renamed from: t5.c$c$a */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ t5.b f17504a;

            a(t5.b bVar) {
                this.f17504a = bVar;
            }

            public void onBackCancelled() {
                if (C0249c.this.d()) {
                    this.f17504a.cancelBackProgress();
                }
            }

            public void onBackInvoked() {
                this.f17504a.handleBackInvoked();
            }

            public void onBackProgressed(BackEvent backEvent) {
                if (C0249c.this.d()) {
                    this.f17504a.updateBackProgress(new androidx.activity.b(backEvent));
                }
            }

            public void onBackStarted(BackEvent backEvent) {
                if (C0249c.this.d()) {
                    this.f17504a.startBackProgress(new androidx.activity.b(backEvent));
                }
            }
        }

        private C0249c() {
            super();
        }

        @Override // t5.c.b
        OnBackInvokedCallback c(t5.b bVar) {
            return new a(bVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface d {
        void a(View view);

        void b(t5.b bVar, View view, boolean z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(View view) {
        this((t5.b) view, view);
    }

    private static d a() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            return new C0249c();
        }
        if (i10 >= 33) {
            return new b();
        }
        return null;
    }

    private void d(boolean z10) {
        d dVar = this.f17500a;
        if (dVar != null) {
            dVar.b(this.f17501b, this.f17502c, z10);
        }
    }

    public boolean b() {
        return this.f17500a != null;
    }

    public void c() {
        d(false);
    }

    public void e() {
        d(true);
    }

    public void f() {
        d dVar = this.f17500a;
        if (dVar != null) {
            dVar.a(this.f17502c);
        }
    }

    public c(t5.b bVar, View view) {
        this.f17500a = a();
        this.f17501b = bVar;
        this.f17502c = view;
    }
}
