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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f4906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f4907e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f4910c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f4909b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f4908a = new HashMap();

    a(Context context) {
        this.f4910c = context.getApplicationContext();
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
        if (this.f4908a.containsKey(cls)) {
            objA = this.f4908a.get(cls);
        } else {
            set.add(cls);
            try {
                d2.a aVar = (d2.a) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listDependencies = aVar.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class cls2 : listDependencies) {
                        if (!this.f4908a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                objA = aVar.a(this.f4910c);
                set.remove(cls);
                this.f4908a.put(cls, objA);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        e2.a.f();
        return objA;
    }

    public static a e(Context context) {
        if (f4906d == null) {
            synchronized (f4907e) {
                try {
                    if (f4906d == null) {
                        f4906d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f4906d;
    }

    void a() {
        try {
            try {
                e2.a.c("Startup");
                b(this.f4910c.getPackageManager().getProviderInfo(new ComponentName(this.f4910c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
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
        String string = this.f4910c.getString(b.f13013a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (d2.a.class.isAssignableFrom(cls)) {
                            this.f4909b.add(cls);
                        }
                    }
                }
                Iterator it = this.f4909b.iterator();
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
        synchronized (f4907e) {
            try {
                objD = this.f4908a.get(cls);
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
        return this.f4909b.contains(cls);
    }
}
