package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.r0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class l0 implements androidx.lifecycle.i, w1.i, r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f3811a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.lifecycle.q0 f3812c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f3813e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.lifecycle.p0.c f3814h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.lifecycle.o f3815i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private w1.h f3816j = null;

    l0(Fragment fragment, androidx.lifecycle.q0 q0Var, Runnable runnable) {
        this.f3811a = fragment;
        this.f3812c = q0Var;
        this.f3813e = runnable;
    }

    void a(Lifecycle.Event event) {
        this.f3815i.h(event);
    }

    void b() {
        if (this.f3815i == null) {
            this.f3815i = new androidx.lifecycle.o(this);
            w1.h hVarA = w1.h.a(this);
            this.f3816j = hVarA;
            hVarA.c();
            this.f3813e.run();
        }
    }

    boolean c() {
        return this.f3815i != null;
    }

    void d(Bundle bundle) {
        this.f3816j.d(bundle);
    }

    void e(Bundle bundle) {
        this.f3816j.e(bundle);
    }

    void f(Lifecycle.State state) {
        this.f3815i.m(state);
    }

    @Override // androidx.lifecycle.i
    public o1.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f3811a.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        o1.b bVar = new o1.b();
        if (application != null) {
            bVar.c(androidx.lifecycle.p0.a.f3946h, application);
        }
        bVar.c(androidx.lifecycle.g0.f3901a, this.f3811a);
        bVar.c(androidx.lifecycle.g0.f3902b, this);
        if (this.f3811a.getArguments() != null) {
            bVar.c(androidx.lifecycle.g0.f3903c, this.f3811a.getArguments());
        }
        return bVar;
    }

    @Override // androidx.lifecycle.i
    public androidx.lifecycle.p0.c getDefaultViewModelProviderFactory() {
        Application application;
        androidx.lifecycle.p0.c defaultViewModelProviderFactory = this.f3811a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f3811a.mDefaultFactory)) {
            this.f3814h = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f3814h == null) {
            Context applicationContext = this.f3811a.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.f3811a;
            this.f3814h = new androidx.lifecycle.k0(application, fragment, fragment.getArguments());
        }
        return this.f3814h;
    }

    @Override // androidx.lifecycle.n
    public Lifecycle getLifecycle() {
        b();
        return this.f3815i;
    }

    @Override // w1.i
    public w1.f getSavedStateRegistry() {
        b();
        return this.f3816j.b();
    }

    @Override // androidx.lifecycle.r0
    public androidx.lifecycle.q0 getViewModelStore() {
        b();
        return this.f3812c;
    }
}
