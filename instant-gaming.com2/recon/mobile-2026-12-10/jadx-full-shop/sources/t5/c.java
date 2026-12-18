package t5;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f17515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t5.b f17516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f17517c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private OnBackInvokedCallback f17518a;

        private b() {
        }

        @Override // t5.c.d
        public void a(View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f17518a == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f17518a);
            this.f17518a = null;
        }

        @Override // t5.c.d
        public void b(t5.b bVar, View view, boolean z10) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f17518a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackC = c(bVar);
                this.f17518a = onBackInvokedCallbackC;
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
            return this.f17518a != null;
        }
    }

    /* JADX INFO: renamed from: t5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class C0250c extends b {

        /* JADX INFO: renamed from: t5.c$c$a */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ t5.b f17519a;

            a(t5.b bVar) {
                this.f17519a = bVar;
            }

            public void onBackCancelled() {
                if (C0250c.this.d()) {
                    this.f17519a.cancelBackProgress();
                }
            }

            public void onBackInvoked() {
                this.f17519a.handleBackInvoked();
            }

            public void onBackProgressed(BackEvent backEvent) {
                if (C0250c.this.d()) {
                    this.f17519a.updateBackProgress(new androidx.activity.b(backEvent));
                }
            }

            public void onBackStarted(BackEvent backEvent) {
                if (C0250c.this.d()) {
                    this.f17519a.startBackProgress(new androidx.activity.b(backEvent));
                }
            }
        }

        private C0250c() {
            super();
        }

        @Override // t5.c.b
        OnBackInvokedCallback c(t5.b bVar) {
            return new a(bVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
            return new C0250c();
        }
        if (i10 >= 33) {
            return new b();
        }
        return null;
    }

    private void d(boolean z10) {
        d dVar = this.f17515a;
        if (dVar != null) {
            dVar.b(this.f17516b, this.f17517c, z10);
        }
    }

    public boolean b() {
        return this.f17515a != null;
    }

    public void c() {
        d(false);
    }

    public void e() {
        d(true);
    }

    public void f() {
        d dVar = this.f17515a;
        if (dVar != null) {
            dVar.a(this.f17517c);
        }
    }

    public c(t5.b bVar, View view) {
        this.f17515a = a();
        this.f17516b = bVar;
        this.f17517c = view;
    }
}
