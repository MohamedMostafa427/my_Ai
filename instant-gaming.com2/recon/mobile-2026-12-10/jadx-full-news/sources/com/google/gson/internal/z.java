package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f12446a = c();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f12447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f12448c;

        a(Method method, Object obj) {
            this.f12447b = method;
            this.f12448c = obj;
        }

        @Override // com.google.gson.internal.z
        public Object d(Class cls) {
            z.b(cls);
            return this.f12447b.invoke(this.f12448c, cls);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f12449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f12450c;

        b(Method method, int i10) {
            this.f12449b = method;
            this.f12450c = i10;
        }

        @Override // com.google.gson.internal.z
        public Object d(Class cls) {
            z.b(cls);
            return this.f12449b.invoke(null, cls, Integer.valueOf(this.f12450c));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f12451b;

        c(Method method) {
            this.f12451b = method;
        }

        @Override // com.google.gson.internal.z
        public Object d(Class cls) {
            z.b(cls);
            return this.f12451b.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d extends z {
        d() {
        }

        @Override // com.google.gson.internal.z
        public Object d(Class cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Class cls) {
        String strF = n.f(cls);
        if (strF == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + strF);
    }

    private static z c() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    return new d();
                }
            } catch (Exception unused2) {
                Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod.setAccessible(true);
                return new c(declaredMethod);
            }
        } catch (Exception unused3) {
            Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
            declaredMethod2.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
            Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
            declaredMethod3.setAccessible(true);
            return new b(declaredMethod3, iIntValue);
        }
    }

    public abstract Object d(Class cls);
}
