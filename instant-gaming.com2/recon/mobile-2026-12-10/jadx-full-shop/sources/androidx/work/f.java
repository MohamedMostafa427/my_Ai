package androidx.work;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f5525b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f5526c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f5527a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f5528a = new LinkedHashMap();

        private final a f(String str, Object obj) {
            this.f5528a.put(str, obj);
            return this;
        }

        public final f a() {
            f fVar = new f(this.f5528a);
            f.f5525b.e(fVar);
            return fVar;
        }

        public final a b(String key, Object obj) {
            kotlin.jvm.internal.j.f(key, "key");
            Map map = this.f5528a;
            if (obj == null) {
                obj = null;
            } else {
                s8.c cVarB = kotlin.jvm.internal.l.b(obj.getClass());
                if (!kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Boolean.TYPE)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Byte.TYPE)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Integer.TYPE)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Long.TYPE)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Float.TYPE)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Double.TYPE)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(String.class)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Boolean[].class)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Byte[].class)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Integer[].class)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Long[].class)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Float[].class)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Double[].class)) && !kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(String[].class))) {
                    if (kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(boolean[].class))) {
                        obj = g.h((boolean[]) obj);
                    } else if (kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(byte[].class))) {
                        obj = g.i((byte[]) obj);
                    } else if (kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(int[].class))) {
                        obj = g.l((int[]) obj);
                    } else if (kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(long[].class))) {
                        obj = g.m((long[]) obj);
                    } else if (kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(float[].class))) {
                        obj = g.k((float[]) obj);
                    } else {
                        if (!kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(double[].class))) {
                            throw new IllegalArgumentException("Key " + key + " has invalid type " + cVarB);
                        }
                        obj = g.j((double[]) obj);
                    }
                }
            }
            map.put(key, obj);
            return this;
        }

        public final a c(f data) {
            kotlin.jvm.internal.j.f(data, "data");
            d(data.f5527a);
            return this;
        }

        public final a d(Map values) {
            kotlin.jvm.internal.j.f(values, "values");
            for (Map.Entry entry : values.entrySet()) {
                b((String) entry.getKey(), entry.getValue());
            }
            return this;
        }

        public final a e(String key, boolean z10) {
            kotlin.jvm.internal.j.f(key, "key");
            return f(key, Boolean.valueOf(z10));
        }

        public final a g(String key, int i10) {
            kotlin.jvm.internal.j.f(key, "key");
            return f(key, Integer.valueOf(i10));
        }

        public final a h(String key, long j10) {
            kotlin.jvm.internal.j.f(key, "key");
            return f(key, Long.valueOf(j10));
        }

        public final a i(String key, String str) {
            kotlin.jvm.internal.j.f(key, "key");
            return f(key, str);
        }

        public final a j(String key, String[] value) {
            kotlin.jvm.internal.j.f(key, "key");
            kotlin.jvm.internal.j.f(value, "value");
            return f(key, value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private static final boolean b(ByteArrayInputStream byteArrayInputStream) throws IOException {
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            byte b10 = (byte) (-21267);
            boolean z10 = false;
            if (bArr[0] == ((byte) 16777132) && bArr[1] == b10) {
                z10 = true;
            }
            byteArrayInputStream.reset();
            return z10;
        }

        private static final void c(DataInputStream dataInputStream) throws IOException {
            short s10 = dataInputStream.readShort();
            if (s10 != -21521) {
                throw new IllegalStateException(("Magic number doesn't match: " + ((int) s10)).toString());
            }
            short s11 = dataInputStream.readShort();
            if (s11 == 1) {
                return;
            }
            throw new IllegalStateException(("Unsupported version number: " + ((int) s11)).toString());
        }

        private static final Object d(DataInputStream dataInputStream, byte b10) throws IOException {
            if (b10 == 0) {
                return null;
            }
            if (b10 == 1) {
                return Boolean.valueOf(dataInputStream.readBoolean());
            }
            if (b10 == 2) {
                return Byte.valueOf(dataInputStream.readByte());
            }
            if (b10 == 3) {
                return Integer.valueOf(dataInputStream.readInt());
            }
            if (b10 == 4) {
                return Long.valueOf(dataInputStream.readLong());
            }
            if (b10 == 5) {
                return Float.valueOf(dataInputStream.readFloat());
            }
            if (b10 == 6) {
                return Double.valueOf(dataInputStream.readDouble());
            }
            if (b10 == 7) {
                return dataInputStream.readUTF();
            }
            int i10 = 0;
            if (b10 == 8) {
                int i11 = dataInputStream.readInt();
                Boolean[] boolArr = new Boolean[i11];
                while (i10 < i11) {
                    boolArr[i10] = Boolean.valueOf(dataInputStream.readBoolean());
                    i10++;
                }
                return boolArr;
            }
            if (b10 == 9) {
                int i12 = dataInputStream.readInt();
                Byte[] bArr = new Byte[i12];
                while (i10 < i12) {
                    bArr[i10] = Byte.valueOf(dataInputStream.readByte());
                    i10++;
                }
                return bArr;
            }
            if (b10 == 10) {
                int i13 = dataInputStream.readInt();
                Integer[] numArr = new Integer[i13];
                while (i10 < i13) {
                    numArr[i10] = Integer.valueOf(dataInputStream.readInt());
                    i10++;
                }
                return numArr;
            }
            if (b10 == 11) {
                int i14 = dataInputStream.readInt();
                Long[] lArr = new Long[i14];
                while (i10 < i14) {
                    lArr[i10] = Long.valueOf(dataInputStream.readLong());
                    i10++;
                }
                return lArr;
            }
            if (b10 == 12) {
                int i15 = dataInputStream.readInt();
                Float[] fArr = new Float[i15];
                while (i10 < i15) {
                    fArr[i10] = Float.valueOf(dataInputStream.readFloat());
                    i10++;
                }
                return fArr;
            }
            if (b10 == 13) {
                int i16 = dataInputStream.readInt();
                Double[] dArr = new Double[i16];
                while (i10 < i16) {
                    dArr[i10] = Double.valueOf(dataInputStream.readDouble());
                    i10++;
                }
                return dArr;
            }
            if (b10 != 14) {
                throw new IllegalStateException("Unsupported type " + ((int) b10));
            }
            int i17 = dataInputStream.readInt();
            String[] strArr = new String[i17];
            while (i10 < i17) {
                String utf = dataInputStream.readUTF();
                if (kotlin.jvm.internal.j.a(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                    utf = null;
                }
                strArr[i10] = utf;
                i10++;
            }
            return strArr;
        }

        private static final void f(DataOutputStream dataOutputStream, Object[] objArr) throws IOException {
            int i10;
            s8.c cVarB = kotlin.jvm.internal.l.b(objArr.getClass());
            if (kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Boolean[].class))) {
                i10 = 8;
            } else if (kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Byte[].class))) {
                i10 = 9;
            } else if (kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Integer[].class))) {
                i10 = 10;
            } else if (kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Long[].class))) {
                i10 = 11;
            } else if (kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Float[].class))) {
                i10 = 12;
            } else if (kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(Double[].class))) {
                i10 = 13;
            } else {
                if (!kotlin.jvm.internal.j.a(cVarB, kotlin.jvm.internal.l.b(String[].class))) {
                    throw new IllegalArgumentException("Unsupported value type " + kotlin.jvm.internal.l.b(objArr.getClass()).a());
                }
                i10 = 14;
            }
            dataOutputStream.writeByte(i10);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj : objArr) {
                if (i10 == 8) {
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i10 == 9) {
                    Byte b10 = obj instanceof Byte ? (Byte) obj : null;
                    dataOutputStream.writeByte(b10 != null ? b10.byteValue() : (byte) 0);
                } else if (i10 == 10) {
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i10 == 11) {
                    Long l10 = obj instanceof Long ? (Long) obj : null;
                    dataOutputStream.writeLong(l10 != null ? l10.longValue() : 0L);
                } else if (i10 == 12) {
                    Float f10 = obj instanceof Float ? (Float) obj : null;
                    dataOutputStream.writeFloat(f10 != null ? f10.floatValue() : 0.0f);
                } else if (i10 == 13) {
                    Double d10 = obj instanceof Double ? (Double) obj : null;
                    dataOutputStream.writeDouble(d10 != null ? d10.doubleValue() : 0.0d);
                } else if (i10 == 14) {
                    String str = obj instanceof String ? (String) obj : null;
                    if (str == null) {
                        str = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str);
                }
            }
        }

        private static final void g(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
            if (obj == null) {
                dataOutputStream.writeByte(0);
            } else if (obj instanceof Boolean) {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                dataOutputStream.writeByte(2);
                dataOutputStream.writeByte(((Number) obj).byteValue());
            } else if (obj instanceof Integer) {
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                dataOutputStream.writeByte(4);
                dataOutputStream.writeLong(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                dataOutputStream.writeByte(5);
                dataOutputStream.writeFloat(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                dataOutputStream.writeByte(6);
                dataOutputStream.writeDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                dataOutputStream.writeByte(7);
                dataOutputStream.writeUTF((String) obj);
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalArgumentException("Unsupported value type " + kotlin.jvm.internal.l.b(obj.getClass()).b());
                }
                f(dataOutputStream, (Object[]) obj);
            }
            dataOutputStream.writeUTF(str);
        }

        private static final void h(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeShort(-21521);
            dataOutputStream.writeShort(1);
        }

        public final f a(byte[] bytes) {
            kotlin.jvm.internal.j.f(bytes, "bytes");
            if (bytes.length > 10240) {
                throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
            }
            if (bytes.length == 0) {
                return f.f5526c;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                int i10 = 0;
                if (b(byteArrayInputStream)) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        int i11 = objectInputStream.readInt();
                        while (i10 < i11) {
                            linkedHashMap.put(objectInputStream.readUTF(), objectInputStream.readObject());
                            i10++;
                        }
                        j8.b.a(objectInputStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            j8.b.a(objectInputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        c(dataInputStream);
                        int i12 = dataInputStream.readInt();
                        while (i10 < i12) {
                            linkedHashMap.put(dataInputStream.readUTF(), d(dataInputStream, dataInputStream.readByte()));
                            i10++;
                        }
                        j8.b.a(dataInputStream, null);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            j8.b.a(dataInputStream, th3);
                            throw th4;
                        }
                    }
                }
            } catch (IOException e10) {
                t.e().d(g.f5530a, "Error in Data#fromByteArray: ", e10);
            } catch (ClassNotFoundException e11) {
                t.e().d(g.f5530a, "Error in Data#fromByteArray: ", e11);
            }
            return new f(linkedHashMap);
        }

        public final byte[] e(f data) {
            kotlin.jvm.internal.j.f(data, "data");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    h(dataOutputStream);
                    dataOutputStream.writeInt(data.j());
                    for (Map.Entry entry : data.f5527a.entrySet()) {
                        g(dataOutputStream, (String) entry.getKey(), entry.getValue());
                    }
                    dataOutputStream.flush();
                    if (dataOutputStream.size() > 10240) {
                        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    j8.b.a(dataOutputStream, null);
                    kotlin.jvm.internal.j.c(byteArray);
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        j8.b.a(dataOutputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e10) {
                t.e().d(g.f5530a, "Error in Data#toByteArray: ", e10);
                return new byte[0];
            }
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c implements m8.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f5529a;

        public c(Object obj) {
            this.f5529a = obj;
        }

        public final Object a(int i10) {
            Object obj = ((Object[]) this.f5529a)[i10];
            if (obj != null) {
                return (String) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }

        @Override // m8.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    public f(f other) {
        kotlin.jvm.internal.j.f(other, "other");
        this.f5527a = new HashMap(other.f5527a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(Map.Entry entry) {
        kotlin.jvm.internal.j.f(entry, "<destruct>");
        String str = (String) entry.getKey();
        Object value = entry.getValue();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" : ");
        if (value instanceof Object[]) {
            value = Arrays.toString((Object[]) value);
            kotlin.jvm.internal.j.e(value, "toString(...)");
        }
        sb.append(value);
        return sb.toString();
    }

    public final boolean c(String key, boolean z10) {
        kotlin.jvm.internal.j.f(key, "key");
        Object objValueOf = Boolean.valueOf(z10);
        Object obj = this.f5527a.get(key);
        if (obj instanceof Boolean) {
            objValueOf = obj;
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    public final int d(String key, int i10) {
        kotlin.jvm.internal.j.f(key, "key");
        Object objValueOf = Integer.valueOf(i10);
        Object obj = this.f5527a.get(key);
        if (obj instanceof Integer) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).intValue();
    }

    public final Map e() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(this.f5527a);
        kotlin.jvm.internal.j.e(mapUnmodifiableMap, "unmodifiableMap(...)");
        return mapUnmodifiableMap;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    public boolean equals(Object obj) {
        boolean zA;
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.j.a(f.class, obj.getClass())) {
            return false;
        }
        f fVar = (f) obj;
        Set<String> setKeySet = this.f5527a.keySet();
        if (!kotlin.jvm.internal.j.a(setKeySet, fVar.f5527a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.f5527a.get(str);
            Object obj3 = fVar.f5527a.get(str);
            if (obj2 == null || obj3 == null) {
                zA = obj2 == obj3;
            } else if (obj2 instanceof Object[]) {
                Object[] objArr = (Object[]) obj2;
                if (obj3 instanceof Object[]) {
                    zA = kotlin.collections.e.d(objArr, (Object[]) obj3);
                } else {
                    zA = kotlin.jvm.internal.j.a(obj2, obj3);
                }
            } else {
                zA = kotlin.jvm.internal.j.a(obj2, obj3);
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    public final long f(String key, long j10) {
        kotlin.jvm.internal.j.f(key, "key");
        Object objValueOf = Long.valueOf(j10);
        Object obj = this.f5527a.get(key);
        if (obj instanceof Long) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).longValue();
    }

    public final String g(String key) {
        kotlin.jvm.internal.j.f(key, "key");
        Object obj = this.f5527a.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String[] h(String key) {
        kotlin.jvm.internal.j.f(key, "key");
        Object obj = this.f5527a.get(key);
        if (!(obj instanceof Object[])) {
            return null;
        }
        int length = ((Object[]) obj).length;
        c cVar = new c(obj);
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = cVar.invoke(Integer.valueOf(i10));
        }
        return strArr;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.f5527a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ kotlin.collections.e.b((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final boolean i(String key, Class klass) {
        kotlin.jvm.internal.j.f(key, "key");
        kotlin.jvm.internal.j.f(klass, "klass");
        Object obj = this.f5527a.get(key);
        return obj != null && klass.isAssignableFrom(obj.getClass());
    }

    public final int j() {
        return this.f5527a.size();
    }

    public final byte[] k() {
        return f5525b.e(this);
    }

    public String toString() {
        return "Data {" + kotlin.collections.k.U(this.f5527a.entrySet(), null, null, null, 0, null, new m8.l() { // from class: androidx.work.e
            @Override // m8.l
            public final Object invoke(Object obj) {
                return f.l((Map.Entry) obj);
            }
        }, 31, null) + "}";
    }

    public f(Map values) {
        kotlin.jvm.internal.j.f(values, "values");
        this.f5527a = new HashMap(values);
    }
}
