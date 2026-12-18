package ca;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.EventBusException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f6570d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a[] f6571e = new a[4];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f6572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6574c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f6575a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map f6576b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map f6577c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final StringBuilder f6578d = new StringBuilder(128);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Class f6579e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Class f6580f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f6581g;

        a() {
        }

        private boolean b(Method method, Class cls) {
            this.f6578d.setLength(0);
            this.f6578d.append(method.getName());
            StringBuilder sb = this.f6578d;
            sb.append('>');
            sb.append(cls.getName());
            String string = this.f6578d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class cls2 = (Class) this.f6577c.put(string, declaringClass);
            if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f6577c.put(string, cls2);
            return false;
        }

        boolean a(Method method, Class cls) {
            Object objPut = this.f6576b.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!b((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.f6576b.put(cls, this);
            }
            return b(method, cls);
        }

        void c(Class cls) {
            this.f6580f = cls;
            this.f6579e = cls;
            this.f6581g = false;
        }

        void d() {
            if (this.f6581g) {
                this.f6580f = null;
                return;
            }
            Class superclass = this.f6580f.getSuperclass();
            this.f6580f = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f6580f = null;
            }
        }

        void e() {
            this.f6575a.clear();
            this.f6576b.clear();
            this.f6577c.clear();
            this.f6578d.setLength(0);
            this.f6579e = null;
            this.f6580f = null;
            this.f6581g = false;
        }
    }

    o(List list, boolean z10, boolean z11) {
        this.f6572a = list;
        this.f6573b = z10;
        this.f6574c = z11;
    }

    private List b(Class cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f6580f != null) {
            f(aVarG);
            d(aVarG);
            aVarG.d();
        }
        return e(aVarG);
    }

    private List c(Class cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f6580f != null) {
            d(aVarG);
            aVarG.d();
        }
        return e(aVarG);
    }

    private void d(a aVar) {
        Method[] methods;
        try {
            try {
                methods = aVar.f6580f.getDeclaredMethods();
            } catch (Throwable unused) {
                methods = aVar.f6580f.getMethods();
                aVar.f6581g = true;
            }
            for (Method method : methods) {
                int modifiers = method.getModifiers();
                if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1) {
                        l lVar = (l) method.getAnnotation(l.class);
                        if (lVar != null) {
                            Class<?> cls = parameterTypes[0];
                            if (aVar.a(method, cls)) {
                                aVar.f6575a.add(new n(method, cls, lVar.threadMode(), lVar.priority(), lVar.sticky()));
                            }
                        }
                    } else if (this.f6573b && method.isAnnotationPresent(l.class)) {
                        throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                    }
                } else if (this.f6573b && method.isAnnotationPresent(l.class)) {
                    throw new EventBusException((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
                }
            }
        } catch (LinkageError e10) {
            String str = "Could not inspect methods of " + aVar.f6580f.getName();
            throw new EventBusException(this.f6574c ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e10);
        }
    }

    private List e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f6575a);
        aVar.e();
        synchronized (f6571e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f6571e;
                    if (aVarArr[i10] == null) {
                        aVarArr[i10] = aVar;
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    private ea.a f(a aVar) {
        aVar.getClass();
        List list = this.f6572a;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                android.support.v4.media.a.a(it.next());
                throw null;
            }
        }
        return null;
    }

    private a g() {
        synchronized (f6571e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f6571e;
                    a aVar = aVarArr[i10];
                    if (aVar != null) {
                        aVarArr[i10] = null;
                        return aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new a();
        }
    }

    List a(Class cls) {
        Map map = f6570d;
        List list = (List) map.get(cls);
        if (list != null) {
            return list;
        }
        List listC = this.f6574c ? c(cls) : b(cls);
        if (!listC.isEmpty()) {
            map.put(cls, listC);
            return listC;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
