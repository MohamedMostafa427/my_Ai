package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f12460a = c();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f12461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f12462c;

        a(Method method, Object obj) {
            this.f12461b = method;
            this.f12462c = obj;
        }

        @Override // com.google.gson.internal.z
        public Object d(Class cls) {
            z.b(cls);
            return this.f12461b.invoke(this.f12462c, cls);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f12463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f12464c;

        b(Method method, int i10) {
            this.f12463b = method;
            this.f12464c = i10;
        }

        @Override // com.google.gson.internal.z
        public Object d(Class cls) {
            z.b(cls);
            return this.f12463b.invoke(null, cls, Integer.valueOf(this.f12464c));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c extends z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f12465b;

        c(Method method) {
            this.f12465b = method;
        }

        @Override // com.google.gson.internal.z
        public Object d(Class cls) {
            z.b(cls);
            return this.f12465b.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
