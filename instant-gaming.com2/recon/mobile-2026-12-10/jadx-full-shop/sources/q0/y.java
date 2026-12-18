package q0;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.Lifecycle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f16823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f16824b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f16825c = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lifecycle f16826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.lifecycle.l f16827b;

        a(Lifecycle lifecycle, androidx.lifecycle.l lVar) {
            this.f16826a = lifecycle;
            this.f16827b = lVar;
            lifecycle.a(lVar);
        }

        void a() {
            this.f16826a.c(this.f16827b);
            this.f16827b = null;
        }
    }

    public y(Runnable runnable) {
        this.f16823a = runnable;
    }

    public static /* synthetic */ void a(y yVar, Lifecycle.State state, a0 a0Var, androidx.lifecycle.n nVar, Lifecycle.Event event) {
        yVar.getClass();
        if (event == Lifecycle.Event.d(state)) {
            yVar.c(a0Var);
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            yVar.j(a0Var);
        } else if (event == Lifecycle.Event.b(state)) {
            yVar.f16824b.remove(a0Var);
            yVar.f16823a.run();
        }
    }

    public static /* synthetic */ void b(y yVar, a0 a0Var, androidx.lifecycle.n nVar, Lifecycle.Event event) {
        yVar.getClass();
        if (event == Lifecycle.Event.ON_DESTROY) {
            yVar.j(a0Var);
        }
    }

    public void c(a0 a0Var) {
        this.f16824b.add(a0Var);
        this.f16823a.run();
    }

    public void d(final a0 a0Var, androidx.lifecycle.n nVar) {
        c(a0Var);
        Lifecycle lifecycle = nVar.getLifecycle();
        a aVar = (a) this.f16825c.remove(a0Var);
        if (aVar != null) {
            aVar.a();
        }
        this.f16825c.put(a0Var, new a(lifecycle, new androidx.lifecycle.l() { // from class: q0.x
            @Override // androidx.lifecycle.l
            public final void d(androidx.lifecycle.n nVar2, Lifecycle.Event event) {
                y.b(this.f16792a, a0Var, nVar2, event);
            }
        }));
    }

    public void e(final a0 a0Var, androidx.lifecycle.n nVar, final Lifecycle.State state) {
        Lifecycle lifecycle = nVar.getLifecycle();
        a aVar = (a) this.f16825c.remove(a0Var);
        if (aVar != null) {
            aVar.a();
        }
        this.f16825c.put(a0Var, new a(lifecycle, new androidx.lifecycle.l() { // from class: q0.w
            @Override // androidx.lifecycle.l
            public final void d(androidx.lifecycle.n nVar2, Lifecycle.Event event) {
                y.a(this.f16784a, state, a0Var, nVar2, event);
            }
        }));
    }

    public void f(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f16824b.iterator();
        while (it.hasNext()) {
            ((a0) it.next()).c(menu, menuInflater);
        }
    }

    public void g(Menu menu) {
        Iterator it = this.f16824b.iterator();
        while (it.hasNext()) {
            ((a0) it.next()).b(menu);
        }
    }

    public boolean h(MenuItem menuItem) {
        Iterator it = this.f16824b.iterator();
        while (it.hasNext()) {
            if (((a0) it.next()).a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void i(Menu menu) {
        Iterator it = this.f16824b.iterator();
        while (it.hasNext()) {
            ((a0) it.next()).d(menu);
        }
    }

    public void j(a0 a0Var) {
        this.f16824b.remove(a0Var);
        a aVar = (a) this.f16825c.remove(a0Var);
        if (aVar != null) {
            aVar.a();
        }
        this.f16823a.run();
    }
}
