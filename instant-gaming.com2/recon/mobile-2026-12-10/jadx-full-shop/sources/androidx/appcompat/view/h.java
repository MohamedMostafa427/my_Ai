package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import q0.f1;
import q0.g1;
import q0.h1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    g1 f820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f821e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f818b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h1 f822f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList f817a = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends h1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f823a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f824b = 0;

        a() {
        }

        @Override // q0.g1
        public void b(View view) {
            int i10 = this.f824b + 1;
            this.f824b = i10;
            if (i10 == h.this.f817a.size()) {
                g1 g1Var = h.this.f820d;
                if (g1Var != null) {
                    g1Var.b(null);
                }
                d();
            }
        }

        @Override // q0.h1, q0.g1
        public void c(View view) {
            if (this.f823a) {
                return;
            }
            this.f823a = true;
            g1 g1Var = h.this.f820d;
            if (g1Var != null) {
                g1Var.c(null);
            }
        }

        void d() {
            this.f824b = 0;
            this.f823a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f821e) {
            ArrayList arrayList = this.f817a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((f1) obj).c();
            }
            this.f821e = false;
        }
    }

    void b() {
        this.f821e = false;
    }

    public h c(f1 f1Var) {
        if (!this.f821e) {
            this.f817a.add(f1Var);
        }
        return this;
    }

    public h d(f1 f1Var, f1 f1Var2) {
        this.f817a.add(f1Var);
        f1Var2.i(f1Var.d());
        this.f817a.add(f1Var2);
        return this;
    }

    public h e(long j10) {
        if (!this.f821e) {
            this.f818b = j10;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f821e) {
            this.f819c = interpolator;
        }
        return this;
    }

    public h g(g1 g1Var) {
        if (!this.f821e) {
            this.f820d = g1Var;
        }
        return this;
    }

    public void h() {
        if (this.f821e) {
            return;
        }
        ArrayList arrayList = this.f817a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            f1 f1Var = (f1) obj;
            long j10 = this.f818b;
            if (j10 >= 0) {
                f1Var.e(j10);
            }
            Interpolator interpolator = this.f819c;
            if (interpolator != null) {
                f1Var.f(interpolator);
            }
            if (this.f820d != null) {
                f1Var.g(this.f822f);
            }
            f1Var.k();
        }
        this.f821e = true;
    }
}
