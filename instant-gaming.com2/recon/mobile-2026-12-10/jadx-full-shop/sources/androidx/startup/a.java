package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import d2.b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f4901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f4902e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f4905c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f4904b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f4903a = new HashMap();

    a(Context context) {
        this.f4905c = context.getApplicationContext();
    }

    private Object d(Class cls, Set set) {
        Object objA;
        if (e2.a.h()) {
            try {
                e2.a.c(cls.getSimpleName());
            } catch (Throwable th) {
                e2.a.f();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f4903a.containsKey(cls)) {
            objA = this.f4903a.get(cls);
        } else {
            set.add(cls);
            try {
                d2.a aVar = (d2.a) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listDependencies = aVar.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class cls2 : listDependencies) {
                        if (!this.f4903a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                objA = aVar.a(this.f4905c);
                set.remove(cls);
                this.f4903a.put(cls, objA);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        e2.a.f();
        return objA;
    }

    public static a e(Context context) {
        if (f4901d == null) {
            synchronized (f4902e) {
                try {
                    if (f4901d == null) {
                        f4901d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f4901d;
    }

    void a() {
        try {
            try {
                e2.a.c("Startup");
                b(this.f4905c.getPackageManager().getProviderInfo(new ComponentName(this.f4905c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                e2.a.f();
            } catch (PackageManager.NameNotFoundException e10) {
                throw new StartupException(e10);
            }
        } catch (Throwable th) {
            e2.a.f();
            throw th;
        }
    }

    void b(Bundle bundle) {
        String string = this.f4905c.getString(b.f13030a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (d2.a.class.isAssignableFrom(cls)) {
                            this.f4904b.add(cls);
                        }
                    }
                }
                Iterator it = this.f4904b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new StartupException(e10);
            }
        }
    }

    Object c(Class cls) {
        Object objD;
        synchronized (f4902e) {
            try {
                objD = this.f4903a.get(cls);
                if (objD == null) {
                    objD = d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objD;
    }

    public Object f(Class cls) {
        return c(cls);
    }

    public boolean g(Class cls) {
        return this.f4904b.contains(cls);
    }
}
