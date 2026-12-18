package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import q0.f1;
import q0.g1;
import q0.h1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    g1 f825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f826e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f823b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h1 f827f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList f822a = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends h1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f828a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f829b = 0;

        a() {
        }

        @Override // q0.g1
        public void b(View view) {
            int i10 = this.f829b + 1;
            this.f829b = i10;
            if (i10 == h.this.f822a.size()) {
                g1 g1Var = h.this.f825d;
                if (g1Var != null) {
                    g1Var.b(null);
                }
                d();
            }
        }

        @Override // q0.h1, q0.g1
        public void c(View view) {
            if (this.f828a) {
                return;
            }
            this.f828a = true;
            g1 g1Var = h.this.f825d;
            if (g1Var != null) {
                g1Var.c(null);
            }
        }

        void d() {
            this.f829b = 0;
            this.f828a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f826e) {
            ArrayList arrayList = this.f822a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((f1) obj).c();
            }
            this.f826e = false;
        }
    }

    void b() {
        this.f826e = false;
    }

    public h c(f1 f1Var) {
        if (!this.f826e) {
            this.f822a.add(f1Var);
        }
        return this;
    }

    public h d(f1 f1Var, f1 f1Var2) {
        this.f822a.add(f1Var);
        f1Var2.i(f1Var.d());
        this.f822a.add(f1Var2);
        return this;
    }

    public h e(long j10) {
        if (!this.f826e) {
            this.f823b = j10;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f826e) {
            this.f824c = interpolator;
        }
        return this;
    }

    public h g(g1 g1Var) {
        if (!this.f826e) {
            this.f825d = g1Var;
        }
        return this;
    }

    public void h() {
        if (this.f826e) {
            return;
        }
        ArrayList arrayList = this.f822a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            f1 f1Var = (f1) obj;
            long j10 = this.f823b;
            if (j10 >= 0) {
                f1Var.e(j10);
            }
            Interpolator interpolator = this.f824c;
            if (interpolator != null) {
                f1Var.f(interpolator);
            }
            if (this.f825d != null) {
                f1Var.g(this.f827f);
            }
            f1Var.k();
        }
        this.f826e = true;
    }
}
