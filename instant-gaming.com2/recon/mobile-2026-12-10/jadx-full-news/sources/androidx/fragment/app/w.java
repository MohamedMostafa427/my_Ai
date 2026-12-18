package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList f3861a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FragmentManager f3862b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final FragmentManager.k f3863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f3864b;

        a(FragmentManager.k kVar, boolean z10) {
            this.f3863a = kVar;
            this.f3864b = z10;
        }
    }

    w(FragmentManager fragmentManager) {
        this.f3862b = fragmentManager;
    }

    void a(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().a(fragment, bundle, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentActivityCreated(this.f3862b, fragment, bundle);
            }
        }
    }

    void b(Fragment fragment, boolean z10) {
        Context contextF = this.f3862b.u0().f();
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().b(fragment, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentAttached(this.f3862b, fragment, contextF);
            }
        }
    }

    void c(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().c(fragment, bundle, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentCreated(this.f3862b, fragment, bundle);
            }
        }
    }

    void d(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().d(fragment, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentDestroyed(this.f3862b, fragment);
            }
        }
    }

    void e(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().e(fragment, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentDetached(this.f3862b, fragment);
            }
        }
    }

    void f(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().f(fragment, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentPaused(this.f3862b, fragment);
            }
        }
    }

    void g(Fragment fragment, boolean z10) {
        Context contextF = this.f3862b.u0().f();
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().g(fragment, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentPreAttached(this.f3862b, fragment, contextF);
            }
        }
    }

    void h(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().h(fragment, bundle, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentPreCreated(this.f3862b, fragment, bundle);
            }
        }
    }

    void i(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().i(fragment, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentResumed(this.f3862b, fragment);
            }
        }
    }

    void j(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().j(fragment, bundle, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentSaveInstanceState(this.f3862b, fragment, bundle);
            }
        }
    }

    void k(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().k(fragment, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentStarted(this.f3862b, fragment);
            }
        }
    }

    void l(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().l(fragment, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentStopped(this.f3862b, fragment);
            }
        }
    }

    void m(Fragment fragment, View view, Bundle bundle, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().m(fragment, view, bundle, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentViewCreated(this.f3862b, fragment, view, bundle);
            }
        }
    }

    void n(Fragment fragment, boolean z10) {
        Fragment fragmentX0 = this.f3862b.x0();
        if (fragmentX0 != null) {
            fragmentX0.getParentFragmentManager().w0().n(fragment, true);
        }
        for (a aVar : this.f3861a) {
            if (!z10 || aVar.f3864b) {
                aVar.f3863a.onFragmentViewDestroyed(this.f3862b, fragment);
            }
        }
    }

    public void o(FragmentManager.k kVar, boolean z10) {
        this.f3861a.add(new a(kVar, z10));
    }

    public void p(FragmentManager.k kVar) {
        synchronized (this.f3861a) {
            try {
                int size = this.f3861a.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((a) this.f3861a.get(i10)).f3863a == kVar) {
                        this.f3861a.remove(i10);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
