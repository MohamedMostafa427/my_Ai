package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.r0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class l0 implements androidx.lifecycle.i, w1.i, r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f3806a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.lifecycle.q0 f3807c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f3808e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.lifecycle.p0.c f3809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.lifecycle.o f3810i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private w1.h f3811j = null;

    l0(Fragment fragment, androidx.lifecycle.q0 q0Var, Runnable runnable) {
        this.f3806a = fragment;
        this.f3807c = q0Var;
        this.f3808e = runnable;
    }

    void a(Lifecycle.Event event) {
        this.f3810i.h(event);
    }

    void b() {
        if (this.f3810i == null) {
            this.f3810i = new androidx.lifecycle.o(this);
            w1.h hVarA = w1.h.a(this);
            this.f3811j = hVarA;
            hVarA.c();
            this.f3808e.run();
        }
    }

    boolean c() {
        return this.f3810i != null;
    }

    void d(Bundle bundle) {
        this.f3811j.d(bundle);
    }

    void e(Bundle bundle) {
        this.f3811j.e(bundle);
    }

    void f(Lifecycle.State state) {
        this.f3810i.m(state);
    }

    @Override // androidx.lifecycle.i
    public o1.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f3806a.requireContext().getApplicationContext();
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
            bVar.c(androidx.lifecycle.p0.a.f3941h, application);
        }
        bVar.c(androidx.lifecycle.g0.f3896a, this.f3806a);
        bVar.c(androidx.lifecycle.g0.f3897b, this);
        if (this.f3806a.getArguments() != null) {
            bVar.c(androidx.lifecycle.g0.f3898c, this.f3806a.getArguments());
        }
        return bVar;
    }

    @Override // androidx.lifecycle.i
    public androidx.lifecycle.p0.c getDefaultViewModelProviderFactory() {
        Application application;
        androidx.lifecycle.p0.c defaultViewModelProviderFactory = this.f3806a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f3806a.mDefaultFactory)) {
            this.f3809h = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f3809h == null) {
            Context applicationContext = this.f3806a.requireContext().getApplicationContext();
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
            Fragment fragment = this.f3806a;
            this.f3809h = new androidx.lifecycle.k0(application, fragment, fragment.getArguments());
        }
        return this.f3809h;
    }

    @Override // androidx.lifecycle.n
    public Lifecycle getLifecycle() {
        b();
        return this.f3810i;
    }

    @Override // w1.i
    public w1.f getSavedStateRegistry() {
        b();
        return this.f3811j.b();
    }

    @Override // androidx.lifecycle.r0
    public androidx.lifecycle.q0 getViewModelStore() {
        b();
        return this.f3807c;
    }
}
