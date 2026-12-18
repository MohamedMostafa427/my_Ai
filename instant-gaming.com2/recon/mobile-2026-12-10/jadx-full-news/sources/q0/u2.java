package q0;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f16759a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Window f16760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n0 f16761b;

        a(Window window, n0 n0Var) {
            this.f16760a = window;
            this.f16761b = n0Var;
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
                this.f16761b.a();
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
                this.f16761b.b();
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
            View decorView = this.f16760a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void g(int i10) {
            this.f16760a.addFlags(i10);
        }

        protected void i(int i10) {
            View decorView = this.f16760a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        protected void j(int i10) {
            this.f16760a.clearFlags(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class e extends d {
        e(Window window, u2 u2Var, n0 n0Var) {
            super(window, u2Var, n0Var);
        }

        e(WindowInsetsController windowInsetsController, u2 u2Var, n0 n0Var) {
            super(windowInsetsController, u2Var, n0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class f extends e {
        f(Window window, u2 u2Var, n0 n0Var) {
            super(window, u2Var, n0Var);
        }

        f(WindowInsetsController windowInsetsController, u2 u2Var, n0 n0Var) {
            super(windowInsetsController, u2Var, n0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
            this.f16759a = new f(windowInsetsController, this, new n0(windowInsetsController));
        } else {
            this.f16759a = new d(windowInsetsController, this, new n0(windowInsetsController));
        }
    }

    public static u2 e(WindowInsetsController windowInsetsController) {
        return new u2(windowInsetsController);
    }

    public void a(int i10) {
        this.f16759a.a(i10);
    }

    public void b(boolean z10) {
        this.f16759a.b(z10);
    }

    public void c(boolean z10) {
        this.f16759a.c(z10);
    }

    public void d(int i10) {
        this.f16759a.d(i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u2 f16762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsetsController f16763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n0 f16764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.collection.t f16765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected Window f16766e;

        d(Window window, u2 u2Var, n0 n0Var) {
            this(window.getInsetsController(), u2Var, n0Var);
            this.f16766e = window;
        }

        @Override // q0.u2.g
        void a(int i10) {
            if ((i10 & 8) != 0) {
                this.f16764c.a();
            }
            this.f16763b.hide(i10 & (-9));
        }

        @Override // q0.u2.g
        public void b(boolean z10) {
            if (z10) {
                if (this.f16766e != null) {
                    e(16);
                }
                this.f16763b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f16766e != null) {
                    f(16);
                }
                this.f16763b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // q0.u2.g
        public void c(boolean z10) {
            if (z10) {
                if (this.f16766e != null) {
                    e(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                }
                this.f16763b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f16766e != null) {
                    f(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                }
                this.f16763b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // q0.u2.g
        void d(int i10) {
            if ((i10 & 8) != 0) {
                this.f16764c.b();
            }
            this.f16763b.show(i10 & (-9));
        }

        protected void e(int i10) {
            View decorView = this.f16766e.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void f(int i10) {
            View decorView = this.f16766e.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, u2 u2Var, n0 n0Var) {
            this.f16765d = new androidx.collection.t();
            this.f16763b = windowInsetsController;
            this.f16762a = u2Var;
            this.f16764c = n0Var;
        }
    }

    public u2(Window window, View view) {
        n0 n0Var = new n0(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.f16759a = new f(window, this, n0Var);
        } else if (i10 >= 30) {
            this.f16759a = new d(window, this, n0Var);
        } else {
            this.f16759a = new c(window, n0Var);
        }
    }
}
