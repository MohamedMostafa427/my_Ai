package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class d extends com.google.gson.k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final com.google.gson.l f12279d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f12280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f12281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f12282c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements com.google.gson.l {
        a() {
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            a aVar = null;
            if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                return null;
            }
            if (!rawType.isEnum()) {
                rawType = rawType.getSuperclass();
            }
            return new d(rawType, aVar);
        }
    }

    /* synthetic */ d(Class cls, a aVar) {
        this(cls);
    }

    private static int e(int i10) {
        return (int) Math.ceil(i10 / 0.75f);
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Enum b(j7.a aVar) throws IOException {
        if (aVar.w0() == JsonToken.NULL) {
            aVar.j0();
            return null;
        }
        String strS0 = aVar.s0();
        Enum r10 = (Enum) this.f12280a.get(strS0);
        return r10 == null ? (Enum) this.f12281b.get(strS0) : r10;
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(j7.b bVar, Enum r10) throws IOException {
        bVar.z0(r10 == null ? null : (String) this.f12282c.get(r10));
    }

    private d(Class cls) {
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i10 = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i10] = field;
                    i10++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i10);
            int iE = e(i10);
            this.f12280a = new HashMap(iE);
            this.f12281b = new HashMap(iE);
            this.f12282c = new HashMap(iE);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum r10 = (Enum) field2.get(null);
                String strName = r10.name();
                String string = r10.toString();
                g7.c cVar = (g7.c) field2.getAnnotation(g7.c.class);
                if (cVar != null) {
                    strName = cVar.value();
                    for (String str : cVar.alternate()) {
                        this.f12280a.put(str, r10);
                    }
                }
                this.f12280a.put(strName, r10);
                this.f12281b.put(string, r10);
                this.f12282c.put(r10, strName);
            }
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        }
    }
}
