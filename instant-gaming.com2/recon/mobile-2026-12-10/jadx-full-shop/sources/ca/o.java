package ca;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.EventBusException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f6583d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a[] f6584e = new a[4];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f6585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6587c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f6588a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map f6589b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map f6590c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final StringBuilder f6591d = new StringBuilder(128);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Class f6592e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Class f6593f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f6594g;

        a() {
        }

        private boolean b(Method method, Class cls) {
            this.f6591d.setLength(0);
            this.f6591d.append(method.getName());
            StringBuilder sb = this.f6591d;
            sb.append('>');
            sb.append(cls.getName());
            String string = this.f6591d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class cls2 = (Class) this.f6590c.put(string, declaringClass);
            if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f6590c.put(string, cls2);
            return false;
        }

        boolean a(Method method, Class cls) {
            Object objPut = this.f6589b.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!b((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.f6589b.put(cls, this);
            }
            return b(method, cls);
        }

        void c(Class cls) {
            this.f6593f = cls;
            this.f6592e = cls;
            this.f6594g = false;
        }

        void d() {
            if (this.f6594g) {
                this.f6593f = null;
                return;
            }
            Class superclass = this.f6593f.getSuperclass();
            this.f6593f = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f6593f = null;
            }
        }

        void e() {
            this.f6588a.clear();
            this.f6589b.clear();
            this.f6590c.clear();
            this.f6591d.setLength(0);
            this.f6592e = null;
            this.f6593f = null;
            this.f6594g = false;
        }
    }

    o(List list, boolean z10, boolean z11) {
        this.f6585a = list;
        this.f6586b = z10;
        this.f6587c = z11;
    }

    private List b(Class cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f6593f != null) {
            f(aVarG);
            d(aVarG);
            aVarG.d();
        }
        return e(aVarG);
    }

    private List c(Class cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f6593f != null) {
            d(aVarG);
            aVarG.d();
        }
        return e(aVarG);
    }

    private void d(a aVar) {
        Method[] methods;
        try {
            try {
                methods = aVar.f6593f.getDeclaredMethods();
            } catch (Throwable unused) {
                methods = aVar.f6593f.getMethods();
                aVar.f6594g = true;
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
                                aVar.f6588a.add(new n(method, cls, lVar.threadMode(), lVar.priority(), lVar.sticky()));
                            }
                        }
                    } else if (this.f6586b && method.isAnnotationPresent(l.class)) {
                        throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                    }
                } else if (this.f6586b && method.isAnnotationPresent(l.class)) {
                    throw new EventBusException((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
                }
            }
        } catch (LinkageError e10) {
            String str = "Could not inspect methods of " + aVar.f6593f.getName();
            throw new EventBusException(this.f6587c ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e10);
        }
    }

    private List e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f6588a);
        aVar.e();
        synchronized (f6584e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f6584e;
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
        List list = this.f6585a;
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
        synchronized (f6584e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f6584e;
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
        Map map = f6583d;
        List list = (List) map.get(cls);
        if (list != null) {
            return list;
        }
        List listC = this.f6587c ? c(cls) : b(cls);
        if (!listC.isEmpty()) {
            map.put(cls, listC);
            return listC;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
