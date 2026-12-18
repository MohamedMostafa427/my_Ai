package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList f3856a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FragmentManager f3857b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final FragmentManager.k f3858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f3859b;

        a(FragmentManager.k kVar, boolean z10) {
            this.f3858a = kVar;
            this.f3859b = z10;
        }
    }

    w(FragmentManager fragmentManager) {
        this.f3857b = fragmentManager;
    }

    void a(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().a(fragment, bundle, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentActivityCreated(this.f3857b, fragment, bundle);
            }
        }
    }

    void b(Fragment fragment, boolean z10) {
        Context contextF = this.f3857b.u0().f();
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().b(fragment, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentAttached(this.f3857b, fragment, contextF);
            }
        }
    }

    void c(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().c(fragment, bundle, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentCreated(this.f3857b, fragment, bundle);
            }
        }
    }

    void d(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().d(fragment, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentDestroyed(this.f3857b, fragment);
            }
        }
    }

    void e(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().e(fragment, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentDetached(this.f3857b, fragment);
            }
        }
    }

    void f(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().f(fragment, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentPaused(this.f3857b, fragment);
            }
        }
    }

    void g(Fragment fragment, boolean z10) {
        Context contextF = this.f3857b.u0().f();
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().g(fragment, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentPreAttached(this.f3857b, fragment, contextF);
            }
        }
    }

    void h(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().h(fragment, bundle, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentPreCreated(this.f3857b, fragment, bundle);
            }
        }
    }

    void i(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().i(fragment, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentResumed(this.f3857b, fragment);
            }
        }
    }

    void j(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().j(fragment, bundle, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentSaveInstanceState(this.f3857b, fragment, bundle);
            }
        }
    }

    void k(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().k(fragment, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentStarted(this.f3857b, fragment);
            }
        }
    }

    void l(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().l(fragment, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentStopped(this.f3857b, fragment);
            }
        }
    }

    void m(Fragment fragment, View view, Bundle bundle, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().m(fragment, view, bundle, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentViewCreated(this.f3857b, fragment, view, bundle);
            }
        }
    }

    void n(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3857b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().n(fragment, true);
        }
        for (a aVar : this.f3856a) {
            if (!z10 || aVar.f3859b) {
                aVar.f3858a.onFragmentViewDestroyed(this.f3857b, fragment);
            }
        }
    }

    public void o(FragmentManager.k kVar, boolean z10) {
        this.f3856a.add(new a(kVar, z10));
    }

    public void p(FragmentManager.k kVar) {
        synchronized (this.f3856a) {
            try {
                int size = this.f3856a.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((a) this.f3856a.get(i10)).f3858a == kVar) {
                        this.f3856a.remove(i10);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
