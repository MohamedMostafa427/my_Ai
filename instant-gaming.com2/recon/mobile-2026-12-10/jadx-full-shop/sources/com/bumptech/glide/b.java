package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import androidx.fragment.app.p;
import i3.o;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p3.k;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile b f6629o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile boolean f6630p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.h f6631a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x2.d f6632c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y2.h f6633e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f6634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final x2.b f6635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final o f6636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final i3.c f6637k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final a f6639m;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f6638l = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MemoryCategory f6640n = MemoryCategory.NORMAL;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        l3.e build();
    }

    b(Context context, com.bumptech.glide.load.engine.h hVar, y2.h hVar2, x2.d dVar, x2.b bVar, o oVar, i3.c cVar, int i10, a aVar, Map map, List list, List list2, j3.a aVar2, e eVar) {
        this.f6631a = hVar;
        this.f6632c = dVar;
        this.f6635i = bVar;
        this.f6633e = hVar2;
        this.f6636j = oVar;
        this.f6637k = cVar;
        this.f6639m = aVar;
        this.f6634h = new d(context, bVar, f.d(this, list2, aVar2), new m3.b(), aVar, map, list, hVar, eVar, i10);
    }

    static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f6630p) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f6630p = true;
        try {
            m(context, generatedAppGlideModule);
        } finally {
            f6630p = false;
        }
    }

    public static b c(Context context) {
        if (f6629o == null) {
            GeneratedAppGlideModule generatedAppGlideModuleD = d(context.getApplicationContext());
            synchronized (b.class) {
                try {
                    if (f6629o == null) {
                        a(context, generatedAppGlideModuleD);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f6629o;
    }

    private static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (IllegalAccessException e10) {
            q(e10);
            return null;
        } catch (InstantiationException e11) {
            q(e11);
            return null;
        } catch (NoSuchMethodException e12) {
            q(e12);
            return null;
        } catch (InvocationTargetException e13) {
            q(e13);
            return null;
        }
    }

    private static o l(Context context) {
        k.f(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    private static void m(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new c(), generatedAppGlideModule);
    }

    private static void n(Context context, c cVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List listB = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listB = new j3.d(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            generatedAppGlideModule.d();
            Iterator it = listB.iterator();
            if (it.hasNext()) {
                android.support.v4.media.a.a(it.next());
                throw null;
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = listB.iterator();
            if (it2.hasNext()) {
                android.support.v4.media.a.a(it2.next());
                throw null;
            }
        }
        cVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator it3 = listB.iterator();
        if (it3.hasNext()) {
            android.support.v4.media.a.a(it3.next());
            throw null;
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, cVar);
        }
        b bVarA = cVar.a(applicationContext, listB, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(bVarA);
        f6629o = bVarA;
    }

    private static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static h t(Context context) {
        return l(context).d(context);
    }

    public static h u(p pVar) {
        return l(pVar).e(pVar);
    }

    public void b() {
        l.b();
        this.f6633e.b();
        this.f6632c.b();
        this.f6635i.b();
    }

    public x2.b e() {
        return this.f6635i;
    }

    public x2.d f() {
        return this.f6632c;
    }

    i3.c g() {
        return this.f6637k;
    }

    public Context h() {
        return this.f6634h.getBaseContext();
    }

    d i() {
        return this.f6634h;
    }

    public Registry j() {
        return this.f6634h.h();
    }

    public o k() {
        return this.f6636j;
    }

    void o(h hVar) {
        synchronized (this.f6638l) {
            try {
                if (this.f6638l.contains(hVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f6638l.add(hVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        r(i10);
    }

    boolean p(m3.d dVar) {
        synchronized (this.f6638l) {
            try {
                Iterator it = this.f6638l.iterator();
                while (it.hasNext()) {
                    if (((h) it.next()).v(dVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(int i10) {
        l.b();
        synchronized (this.f6638l) {
            try {
                Iterator it = this.f6638l.iterator();
                while (it.hasNext()) {
                    ((h) it.next()).onTrimMemory(i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6633e.a(i10);
        this.f6632c.a(i10);
        this.f6635i.a(i10);
    }

    void s(h hVar) {
        synchronized (this.f6638l) {
            try {
                if (!this.f6638l.contains(hVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f6638l.remove(hVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
