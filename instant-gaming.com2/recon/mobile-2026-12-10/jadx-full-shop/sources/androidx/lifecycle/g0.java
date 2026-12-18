package androidx.lifecycle;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o1.a.c f3896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o1.a.c f3897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o1.a.c f3898c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements p0.c {
        a() {
        }

        @Override // androidx.lifecycle.p0.c
        public o0 c(s8.c modelClass, o1.a extras) {
            kotlin.jvm.internal.j.f(modelClass, "modelClass");
            kotlin.jvm.internal.j.f(extras, "extras");
            return new j0();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements o1.a.c {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c implements o1.a.c {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class d implements o1.a.c {
    }

    static {
        o1.a.C0209a c0209a = o1.a.f15934b;
        f3896a = new b();
        f3897b = new c();
        f3898c = new d();
    }

    public static final d0 a(o1.a aVar) {
        kotlin.jvm.internal.j.f(aVar, "<this>");
        w1.i iVar = (w1.i) aVar.a(f3896a);
        if (iVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        r0 r0Var = (r0) aVar.a(f3897b);
        if (r0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f3898c);
        String str = (String) aVar.a(p0.f3937c);
        if (str != null) {
            return b(iVar, r0Var, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    private static final d0 b(w1.i iVar, r0 r0Var, String str, Bundle bundle) {
        i0 i0VarD = d(iVar);
        j0 j0VarE = e(r0Var);
        d0 d0Var = (d0) j0VarE.e().get(str);
        if (d0Var != null) {
            return d0Var;
        }
        d0 d0VarA = d0.f3886c.a(i0VarD.c(str), bundle);
        j0VarE.e().put(str, d0VarA);
        return d0VarA;
    }

    public static final void c(w1.i iVar) {
        kotlin.jvm.internal.j.f(iVar, "<this>");
        Lifecycle.State stateB = iVar.getLifecycle().b();
        if (stateB != Lifecycle.State.INITIALIZED && stateB != Lifecycle.State.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (iVar.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            i0 i0Var = new i0(iVar.getSavedStateRegistry(), (r0) iVar);
            iVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", i0Var);
            iVar.getLifecycle().a(new e0(i0Var));
        }
    }

    public static final i0 d(w1.i iVar) {
        kotlin.jvm.internal.j.f(iVar, "<this>");
        w1.f.b bVarB = iVar.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        i0 i0Var = bVarB instanceof i0 ? (i0) bVarB : null;
        if (i0Var != null) {
            return i0Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final j0 e(r0 r0Var) {
        kotlin.jvm.internal.j.f(r0Var, "<this>");
        return (j0) p0.b.b(p0.f3936b, r0Var, new a(), null, 4, null).b("androidx.lifecycle.internal.SavedStateHandlesVM", kotlin.jvm.internal.l.b(j0.class));
    }
}
