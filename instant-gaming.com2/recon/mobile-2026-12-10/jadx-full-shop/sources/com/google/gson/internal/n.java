package com.google.gson.internal;

import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f12415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f12417c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f12418a;

        a(String str) {
            this.f12418a = str;
        }

        @Override // com.google.gson.internal.t
        public Object a() {
            throw new JsonIOException(this.f12418a);
        }
    }

    public n(Map map, boolean z10, List list) {
        this.f12415a = map;
        this.f12416b = z10;
        this.f12417c = list;
    }

    public static /* synthetic */ Object a(Class cls) {
        try {
            return z.f12460a.d(cls);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e10);
        }
    }

    public static /* synthetic */ Object b(Type type) {
        if (!(type instanceof ParameterizedType)) {
            throw new JsonIOException("Invalid EnumMap type: " + type);
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return new EnumMap((Class) type2);
        }
        throw new JsonIOException("Invalid EnumMap type: " + type);
    }

    public static /* synthetic */ Map c() {
        return new LinkedTreeMap();
    }

    public static /* synthetic */ Object d(Type type) {
        if (!(type instanceof ParameterizedType)) {
            throw new JsonIOException("Invalid EnumSet type: " + type);
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return EnumSet.noneOf((Class) type2);
        }
        throw new JsonIOException("Invalid EnumSet type: " + type);
    }

    public static /* synthetic */ Object e(Constructor constructor) {
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e10) {
            throw i7.a.e(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Failed to invoke constructor '" + i7.a.c(constructor) + "' with no args", e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("Failed to invoke constructor '" + i7.a.c(constructor) + "' with no args", e12.getCause());
        }
    }

    static String f(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + y.a("r8-abstract-class");
    }

    private static boolean h(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return true;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        return actualTypeArguments.length != 0 && p.k(actualTypeArguments[0]) == String.class;
    }

    private static t i(Class cls) {
        if (cls.isAssignableFrom(ArrayList.class)) {
            return new t() { // from class: com.google.gson.internal.a
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return new ArrayList();
                }
            };
        }
        if (cls.isAssignableFrom(LinkedHashSet.class)) {
            return new t() { // from class: com.google.gson.internal.e
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return new LinkedHashSet();
                }
            };
        }
        if (cls.isAssignableFrom(TreeSet.class)) {
            return new t() { // from class: com.google.gson.internal.f
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return new TreeSet();
                }
            };
        }
        if (cls.isAssignableFrom(ArrayDeque.class)) {
            return new t() { // from class: com.google.gson.internal.g
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return new ArrayDeque();
                }
            };
        }
        return null;
    }

    private static t j(Class cls, ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResult) {
        String strP;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            final Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResult2 = ReflectionAccessFilter$FilterResult.ALLOW;
            if (reflectionAccessFilter$FilterResult == reflectionAccessFilter$FilterResult2 || (w.a(declaredConstructor, null) && (reflectionAccessFilter$FilterResult != ReflectionAccessFilter$FilterResult.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (reflectionAccessFilter$FilterResult != reflectionAccessFilter$FilterResult2 || (strP = i7.a.p(declaredConstructor)) == null) ? new t() { // from class: com.google.gson.internal.d
                    @Override // com.google.gson.internal.t
                    public final Object a() {
                        return n.e(declaredConstructor);
                    }
                } : new a(strP);
            }
            return new a("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private static t k(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return i(cls);
        }
        if (Map.class.isAssignableFrom(cls)) {
            return l(type, cls);
        }
        return null;
    }

    private static t l(Type type, Class cls) {
        if (cls.isAssignableFrom(LinkedTreeMap.class) && h(type)) {
            return new t() { // from class: com.google.gson.internal.k
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return n.c();
                }
            };
        }
        if (cls.isAssignableFrom(LinkedHashMap.class)) {
            return new t() { // from class: com.google.gson.internal.l
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return new LinkedHashMap();
                }
            };
        }
        if (cls.isAssignableFrom(TreeMap.class)) {
            return new t() { // from class: com.google.gson.internal.m
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return new TreeMap();
                }
            };
        }
        if (cls.isAssignableFrom(ConcurrentHashMap.class)) {
            return new t() { // from class: com.google.gson.internal.b
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return new ConcurrentHashMap();
                }
            };
        }
        if (cls.isAssignableFrom(ConcurrentSkipListMap.class)) {
            return new t() { // from class: com.google.gson.internal.c
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return new ConcurrentSkipListMap();
                }
            };
        }
        return null;
    }

    private static t m(final Type type, Class cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new t() { // from class: com.google.gson.internal.i
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return n.d(type);
                }
            };
        }
        if (cls == EnumMap.class) {
            return new t() { // from class: com.google.gson.internal.j
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return n.b(type);
                }
            };
        }
        return null;
    }

    private t n(final Class cls) {
        if (this.f12416b) {
            return new t() { // from class: com.google.gson.internal.h
                @Override // com.google.gson.internal.t
                public final Object a() {
                    return n.a(cls);
                }
            };
        }
        String str = "Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
        if (cls.getDeclaredConstructors().length == 0) {
            str = str + " Or adjust your R8 configuration to keep the no-args constructor of the class.";
        }
        return new a(str);
    }

    public t g(TypeToken typeToken, boolean z10) {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        android.support.v4.media.a.a(this.f12415a.get(type));
        android.support.v4.media.a.a(this.f12415a.get(rawType));
        t tVarM = m(type, rawType);
        if (tVarM != null) {
            return tVarM;
        }
        ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultB = w.b(this.f12417c, rawType);
        t tVarJ = j(rawType, reflectionAccessFilter$FilterResultB);
        if (tVarJ != null) {
            return tVarJ;
        }
        t tVarK = k(type, rawType);
        if (tVarK != null) {
            return tVarK;
        }
        String strF = f(rawType);
        if (strF != null) {
            return new a(strF);
        }
        if (!z10) {
            return new a("Unable to create instance of " + rawType + "; Register an InstanceCreator or a TypeAdapter for this type.");
        }
        if (reflectionAccessFilter$FilterResultB == ReflectionAccessFilter$FilterResult.ALLOW) {
            return n(rawType);
        }
        return new a("Unable to create instance of " + rawType + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public String toString() {
        return this.f12415a.toString();
    }
}
