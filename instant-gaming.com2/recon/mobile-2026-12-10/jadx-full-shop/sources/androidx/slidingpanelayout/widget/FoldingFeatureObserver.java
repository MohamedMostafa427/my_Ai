package androidx.slidingpanelayout.widget;

import android.app.Activity;
import androidx.window.layout.k;
import androidx.window.layout.p;
import androidx.window.layout.u;
import androidx.window.layout.x;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.i;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.u1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class FoldingFeatureObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f4854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f4855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u1 f4856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f4857d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void a(p pVar);
    }

    public FoldingFeatureObserver(u windowInfoTracker, Executor executor) {
        j.f(windowInfoTracker, "windowInfoTracker");
        j.f(executor, "executor");
        this.f4854a = windowInfoTracker;
        this.f4855b = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p d(x xVar) {
        Object next;
        Iterator it = xVar.a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((k) next) instanceof p));
        if (next instanceof p) {
            return (p) next;
        }
        return null;
    }

    public final void e(Activity activity) {
        j.f(activity, "activity");
        u1 u1Var = this.f4856c;
        if (u1Var != null) {
            u1.a.a(u1Var, null, 1, null);
        }
        this.f4856c = i.d(m0.a(n1.b(this.f4855b)), null, null, new FoldingFeatureObserver$registerLayoutStateChangeCallback$1(this, activity, null), 3, null);
    }

    public final void f(a onFoldingFeatureChangeListener) {
        j.f(onFoldingFeatureChangeListener, "onFoldingFeatureChangeListener");
        this.f4857d = onFoldingFeatureChangeListener;
    }

    public final void g() {
        u1 u1Var = this.f4856c;
        if (u1Var == null) {
            return;
        }
        u1.a.a(u1Var, null, 1, null);
    }
}
