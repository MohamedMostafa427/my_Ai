package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends p0.e implements p0.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Application f3910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0.c f3911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f3912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Lifecycle f3913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w1.f f3914f;

    public k0(Application application, w1.i owner, Bundle bundle) {
        kotlin.jvm.internal.j.f(owner, "owner");
        this.f3914f = owner.getSavedStateRegistry();
        this.f3913e = owner.getLifecycle();
        this.f3912d = bundle;
        this.f3910b = application;
        this.f3911c = application != null ? p0.a.f3939f.a(application) : new p0.a();
    }

    @Override // androidx.lifecycle.p0.c
    public o0 a(Class modelClass) {
        kotlin.jvm.internal.j.f(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return e(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.p0.c
    public o0 b(Class modelClass, o1.a extras) {
        kotlin.jvm.internal.j.f(modelClass, "modelClass");
        kotlin.jvm.internal.j.f(extras, "extras");
        String str = (String) extras.a(p0.f3937c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.a(g0.f3896a) == null || extras.a(g0.f3897b) == null) {
            if (this.f3913e != null) {
                return e(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.a(p0.a.f3941h);
        boolean zIsAssignableFrom = a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? l0.c(modelClass, l0.f3916b) : l0.c(modelClass, l0.f3915a);
        if (constructorC == null) {
            return this.f3911c.b(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? l0.d(modelClass, constructorC, g0.a(extras)) : l0.d(modelClass, constructorC, application, g0.a(extras));
    }

    @Override // androidx.lifecycle.p0.c
    public o0 c(s8.c modelClass, o1.a extras) {
        kotlin.jvm.internal.j.f(modelClass, "modelClass");
        kotlin.jvm.internal.j.f(extras, "extras");
        return b(l8.a.a(modelClass), extras);
    }

    @Override // androidx.lifecycle.p0.e
    public void d(o0 viewModel) {
        kotlin.jvm.internal.j.f(viewModel, "viewModel");
        if (this.f3913e != null) {
            w1.f fVar = this.f3914f;
            kotlin.jvm.internal.j.c(fVar);
            Lifecycle lifecycle = this.f3913e;
            kotlin.jvm.internal.j.c(lifecycle);
            j.a(viewModel, fVar, lifecycle);
        }
    }

    public final o0 e(String key, Class modelClass) {
        o0 o0VarD;
        Application application;
        kotlin.jvm.internal.j.f(key, "key");
        kotlin.jvm.internal.j.f(modelClass, "modelClass");
        Lifecycle lifecycle = this.f3913e;
        if (lifecycle == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || this.f3910b == null) ? l0.c(modelClass, l0.f3916b) : l0.c(modelClass, l0.f3915a);
        if (constructorC == null) {
            return this.f3910b != null ? this.f3911c.a(modelClass) : p0.d.f3945b.a().a(modelClass);
        }
        w1.f fVar = this.f3914f;
        kotlin.jvm.internal.j.c(fVar);
        f0 f0VarB = j.b(fVar, lifecycle, key, this.f3912d);
        if (!zIsAssignableFrom || (application = this.f3910b) == null) {
            o0VarD = l0.d(modelClass, constructorC, f0VarB.k());
        } else {
            kotlin.jvm.internal.j.c(application);
            o0VarD = l0.d(modelClass, constructorC, application, f0VarB.k());
        }
        o0VarD.a("androidx.lifecycle.savedstate.vm.tag", f0VarB);
        return o0VarD;
    }
}
