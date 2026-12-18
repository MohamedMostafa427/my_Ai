package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f3950a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f3951b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f3952c = new HashMap();

    private s() {
    }

    private final h a(Constructor constructor, Object obj) {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            kotlin.jvm.internal.j.c(objNewInstance);
            android.support.v4.media.a.a(objNewInstance);
            return null;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    private final Constructor b(Class cls) {
        try {
            Package r10 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r10 != null ? r10.getName() : "";
            kotlin.jvm.internal.j.c(name);
            if (name.length() != 0) {
                kotlin.jvm.internal.j.c(canonicalName);
                canonicalName = canonicalName.substring(name.length() + 1);
                kotlin.jvm.internal.j.e(canonicalName, "substring(...)");
            }
            kotlin.jvm.internal.j.c(canonicalName);
            String strC = c(canonicalName);
            if (name.length() != 0) {
                strC = name + '.' + strC;
            }
            Class<?> cls2 = Class.forName(strC);
            kotlin.jvm.internal.j.d(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static final String c(String className) {
        kotlin.jvm.internal.j.f(className, "className");
        return kotlin.text.f.H(className, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    private final int d(Class cls) {
        Map map = f3951b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(cls);
        map.put(cls, Integer.valueOf(iG));
        return iG;
    }

    private final boolean e(Class cls) {
        return cls != null && m.class.isAssignableFrom(cls);
    }

    public static final l f(Object object) {
        kotlin.jvm.internal.j.f(object, "object");
        boolean z10 = object instanceof l;
        boolean z11 = object instanceof e;
        if (z10 && z11) {
            return new f((e) object, (l) object);
        }
        if (z11) {
            return new f((e) object, null);
        }
        if (z10) {
            return (l) object;
        }
        Class<?> cls = object.getClass();
        s sVar = f3950a;
        if (sVar.d(cls) != 2) {
            return new a0(object);
        }
        Object obj = f3952c.get(cls);
        kotlin.jvm.internal.j.c(obj);
        List list = (List) obj;
        if (list.size() == 1) {
            sVar.a((Constructor) list.get(0), object);
            return new n0(null);
        }
        int size = list.size();
        h[] hVarArr = new h[size];
        for (int i10 = 0; i10 < size; i10++) {
            f3950a.a((Constructor) list.get(i10), object);
            hVarArr[i10] = null;
        }
        return new d(hVarArr);
    }

    private final int g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorB = b(cls);
        if (constructorB != null) {
            f3952c.put(cls, kotlin.collections.k.e(constructorB));
            return 2;
        }
        if (c.f3878c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            kotlin.jvm.internal.j.c(superclass);
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = f3952c.get(superclass);
            kotlin.jvm.internal.j.c(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Iterator itA = kotlin.jvm.internal.b.a(cls.getInterfaces());
        while (itA.hasNext()) {
            Class cls2 = (Class) itA.next();
            if (e(cls2)) {
                kotlin.jvm.internal.j.c(cls2);
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f3952c.get(cls2);
                kotlin.jvm.internal.j.c(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f3952c.put(cls, arrayList);
        return 2;
    }
}
