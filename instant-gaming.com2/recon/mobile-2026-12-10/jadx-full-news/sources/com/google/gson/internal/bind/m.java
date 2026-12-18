package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import com.google.gson.internal.t;
import com.google.gson.internal.v;
import com.google.gson.internal.w;
import com.google.gson.internal.y;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements com.google.gson.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.n f12321a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.gson.b f12322c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.gson.internal.o f12323e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.gson.internal.bind.f f12324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f12325i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends com.google.gson.k {
        a() {
        }

        @Override // com.google.gson.k
        public Object b(j7.a aVar) throws IOException {
            aVar.N0();
            return null;
        }

        @Override // com.google.gson.k
        public void d(j7.b bVar, Object obj) throws IOException {
            bVar.J();
        }

        public String toString() {
            return "AnonymousOrNonStaticLocalClassAdapter";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f12327d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Method f12328e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12329f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12330g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f12331h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f12332i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Field field, boolean z10, Method method, com.google.gson.k kVar, com.google.gson.k kVar2, boolean z11, boolean z12) {
            super(str, field);
            this.f12327d = z10;
            this.f12328e = method;
            this.f12329f = kVar;
            this.f12330g = kVar2;
            this.f12331h = z11;
            this.f12332i = z12;
        }

        @Override // com.google.gson.internal.bind.m.d
        void a(j7.a aVar, int i10, Object[] objArr) {
            Object objB = this.f12330g.b(aVar);
            if (objB != null || !this.f12331h) {
                objArr[i10] = objB;
                return;
            }
            throw new JsonParseException("null is not allowed as value for record component '" + this.f12337c + "' of primitive type; at path " + aVar.n0());
        }

        @Override // com.google.gson.internal.bind.m.d
        void b(j7.a aVar, Object obj) throws IllegalAccessException {
            Object objB = this.f12330g.b(aVar);
            if (objB == null && this.f12331h) {
                return;
            }
            if (this.f12327d) {
                m.b(obj, this.f12336b);
            } else if (this.f12332i) {
                throw new JsonIOException("Cannot set value of 'static final' " + i7.a.g(this.f12336b, false));
            }
            this.f12336b.set(obj, objB);
        }

        @Override // com.google.gson.internal.bind.m.d
        void c(j7.b bVar, Object obj) throws IllegalAccessException {
            Object objInvoke;
            if (this.f12327d) {
                Method method = this.f12328e;
                if (method == null) {
                    m.b(obj, this.f12336b);
                } else {
                    m.b(obj, method);
                }
            }
            Method method2 = this.f12328e;
            if (method2 != null) {
                try {
                    objInvoke = method2.invoke(obj, null);
                } catch (InvocationTargetException e10) {
                    throw new JsonIOException("Accessor " + i7.a.g(this.f12328e, false) + " threw exception", e10.getCause());
                }
            } else {
                objInvoke = this.f12336b.get(obj);
            }
            if (objInvoke == obj) {
                return;
            }
            bVar.E(this.f12335a);
            this.f12329f.d(bVar, objInvoke);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class c extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f12334a;

        c(f fVar) {
            this.f12334a = fVar;
        }

        @Override // com.google.gson.k
        public Object b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            Object objE = e();
            Map map = this.f12334a.f12340a;
            try {
                aVar.d();
                while (aVar.E()) {
                    d dVar = (d) map.get(aVar.f0());
                    if (dVar == null) {
                        aVar.N0();
                    } else {
                        g(objE, aVar, dVar);
                    }
                }
                aVar.o();
                return f(objE);
            } catch (IllegalAccessException e10) {
                throw i7.a.e(e10);
            } catch (IllegalStateException e11) {
                throw new JsonSyntaxException(e11);
            }
        }

        @Override // com.google.gson.k
        public void d(j7.b bVar, Object obj) throws IOException {
            if (obj == null) {
                bVar.J();
                return;
            }
            bVar.f();
            try {
                Iterator it = this.f12334a.f12341b.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).c(bVar, obj);
                }
                bVar.o();
            } catch (IllegalAccessException e10) {
                throw i7.a.e(e10);
            }
        }

        abstract Object e();

        abstract Object f(Object obj);

        abstract void g(Object obj, j7.a aVar, d dVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f12335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Field f12336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f12337c;

        protected d(String str, Field field) {
            this.f12335a = str;
            this.f12336b = field;
            this.f12337c = field.getName();
        }

        abstract void a(j7.a aVar, int i10, Object[] objArr);

        abstract void b(j7.a aVar, Object obj);

        abstract void c(j7.b bVar, Object obj);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final f f12339c = new f(Collections.EMPTY_MAP, Collections.EMPTY_LIST);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f12340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final List f12341b;

        f(Map map, List list) {
            this.f12340a = map;
            this.f12341b = list;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class g extends c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final Map f12342e = j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Constructor f12343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object[] f12344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f12345d;

        g(Class cls, f fVar, boolean z10) {
            super(fVar);
            this.f12345d = new HashMap();
            Constructor constructorI = i7.a.i(cls);
            this.f12343b = constructorI;
            if (z10) {
                m.b(null, constructorI);
            } else {
                i7.a.o(constructorI);
            }
            String[] strArrK = i7.a.k(cls);
            for (int i10 = 0; i10 < strArrK.length; i10++) {
                this.f12345d.put(strArrK[i10], Integer.valueOf(i10));
            }
            Class<?>[] parameterTypes = this.f12343b.getParameterTypes();
            this.f12344c = new Object[parameterTypes.length];
            for (int i11 = 0; i11 < parameterTypes.length; i11++) {
                this.f12344c[i11] = f12342e.get(parameterTypes[i11]);
            }
        }

        private static Map j() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.m.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Object[] e() {
            return (Object[]) this.f12344c.clone();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.m.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object f(Object[] objArr) {
            try {
                return this.f12343b.newInstance(objArr);
            } catch (IllegalAccessException e10) {
                throw i7.a.e(e10);
            } catch (IllegalArgumentException e11) {
                e = e11;
                throw new RuntimeException("Failed to invoke constructor '" + i7.a.c(this.f12343b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e12) {
                e = e12;
                throw new RuntimeException("Failed to invoke constructor '" + i7.a.c(this.f12343b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke constructor '" + i7.a.c(this.f12343b) + "' with args " + Arrays.toString(objArr), e13.getCause());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.m.c
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void g(Object[] objArr, j7.a aVar, d dVar) {
            Integer num = (Integer) this.f12345d.get(dVar.f12337c);
            if (num != null) {
                dVar.a(aVar, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + i7.a.c(this.f12343b) + "' for field with name '" + dVar.f12337c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public m(com.google.gson.internal.n nVar, com.google.gson.b bVar, com.google.gson.internal.o oVar, com.google.gson.internal.bind.f fVar, List list) {
        this.f12321a = nVar;
        this.f12322c = bVar;
        this.f12323e = oVar;
        this.f12324h = fVar;
        this.f12325i = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (w.a(accessibleObject, obj)) {
            return;
        }
        throw new JsonIOException(i7.a.g(accessibleObject, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    private d c(Gson gson, Field field, Method method, String str, TypeToken typeToken, boolean z10, boolean z11) {
        com.google.gson.k oVar;
        boolean zA = v.a(typeToken.getRawType());
        int modifiers = field.getModifiers();
        boolean z12 = false;
        if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
            z12 = true;
        }
        g7.b bVar = (g7.b) field.getAnnotation(g7.b.class);
        com.google.gson.k kVarC = bVar != null ? this.f12324h.c(this.f12321a, gson, typeToken, bVar, false) : null;
        boolean z13 = kVarC != null;
        if (kVarC == null) {
            kVarC = gson.getAdapter(typeToken);
        }
        com.google.gson.k kVar = kVarC;
        if (z10) {
            oVar = z13 ? kVar : new o(gson, kVar, typeToken.getType());
        } else {
            oVar = kVar;
        }
        return new b(str, field, z11, method, oVar, kVar, zA, z12);
    }

    private static IllegalArgumentException e(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + i7.a.f(field) + " and " + i7.a.f(field2) + "\nSee " + y.a("duplicate-fields"));
    }

    private f f(Gson gson, TypeToken typeToken, Class cls, boolean z10, boolean z11) {
        boolean z12;
        TypeToken typeToken2;
        boolean z13;
        int i10;
        int i11;
        d dVar;
        if (cls.isInterface()) {
            return f.f12339c;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        TypeToken typeToken3 = typeToken;
        boolean z14 = z10;
        Class rawType = cls;
        while (rawType != Object.class) {
            Field[] declaredFields = rawType.getDeclaredFields();
            boolean z15 = true;
            boolean z16 = false;
            if (rawType != cls && declaredFields.length > 0) {
                ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultB = w.b(this.f12325i, rawType);
                if (reflectionAccessFilter$FilterResultB == ReflectionAccessFilter$FilterResult.BLOCK_ALL) {
                    throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + " (supertype of " + cls + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z14 = reflectionAccessFilter$FilterResultB == ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE;
            }
            boolean z17 = z14;
            int length = declaredFields.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = i12;
                Field field = declaredFields[i13];
                boolean zH = this.h(field, z15);
                boolean zH2 = this.h(field, z16);
                if (zH || zH2) {
                    Method methodH = null;
                    if (!z11) {
                        z12 = zH2;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        z12 = z16;
                    } else {
                        methodH = i7.a.h(rawType, field);
                        if (!z17) {
                            i7.a.o(methodH);
                        }
                        if (methodH.getAnnotation(g7.c.class) != null && field.getAnnotation(g7.c.class) == null) {
                            throw new JsonIOException("@SerializedName on " + i7.a.g(methodH, z16) + " is not supported");
                        }
                        z12 = zH2;
                    }
                    if (!z17 && methodH == null) {
                        i7.a.o(field);
                    }
                    Type typeP = com.google.gson.internal.p.p(typeToken3.getType(), rawType, field.getGenericType());
                    List<String> listG = this.g(field);
                    typeToken2 = typeToken3;
                    z13 = false;
                    String str = (String) listG.get(0);
                    i10 = i13;
                    i11 = length;
                    d dVarC = this.c(gson, field, methodH, str, TypeToken.get(typeP), zH, z17);
                    if (z12) {
                        for (String str2 : listG) {
                            d dVar2 = (d) linkedHashMap.put(str2, dVarC);
                            if (dVar2 != null) {
                                throw e(cls, str2, dVar2.f12336b, field);
                            }
                        }
                    }
                    if (zH && (dVar = (d) linkedHashMap2.put(str, dVarC)) != null) {
                        throw e(cls, str, dVar.f12336b, field);
                    }
                } else {
                    i11 = length;
                    i10 = i13;
                    typeToken2 = typeToken3;
                    z13 = z16;
                }
                i12 = i10 + 1;
                this = this;
                z16 = z13;
                typeToken3 = typeToken2;
                length = i11;
                z15 = true;
            }
            typeToken3 = TypeToken.get(com.google.gson.internal.p.p(typeToken3.getType(), rawType, rawType.getGenericSuperclass()));
            rawType = typeToken3.getRawType();
            z14 = z17;
        }
        return new f(linkedHashMap, new ArrayList(linkedHashMap2.values()));
    }

    private List g(Field field) {
        String strB;
        List listA;
        g7.c cVar = (g7.c) field.getAnnotation(g7.c.class);
        if (cVar == null) {
            strB = this.f12322c.b(field);
            listA = this.f12322c.a(field);
        } else {
            String strValue = cVar.value();
            List listAsList = Arrays.asList(cVar.alternate());
            strB = strValue;
            listA = listAsList;
        }
        if (listA.isEmpty()) {
            return Collections.singletonList(strB);
        }
        ArrayList arrayList = new ArrayList(listA.size() + 1);
        arrayList.add(strB);
        arrayList.addAll(listA);
        return arrayList;
    }

    private boolean h(Field field, boolean z10) {
        return !this.f12323e.g(field, z10);
    }

    @Override // com.google.gson.l
    public com.google.gson.k d(Gson gson, TypeToken typeToken) {
        Class rawType = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        if (i7.a.l(rawType)) {
            return new a();
        }
        ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultB = w.b(this.f12325i, rawType);
        if (reflectionAccessFilter$FilterResultB != ReflectionAccessFilter$FilterResult.BLOCK_ALL) {
            boolean z10 = reflectionAccessFilter$FilterResultB == ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE;
            return i7.a.m(rawType) ? new g(rawType, f(gson, typeToken, rawType, z10, true), z10) : new e(this.f12321a.g(typeToken, true), f(gson, typeToken, rawType, z10, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class e extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f12338b;

        e(t tVar, f fVar) {
            super(fVar);
            this.f12338b = tVar;
        }

        @Override // com.google.gson.internal.bind.m.c
        Object e() {
            return this.f12338b.a();
        }

        @Override // com.google.gson.internal.bind.m.c
        void g(Object obj, j7.a aVar, d dVar) {
            dVar.b(aVar, obj);
        }

        @Override // com.google.gson.internal.bind.m.c
        Object f(Object obj) {
            return obj;
        }
    }
}
