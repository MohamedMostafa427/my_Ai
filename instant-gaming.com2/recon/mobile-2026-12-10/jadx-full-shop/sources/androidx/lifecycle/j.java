package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f3904a = new j();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements w1.f.a {
        @Override // w1.f.a
        public void a(w1.i owner) {
            kotlin.jvm.internal.j.f(owner, "owner");
            if (!(owner instanceof r0)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + owner).toString());
            }
            q0 viewModelStore = ((r0) owner).getViewModelStore();
            w1.f savedStateRegistry = owner.getSavedStateRegistry();
            Iterator it = viewModelStore.c().iterator();
            while (it.hasNext()) {
                o0 o0VarB = viewModelStore.b((String) it.next());
                if (o0VarB != null) {
                    j.a(o0VarB, savedStateRegistry, owner.getLifecycle());
                }
            }
            if (viewModelStore.c().isEmpty()) {
                return;
            }
            savedStateRegistry.d(a.class);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lifecycle f3905a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w1.f f3906c;

        b(Lifecycle lifecycle, w1.f fVar) {
            this.f3905a = lifecycle;
            this.f3906c = fVar;
        }

        @Override // androidx.lifecycle.l
        public void d(n source, Lifecycle.Event event) {
            kotlin.jvm.internal.j.f(source, "source");
            kotlin.jvm.internal.j.f(event, "event");
            if (event == Lifecycle.Event.ON_START) {
                this.f3905a.c(this);
                this.f3906c.d(a.class);
            }
        }
    }

    private j() {
    }

    public static final void a(o0 viewModel, w1.f registry, Lifecycle lifecycle) {
        kotlin.jvm.internal.j.f(viewModel, "viewModel");
        kotlin.jvm.internal.j.f(registry, "registry");
        kotlin.jvm.internal.j.f(lifecycle, "lifecycle");
        f0 f0Var = (f0) viewModel.c("androidx.lifecycle.savedstate.vm.tag");
        if (f0Var == null || f0Var.n()) {
            return;
        }
        f0Var.f(registry, lifecycle);
        f3904a.c(registry, lifecycle);
    }

    public static final f0 b(w1.f registry, Lifecycle lifecycle, String str, Bundle bundle) {
        kotlin.jvm.internal.j.f(registry, "registry");
        kotlin.jvm.internal.j.f(lifecycle, "lifecycle");
        kotlin.jvm.internal.j.c(str);
        f0 f0Var = new f0(str, d0.f3886c.a(registry.a(str), bundle));
        f0Var.f(registry, lifecycle);
        f3904a.c(registry, lifecycle);
        return f0Var;
    }

    private final void c(w1.f fVar, Lifecycle lifecycle) {
        Lifecycle.State stateB = lifecycle.b();
        if (stateB == Lifecycle.State.INITIALIZED || stateB.b(Lifecycle.State.STARTED)) {
            fVar.d(a.class);
        } else {
            lifecycle.a(new b(lifecycle, fVar));
        }
    }
}
