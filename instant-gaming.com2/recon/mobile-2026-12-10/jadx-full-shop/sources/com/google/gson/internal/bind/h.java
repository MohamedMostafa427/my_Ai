package com.google.gson.internal.bind;

import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends j7.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Reader f12308y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Object f12309z = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Object[] f12310u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12311v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String[] f12312w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f12313x;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12314a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f12314a = iArr;
            try {
                iArr[JsonToken.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12314a[JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12314a[JsonToken.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12314a[JsonToken.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public h(com.google.gson.f fVar) {
        super(f12308y);
        this.f12310u = new Object[32];
        this.f12311v = 0;
        this.f12312w = new String[32];
        this.f12313x = new int[32];
        X0(fVar);
    }

    private void R0(JsonToken jsonToken) {
        if (w0() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + w0() + U());
    }

    private String T0(boolean z10) {
        R0(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) U0()).next();
        String str = (String) entry.getKey();
        this.f12312w[this.f12311v - 1] = z10 ? "<skipped>" : str;
        X0(entry.getValue());
        return str;
    }

    private String U() {
        return " at path " + n0();
    }

    private Object U0() {
        return this.f12310u[this.f12311v - 1];
    }

    private Object V0() {
        Object[] objArr = this.f12310u;
        int i10 = this.f12311v - 1;
        this.f12311v = i10;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    private void X0(Object obj) {
        int i10 = this.f12311v;
        Object[] objArr = this.f12310u;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            this.f12310u = Arrays.copyOf(objArr, i11);
            this.f12313x = Arrays.copyOf(this.f12313x, i11);
            this.f12312w = (String[]) Arrays.copyOf(this.f12312w, i11);
        }
        Object[] objArr2 = this.f12310u;
        int i12 = this.f12311v;
        this.f12311v = i12 + 1;
        objArr2[i12] = obj;
    }

    private String x(boolean z10) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f12311v;
            if (i10 >= i11) {
                return sb.toString();
            }
            Object[] objArr = this.f12310u;
            Object obj = objArr[i10];
            if (obj instanceof com.google.gson.e) {
                i10++;
                if (i10 < i11 && (objArr[i10] instanceof Iterator)) {
                    int i12 = this.f12313x[i10];
                    if (z10 && i12 > 0 && (i10 == i11 - 1 || i10 == i11 - 2)) {
                        i12--;
                    }
                    sb.append('[');
                    sb.append(i12);
                    sb.append(']');
                }
            } else if ((obj instanceof com.google.gson.h) && (i10 = i10 + 1) < i11 && (objArr[i10] instanceof Iterator)) {
                sb.append('.');
                String str = this.f12312w[i10];
                if (str != null) {
                    sb.append(str);
                }
            }
            i10++;
        }
    }

    @Override // j7.a
    public boolean E() throws MalformedJsonException {
        JsonToken jsonTokenW0 = w0();
        return (jsonTokenW0 == JsonToken.END_OBJECT || jsonTokenW0 == JsonToken.END_ARRAY || jsonTokenW0 == JsonToken.END_DOCUMENT) ? false : true;
    }

    @Override // j7.a
    public void N0() throws MalformedJsonException {
        int i10 = b.f12314a[w0().ordinal()];
        if (i10 == 1) {
            T0(true);
            return;
        }
        if (i10 == 2) {
            n();
            return;
        }
        if (i10 == 3) {
            o();
            return;
        }
        if (i10 != 4) {
            V0();
            int i11 = this.f12311v;
            if (i11 > 0) {
                int[] iArr = this.f12313x;
                int i12 = i11 - 1;
                iArr[i12] = iArr[i12] + 1;
            }
        }
    }

    com.google.gson.f S0() throws MalformedJsonException {
        JsonToken jsonTokenW0 = w0();
        if (jsonTokenW0 != JsonToken.NAME && jsonTokenW0 != JsonToken.END_ARRAY && jsonTokenW0 != JsonToken.END_OBJECT && jsonTokenW0 != JsonToken.END_DOCUMENT) {
            com.google.gson.f fVar = (com.google.gson.f) U0();
            N0();
            return fVar;
        }
        throw new IllegalStateException("Unexpected " + jsonTokenW0 + " when reading a JsonElement.");
    }

    @Override // j7.a
    public boolean V() {
        R0(JsonToken.BOOLEAN);
        boolean zP = ((com.google.gson.i) V0()).p();
        int i10 = this.f12311v;
        if (i10 > 0) {
            int[] iArr = this.f12313x;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return zP;
    }

    public void W0() {
        R0(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) U0()).next();
        X0(entry.getValue());
        X0(new com.google.gson.i((String) entry.getKey()));
    }

    @Override // j7.a
    public double Z() throws MalformedJsonException {
        JsonToken jsonTokenW0 = w0();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenW0 != jsonToken && jsonTokenW0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenW0 + U());
        }
        double dQ = ((com.google.gson.i) U0()).q();
        if (!F() && (Double.isNaN(dQ) || Double.isInfinite(dQ))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dQ);
        }
        V0();
        int i10 = this.f12311v;
        if (i10 > 0) {
            int[] iArr = this.f12313x;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return dQ;
    }

    @Override // j7.a
    public void b() {
        R0(JsonToken.BEGIN_ARRAY);
        X0(((com.google.gson.e) U0()).iterator());
        this.f12313x[this.f12311v - 1] = 0;
    }

    @Override // j7.a
    public int c0() throws MalformedJsonException {
        JsonToken jsonTokenW0 = w0();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenW0 != jsonToken && jsonTokenW0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenW0 + U());
        }
        int iR = ((com.google.gson.i) U0()).r();
        V0();
        int i10 = this.f12311v;
        if (i10 > 0) {
            int[] iArr = this.f12313x;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return iR;
    }

    @Override // j7.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12310u = new Object[]{f12309z};
        this.f12311v = 1;
    }

    @Override // j7.a
    public void d() {
        R0(JsonToken.BEGIN_OBJECT);
        X0(((com.google.gson.h) U0()).m().iterator());
    }

    @Override // j7.a
    public long d0() throws MalformedJsonException {
        JsonToken jsonTokenW0 = w0();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenW0 != jsonToken && jsonTokenW0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenW0 + U());
        }
        long jS = ((com.google.gson.i) U0()).s();
        V0();
        int i10 = this.f12311v;
        if (i10 > 0) {
            int[] iArr = this.f12313x;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return jS;
    }

    @Override // j7.a
    public String f0() {
        return T0(false);
    }

    @Override // j7.a
    public void j0() {
        R0(JsonToken.NULL);
        V0();
        int i10 = this.f12311v;
        if (i10 > 0) {
            int[] iArr = this.f12313x;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // j7.a
    public void n() {
        R0(JsonToken.END_ARRAY);
        V0();
        V0();
        int i10 = this.f12311v;
        if (i10 > 0) {
            int[] iArr = this.f12313x;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // j7.a
    public String n0() {
        return x(false);
    }

    @Override // j7.a
    public void o() {
        R0(JsonToken.END_OBJECT);
        this.f12312w[this.f12311v - 1] = null;
        V0();
        V0();
        int i10 = this.f12311v;
        if (i10 > 0) {
            int[] iArr = this.f12313x;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // j7.a
    public String s0() throws MalformedJsonException {
        JsonToken jsonTokenW0 = w0();
        JsonToken jsonToken = JsonToken.STRING;
        if (jsonTokenW0 == jsonToken || jsonTokenW0 == JsonToken.NUMBER) {
            String strU = ((com.google.gson.i) V0()).u();
            int i10 = this.f12311v;
            if (i10 > 0) {
                int[] iArr = this.f12313x;
                int i11 = i10 - 1;
                iArr[i11] = iArr[i11] + 1;
            }
            return strU;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenW0 + U());
    }

    @Override // j7.a
    public String toString() {
        return h.class.getSimpleName() + U();
    }

    @Override // j7.a
    public JsonToken w0() throws MalformedJsonException {
        if (this.f12311v == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object objU0 = U0();
        if (objU0 instanceof Iterator) {
            boolean z10 = this.f12310u[this.f12311v - 2] instanceof com.google.gson.h;
            Iterator it = (Iterator) objU0;
            if (!it.hasNext()) {
                return z10 ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z10) {
                return JsonToken.NAME;
            }
            X0(it.next());
            return w0();
        }
        if (objU0 instanceof com.google.gson.h) {
            return JsonToken.BEGIN_OBJECT;
        }
        if (objU0 instanceof com.google.gson.e) {
            return JsonToken.BEGIN_ARRAY;
        }
        if (objU0 instanceof com.google.gson.i) {
            com.google.gson.i iVar = (com.google.gson.i) objU0;
            if (iVar.y()) {
                return JsonToken.STRING;
            }
            if (iVar.v()) {
                return JsonToken.BOOLEAN;
            }
            if (iVar.x()) {
                return JsonToken.NUMBER;
            }
            throw new AssertionError();
        }
        if (objU0 instanceof com.google.gson.g) {
            return JsonToken.NULL;
        }
        if (objU0 == f12309z) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new MalformedJsonException("Custom JsonElement subclass " + objU0.getClass().getName() + " is not supported");
    }

    @Override // j7.a
    public String y() {
        return x(true);
    }
}
