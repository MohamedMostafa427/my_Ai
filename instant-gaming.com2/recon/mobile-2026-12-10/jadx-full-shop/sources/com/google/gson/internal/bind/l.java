package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.ToNumberPolicy;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends com.google.gson.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.gson.l f12330c = f(ToNumberPolicy.DOUBLE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f12331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.gson.j f12332b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.j f12333a;

        a(com.google.gson.j jVar) {
            this.f12333a = jVar;
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            a aVar = null;
            if (typeToken.getRawType() == Object.class) {
                return new l(gson, this.f12333a, aVar);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12334a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f12334a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12334a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12334a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12334a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12334a[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12334a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* synthetic */ l(Gson gson, com.google.gson.j jVar, a aVar) {
        this(gson, jVar);
    }

    public static com.google.gson.l e(com.google.gson.j jVar) {
        return jVar == ToNumberPolicy.DOUBLE ? f12330c : f(jVar);
    }

    private static com.google.gson.l f(com.google.gson.j jVar) {
        return new a(jVar);
    }

    private Object g(j7.a aVar, JsonToken jsonToken) throws IOException {
        int i10 = b.f12334a[jsonToken.ordinal()];
        if (i10 == 3) {
            return aVar.s0();
        }
        if (i10 == 4) {
            return this.f12332b.a(aVar);
        }
        if (i10 == 5) {
            return Boolean.valueOf(aVar.V());
        }
        if (i10 == 6) {
            aVar.j0();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + jsonToken);
    }

    private Object h(j7.a aVar, JsonToken jsonToken) throws IOException {
        int i10 = b.f12334a[jsonToken.ordinal()];
        if (i10 == 1) {
            aVar.b();
            return new ArrayList();
        }
        if (i10 != 2) {
            return null;
        }
        aVar.d();
        return new LinkedTreeMap();
    }

    @Override // com.google.gson.k
    public Object b(j7.a aVar) throws IOException {
        JsonToken jsonTokenW0 = aVar.w0();
        Object objH = h(aVar, jsonTokenW0);
        if (objH == null) {
            return g(aVar, jsonTokenW0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.E()) {
                String strF0 = objH instanceof Map ? aVar.f0() : null;
                JsonToken jsonTokenW1 = aVar.w0();
                Object objH2 = h(aVar, jsonTokenW1);
                boolean z10 = objH2 != null;
                if (objH2 == null) {
                    objH2 = g(aVar, jsonTokenW1);
                }
                if (objH instanceof List) {
                    ((List) objH).add(objH2);
                } else {
                    ((Map) objH).put(strF0, objH2);
                }
                if (z10) {
                    arrayDeque.addLast(objH);
                    objH = objH2;
                }
            } else {
                if (objH instanceof List) {
                    aVar.n();
                } else {
                    aVar.o();
                }
                if (arrayDeque.isEmpty()) {
                    return objH;
                }
                objH = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.k
    public void d(j7.b bVar, Object obj) throws IOException {
        if (obj == null) {
            bVar.J();
            return;
        }
        com.google.gson.k adapter = this.f12331a.getAdapter(obj.getClass());
        if (!(adapter instanceof l)) {
            adapter.d(bVar, obj);
        } else {
            bVar.f();
            bVar.o();
        }
    }

    private l(Gson gson, com.google.gson.j jVar) {
        this.f12331a = gson;
        this.f12332b = jVar;
    }
}
