package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends p0.e implements p0.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Application f3915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0.c f3916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f3917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Lifecycle f3918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w1.f f3919f;

    public k0(Application application, w1.i owner, Bundle bundle) {
        kotlin.jvm.internal.k.f(owner, "owner");
        this.f3919f = owner.getSavedStateRegistry();
        this.f3918e = owner.getLifecycle();
        this.f3917d = bundle;
        this.f3915b = application;
        this.f3916c = application != null ? p0.a.f3944f.a(application) : new p0.a();
    }

    @Override // androidx.lifecycle.p0.c
    public o0 a(Class modelClass) {
        kotlin.jvm.internal.k.f(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return e(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.p0.c
    public o0 b(Class modelClass, o1.a extras) {
        kotlin.jvm.internal.k.f(modelClass, "modelClass");
        kotlin.jvm.internal.k.f(extras, "extras");
        String str = (String) extras.a(p0.f3942c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.a(g0.f3901a) == null || extras.a(g0.f3902b) == null) {
            if (this.f3918e != null) {
                return e(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.a(p0.a.f3946h);
        boolean zIsAssignableFrom = a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? l0.c(modelClass, l0.f3921b) : l0.c(modelClass, l0.f3920a);
        if (constructorC == null) {
            return this.f3916c.b(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? l0.d(modelClass, constructorC, g0.a(extras)) : l0.d(modelClass, constructorC, application, g0.a(extras));
    }

    @Override // androidx.lifecycle.p0.c
    public o0 c(s8.c modelClass, o1.a extras) {
        kotlin.jvm.internal.k.f(modelClass, "modelClass");
        kotlin.jvm.internal.k.f(extras, "extras");
        return b(l8.a.a(modelClass), extras);
    }

    @Override // androidx.lifecycle.p0.e
    public void d(o0 viewModel) {
        kotlin.jvm.internal.k.f(viewModel, "viewModel");
        if (this.f3918e != null) {
            w1.f fVar = this.f3919f;
            kotlin.jvm.internal.k.c(fVar);
            Lifecycle lifecycle = this.f3918e;
            kotlin.jvm.internal.k.c(lifecycle);
            j.a(viewModel, fVar, lifecycle);
        }
    }

    public final o0 e(String key, Class modelClass) {
        o0 o0VarD;
        Application application;
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(modelClass, "modelClass");
        Lifecycle lifecycle = this.f3918e;
        if (lifecycle == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || this.f3915b == null) ? l0.c(modelClass, l0.f3921b) : l0.c(modelClass, l0.f3920a);
        if (constructorC == null) {
            return this.f3915b != null ? this.f3916c.a(modelClass) : p0.d.f3950b.a().a(modelClass);
        }
        w1.f fVar = this.f3919f;
        kotlin.jvm.internal.k.c(fVar);
        f0 f0VarB = j.b(fVar, lifecycle, key, this.f3917d);
        if (!zIsAssignableFrom || (application = this.f3915b) == null) {
            o0VarD = l0.d(modelClass, constructorC, f0VarB.k());
        } else {
            kotlin.jvm.internal.k.c(application);
            o0VarD = l0.d(modelClass, constructorC, application, f0VarB.k());
        }
        o0VarD.a("androidx.lifecycle.savedstate.vm.tag", f0VarB);
        return o0VarD;
    }
}
