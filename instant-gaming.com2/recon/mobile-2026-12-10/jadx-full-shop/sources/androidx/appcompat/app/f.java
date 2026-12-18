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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c f669a = new c(new d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f670c = -100;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static l0.i f671e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static l0.i f672h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Boolean f673i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f674j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final androidx.collection.b f675k = new androidx.collection.b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Object f676l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f677m = new Object();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f678a = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Queue f679c = new ArrayDeque();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Executor f680e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Runnable f681h;

        c(Executor executor) {
            this.f680e = executor;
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
            synchronized (this.f678a) {
                try {
                    Runnable runnable = (Runnable) this.f679c.poll();
                    this.f681h = runnable;
                    if (runnable != null) {
                        this.f680e.execute(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f678a) {
                try {
                    this.f679c.add(new Runnable() { // from class: androidx.appcompat.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.c.a(this.f682a, runnable);
                        }
                    });
                    if (this.f681h == null) {
                        b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        synchronized (f676l) {
            E(fVar);
        }
    }

    private static void E(f fVar) {
        synchronized (f676l) {
            try {
                Iterator it = f675k.iterator();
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
                if (f674j) {
                    return;
                }
                f669a.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.c(context);
                    }
                });
                return;
            }
            synchronized (f677m) {
                try {
                    l0.i iVar = f671e;
                    if (iVar == null) {
                        if (f672h == null) {
                            f672h = l0.i.b(androidx.core.app.e.b(context));
                        }
                        if (f672h.e()) {
                        } else {
                            f671e = f672h;
                        }
                    } else if (!iVar.equals(f672h)) {
                        l0.i iVar2 = f671e;
                        f672h = iVar2;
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
        f674j = true;
    }

    static void d(f fVar) {
        synchronized (f676l) {
            E(fVar);
            f675k.add(new WeakReference(fVar));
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
            l0.i iVar = f671e;
            if (iVar != null) {
                return iVar;
            }
        }
        return l0.i.d();
    }

    public static int m() {
        return f670c;
    }

    static Object o() {
        Context contextL;
        Iterator it = f675k.iterator();
        while (it.hasNext()) {
            f fVar = (f) ((WeakReference) it.next()).get();
            if (fVar != null && (contextL = fVar.l()) != null) {
                return contextL.getSystemService("locale");
            }
        }
        return null;
    }

    static l0.i q() {
        return f671e;
    }

    static boolean u(Context context) {
        if (f673i == null) {
            try {
                Bundle bundle = q.a(context).metaData;
                if (bundle != null) {
                    f673i = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f673i = Boolean.FALSE;
            }
        }
        return f673i.booleanValue();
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
