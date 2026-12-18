package q0;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f16775a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Window f16776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n0 f16777b;

        a(Window window, n0 n0Var) {
            this.f16776a = window;
            this.f16777b = n0Var;
        }

        private void e(int i10) {
            if (i10 == 1) {
                f(4);
            } else if (i10 == 2) {
                f(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f16777b.a();
            }
        }

        private void h(int i10) {
            if (i10 == 1) {
                i(4);
                j(1024);
            } else if (i10 == 2) {
                i(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f16777b.b();
            }
        }

        @Override // q0.u2.g
        void a(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    e(i11);
                }
            }
        }

        @Override // q0.u2.g
        void d(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    h(i11);
                }
            }
        }

        protected void f(int i10) {
            View decorView = this.f16776a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void g(int i10) {
            this.f16776a.addFlags(i10);
        }

        protected void i(int i10) {
            View decorView = this.f16776a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        protected void j(int i10) {
            this.f16776a.clearFlags(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b extends a {
        b(Window window, n0 n0Var) {
            super(window, n0Var);
        }

        @Override // q0.u2.g
        public void c(boolean z10) {
            if (!z10) {
                i(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                return;
            }
            j(67108864);
            g(RecyclerView.UNDEFINED_DURATION);
            f(UserMetadata.MAX_INTERNAL_KEY_SIZE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c extends b {
        c(Window window, n0 n0Var) {
            super(window, n0Var);
        }

        @Override // q0.u2.g
        public void b(boolean z10) {
            if (!z10) {
                i(16);
                return;
            }
            j(134217728);
            g(RecyclerView.UNDEFINED_DURATION);
            f(16);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class e extends d {
        e(Window window, u2 u2Var, n0 n0Var) {
            super(window, u2Var, n0Var);
        }

        e(WindowInsetsController windowInsetsController, u2 u2Var, n0 n0Var) {
            super(windowInsetsController, u2Var, n0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class f extends e {
        f(Window window, u2 u2Var, n0 n0Var) {
            super(window, u2Var, n0Var);
        }

        f(WindowInsetsController windowInsetsController, u2 u2Var, n0 n0Var) {
            super(windowInsetsController, u2Var, n0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class g {
        g() {
        }

        abstract void a(int i10);

        public abstract void b(boolean z10);

        public abstract void c(boolean z10);

        abstract void d(int i10);
    }

    private u2(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f16775a = new f(windowInsetsController, this, new n0(windowInsetsController));
        } else {
            this.f16775a = new d(windowInsetsController, this, new n0(windowInsetsController));
        }
    }

    public static u2 e(WindowInsetsController windowInsetsController) {
        return new u2(windowInsetsController);
    }

    public void a(int i10) {
        this.f16775a.a(i10);
    }

    public void b(boolean z10) {
        this.f16775a.b(z10);
    }

    public void c(boolean z10) {
        this.f16775a.c(z10);
    }

    public void d(int i10) {
        this.f16775a.d(i10);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u2 f16778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsetsController f16779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n0 f16780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.collection.t f16781d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected Window f16782e;

        d(Window window, u2 u2Var, n0 n0Var) {
            this(window.getInsetsController(), u2Var, n0Var);
            this.f16782e = window;
        }

        @Override // q0.u2.g
        void a(int i10) {
            if ((i10 & 8) != 0) {
                this.f16780c.a();
            }
            this.f16779b.hide(i10 & (-9));
        }

        @Override // q0.u2.g
        public void b(boolean z10) {
            if (z10) {
                if (this.f16782e != null) {
                    e(16);
                }
                this.f16779b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f16782e != null) {
                    f(16);
                }
                this.f16779b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // q0.u2.g
        public void c(boolean z10) {
            if (z10) {
                if (this.f16782e != null) {
                    e(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                }
                this.f16779b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f16782e != null) {
                    f(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                }
                this.f16779b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // q0.u2.g
        void d(int i10) {
            if ((i10 & 8) != 0) {
                this.f16780c.b();
            }
            this.f16779b.show(i10 & (-9));
        }

        protected void e(int i10) {
            View decorView = this.f16782e.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void f(int i10) {
            View decorView = this.f16782e.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, u2 u2Var, n0 n0Var) {
            this.f16781d = new androidx.collection.t();
            this.f16779b = windowInsetsController;
            this.f16778a = u2Var;
            this.f16780c = n0Var;
        }
    }

    public u2(Window window, View view) {
        n0 n0Var = new n0(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.f16775a = new f(window, this, n0Var);
        } else if (i10 >= 30) {
            this.f16775a = new d(window, this, n0Var);
        } else {
            this.f16775a = new c(window, n0Var);
        }
    }
}
