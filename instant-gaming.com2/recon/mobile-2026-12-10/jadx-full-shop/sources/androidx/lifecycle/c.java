package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static c f3878c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f3879a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f3880b = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f3881a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map f3882b;

        a(Map map) {
            this.f3882b = map;
            for (Map.Entry entry : map.entrySet()) {
                Lifecycle.Event event = (Lifecycle.Event) entry.getValue();
                List arrayList = (List) this.f3881a.get(event);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f3881a.put(event, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        private static void b(List list, n nVar, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((b) list.get(size)).a(nVar, event, obj);
                }
            }
        }

        void a(n nVar, Lifecycle.Event event, Object obj) {
            b((List) this.f3881a.get(event), nVar, event, obj);
            b((List) this.f3881a.get(Lifecycle.Event.ON_ANY), nVar, event, obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f3883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f3884b;

        b(int i10, Method method) {
            this.f3883a = i10;
            this.f3884b = method;
            method.setAccessible(true);
        }

        void a(n nVar, Lifecycle.Event event, Object obj) {
            try {
                int i10 = this.f3883a;
                if (i10 == 0) {
                    this.f3884b.invoke(obj, null);
                } else if (i10 == 1) {
                    this.f3884b.invoke(obj, nVar);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.f3884b.invoke(obj, nVar, event);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f3883a == bVar.f3883a && this.f3884b.getName().equals(bVar.f3884b.getName());
        }

        public int hashCode() {
            return (this.f3883a * 31) + this.f3884b.getName().hashCode();
        }
    }

    c() {
    }

    private a a(Class cls, Method[] methodArr) {
        int i10;
        a aVarC;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f3882b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).f3882b.entrySet()) {
                e(map, (b) entry.getKey(), (Lifecycle.Event) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            x xVar = (x) method.getAnnotation(x.class);
            if (xVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!n.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                Lifecycle.Event eventValue = xVar.value();
                if (parameterTypes.length > 1) {
                    if (!Lifecycle.Event.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (eventValue != Lifecycle.Event.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new b(i10, method), eventValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        this.f3879a.put(cls, aVar);
        this.f3880b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    private Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    private void e(Map map, b bVar, Lifecycle.Event event, Class cls) {
        Lifecycle.Event event2 = (Lifecycle.Event) map.get(bVar);
        if (event2 == null || event == event2) {
            if (event2 == null) {
                map.put(bVar, event);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f3884b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
    }

    a c(Class cls) {
        a aVar = (a) this.f3879a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class cls) {
        Boolean bool = (Boolean) this.f3880b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((x) method.getAnnotation(x.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f3880b.put(cls, Boolean.FALSE);
        return false;
    }
}
