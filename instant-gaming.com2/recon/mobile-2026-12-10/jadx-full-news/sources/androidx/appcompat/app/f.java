package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c f674a = new c(new d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f675c = -100;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static l0.i f676e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static l0.i f677h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Boolean f678i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f679j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final androidx.collection.b f680k = new androidx.collection.b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Object f681l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f682m = new Object();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f683a = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Queue f684c = new ArrayDeque();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Executor f685e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Runnable f686h;

        c(Executor executor) {
            this.f685e = executor;
        }

        public static /* synthetic */ void a(c cVar, Runnable runnable) {
            cVar.getClass();
            try {
                runnable.run();
            } finally {
                cVar.b();
            }
        }

        protected void b() {
            synchronized (this.f683a) {
                try {
                    Runnable runnable = (Runnable) this.f684c.poll();
                    this.f686h = runnable;
                    if (runnable != null) {
                        this.f685e.execute(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f683a) {
                try {
                    this.f684c.add(new Runnable() { // from class: androidx.appcompat.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.c.a(this.f687a, runnable);
                        }
                    });
                    if (this.f686h == null) {
                        b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class d implements Executor {
        d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    f() {
    }

    static void D(f fVar) {
        synchronized (f681l) {
            E(fVar);
        }
    }

    private static void E(f fVar) {
        synchronized (f681l) {
            try {
                Iterator it = f680k.iterator();
                while (it.hasNext()) {
                    f fVar2 = (f) ((WeakReference) it.next()).get();
                    if (fVar2 == fVar || fVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void N(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (k().e()) {
                    String strB = androidx.core.app.e.b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.b(systemService, a.a(strB));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    static void O(final Context context) {
        if (u(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f679j) {
                    return;
                }
                f674a.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.c(context);
                    }
                });
                return;
            }
            synchronized (f682m) {
                try {
                    l0.i iVar = f676e;
                    if (iVar == null) {
                        if (f677h == null) {
                            f677h = l0.i.b(androidx.core.app.e.b(context));
                        }
                        if (f677h.e()) {
                        } else {
                            f676e = f677h;
                        }
                    } else if (!iVar.equals(f677h)) {
                        l0.i iVar2 = f676e;
                        f677h = iVar2;
                        androidx.core.app.e.a(context, iVar2.g());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        N(context);
        f679j = true;
    }

    static void d(f fVar) {
        synchronized (f681l) {
            E(fVar);
            f680k.add(new WeakReference(fVar));
        }
    }

    public static f h(Activity activity, androidx.appcompat.app.d dVar) {
        return new AppCompatDelegateImpl(activity, dVar);
    }

    public static f i(Dialog dialog, androidx.appcompat.app.d dVar) {
        return new AppCompatDelegateImpl(dialog, dVar);
    }

    public static l0.i k() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objO = o();
            if (objO != null) {
                return l0.i.h(b.a(objO));
            }
        } else {
            l0.i iVar = f676e;
            if (iVar != null) {
                return iVar;
            }
        }
        return l0.i.d();
    }

    public static int m() {
        return f675c;
    }

    static Object o() {
        Context contextL;
        Iterator it = f680k.iterator();
        while (it.hasNext()) {
            f fVar = (f) ((WeakReference) it.next()).get();
            if (fVar != null && (contextL = fVar.l()) != null) {
                return contextL.getSystemService("locale");
            }
        }
        return null;
    }

    static l0.i q() {
        return f676e;
    }

    static boolean u(Context context) {
        if (f678i == null) {
            try {
                Bundle bundle = q.a(context).metaData;
                if (bundle != null) {
                    f678i = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f678i = Boolean.FALSE;
            }
        }
        return f678i.booleanValue();
    }

    public abstract void A(Bundle bundle);

    public abstract void B();

    public abstract void C();

    public abstract boolean F(int i10);

    public abstract void G(int i10);

    public abstract void H(View view);

    public abstract void I(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void K(Toolbar toolbar);

    public abstract void L(int i10);

    public abstract void M(CharSequence charSequence);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public Context g(Context context) {
        f(context);
        return context;
    }

    public abstract View j(int i10);

    public abstract Context l();

    public abstract int n();

    public abstract MenuInflater p();

    public abstract androidx.appcompat.app.a r();

    public abstract void s();

    public abstract void t();

    public abstract void v(Configuration configuration);

    public abstract void w(Bundle bundle);

    public abstract void x();

    public abstract void y(Bundle bundle);

    public abstract void z();

    public void J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public void f(Context context) {
    }
}
