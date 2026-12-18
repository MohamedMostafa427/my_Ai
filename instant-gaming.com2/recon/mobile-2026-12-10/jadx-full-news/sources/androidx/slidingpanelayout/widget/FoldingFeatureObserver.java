package androidx.slidingpanelayout.widget;

import android.app.Activity;
import androidx.window.layout.p;
import androidx.window.layout.u;
import androidx.window.layout.x;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.i;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.u1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class FoldingFeatureObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f4859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f4860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u1 f4861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f4862d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void a(p pVar);
    }

    public FoldingFeatureObserver(u windowInfoTracker, Executor executor) {
        k.f(windowInfoTracker, "windowInfoTracker");
        k.f(executor, "executor");
        this.f4859a = windowInfoTracker;
        this.f4860b = executor;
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
        } while (!(((androidx.window.layout.k) next) instanceof p));
        if (next instanceof p) {
            return (p) next;
        }
        return null;
    }

    public final void e(Activity activity) {
        k.f(activity, "activity");
        u1 u1Var = this.f4861c;
        if (u1Var != null) {
            u1.a.a(u1Var, null, 1, null);
        }
        this.f4861c = i.d(m0.a(n1.b(this.f4860b)), null, null, new FoldingFeatureObserver$registerLayoutStateChangeCallback$1(this, activity, null), 3, null);
    }

    public final void f(a onFoldingFeatureChangeListener) {
        k.f(onFoldingFeatureChangeListener, "onFoldingFeatureChangeListener");
        this.f4862d = onFoldingFeatureChangeListener;
    }

    public final void g() {
        u1 u1Var = this.f4861c;
        if (u1Var == null) {
            return;
        }
        u1.a.a(u1Var, null, 1, null);
    }
}
