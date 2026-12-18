package com.google.gson;

import com.google.gson.internal.n;
import com.google.gson.internal.o;
import com.google.gson.internal.v;
import com.google.gson.internal.x;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class Gson {
    private static final String JSON_NON_EXECUTABLE_PREFIX = ")]}'\n";
    final List<l> builderFactories;
    final List<l> builderHierarchyFactories;
    final boolean complexMapKeySerialization;
    private final n constructorConstructor;
    final String datePattern;
    final int dateStyle;
    final o excluder;
    final List<l> factories;
    final b fieldNamingStrategy;
    final c formattingStyle;
    final boolean generateNonExecutableJson;
    final boolean htmlSafe;
    final Map<Type, Object> instanceCreators;
    private final com.google.gson.internal.bind.f jsonAdapterFactory;
    final LongSerializationPolicy longSerializationPolicy;
    final j numberToNumberStrategy;
    final j objectToNumberStrategy;
    final List<Object> reflectionFilters;
    final boolean serializeNulls;
    final boolean serializeSpecialFloatingPointValues;
    final Strictness strictness;
    private final ThreadLocal<Map<TypeToken<?>, k>> threadLocalAdapterResults;
    final int timeStyle;
    private final ConcurrentMap<TypeToken<?>, k> typeTokenCache;
    final boolean useJdkUnsafe;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a extends com.google.gson.internal.bind.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k f12196a = null;

        a() {
        }

        private k f() {
            k kVar = this.f12196a;
            if (kVar != null) {
                return kVar;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // com.google.gson.k
        public Object b(j7.a aVar) {
            return f().b(aVar);
        }

        @Override // com.google.gson.k
        public void d(j7.b bVar, Object obj) {
            f().d(bVar, obj);
        }

        @Override // com.google.gson.internal.bind.n
        public k e() {
            return f();
        }

        public void g(k kVar) {
            if (this.f12196a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f12196a = kVar;
        }
    }

    public Gson() {
        this(d.C);
    }

    private static void assertFullConsumption(Object obj, j7.a aVar) {
        if (obj != null) {
            try {
                if (aVar.w0() == JsonToken.END_DOCUMENT) {
                } else {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e10) {
                throw new JsonSyntaxException(e10);
            } catch (IOException e11) {
                throw new JsonIOException(e11);
            }
        }
    }

    @Deprecated
    public o excluder() {
        return this.excluder;
    }

    public b fieldNamingStrategy() {
        return this.fieldNamingStrategy;
    }

    public <T> T fromJson(String str, Class<T> cls) {
        return (T) fromJson(str, TypeToken.get((Class) cls));
    }

    public <T> k getAdapter(TypeToken<T> typeToken) {
        boolean z10;
        Objects.requireNonNull(typeToken, "type must not be null");
        k kVar = this.typeTokenCache.get(typeToken);
        if (kVar != null) {
            return kVar;
        }
        Map<? extends TypeToken<?>, ? extends k> map = this.threadLocalAdapterResults.get();
        if (map == null) {
            map = new HashMap<>();
            this.threadLocalAdapterResults.set((Map<TypeToken<?>, k>) map);
            z10 = true;
        } else {
            k kVar2 = (k) map.get(typeToken);
            if (kVar2 != null) {
                return kVar2;
            }
            z10 = false;
        }
        try {
            a aVar = new a();
            map.put(typeToken, aVar);
            Iterator<l> it = this.factories.iterator();
            k kVarD = null;
            while (it.hasNext()) {
                kVarD = it.next().d(this, typeToken);
                if (kVarD != null) {
                    aVar.g(kVarD);
                    map.put(typeToken, kVarD);
                    break;
                }
            }
            if (z10) {
                this.threadLocalAdapterResults.remove();
            }
            if (kVarD != null) {
                if (z10) {
                    this.typeTokenCache.putAll(map);
                }
                return kVarD;
            }
            throw new IllegalArgumentException("GSON (2.14.0) cannot handle " + typeToken);
        } catch (Throwable th) {
            if (z10) {
                this.threadLocalAdapterResults.remove();
            }
            throw th;
        }
    }

    public <T> k getDelegateAdapter(l lVar, TypeToken<T> typeToken) {
        Objects.requireNonNull(lVar, "skipPast must not be null");
        Objects.requireNonNull(typeToken, "type must not be null");
        if (this.jsonAdapterFactory.e(typeToken, lVar)) {
            lVar = this.jsonAdapterFactory;
        }
        boolean z10 = false;
        for (l lVar2 : this.factories) {
            if (z10) {
                k kVarD = lVar2.d(this, typeToken);
                if (kVarD != null) {
                    return kVarD;
                }
            } else if (lVar2 == lVar) {
                z10 = true;
            }
        }
        if (!z10) {
            return getAdapter(typeToken);
        }
        throw new IllegalArgumentException("GSON cannot serialize or deserialize " + typeToken);
    }

    public boolean htmlSafe() {
        return this.htmlSafe;
    }

    public d newBuilder() {
        return new d(this);
    }

    public j7.a newJsonReader(Reader reader) {
        j7.a aVar = new j7.a(reader);
        Strictness strictness = this.strictness;
        if (strictness == null) {
            strictness = Strictness.LEGACY_STRICT;
        }
        aVar.I0(strictness);
        return aVar;
    }

    public j7.b newJsonWriter(Writer writer) throws IOException {
        if (this.generateNonExecutableJson) {
            writer.write(JSON_NON_EXECUTABLE_PREFIX);
        }
        j7.b bVar = new j7.b(writer);
        bVar.d0(this.formattingStyle);
        bVar.f0(this.htmlSafe);
        Strictness strictness = this.strictness;
        if (strictness == null) {
            strictness = Strictness.LEGACY_STRICT;
        }
        bVar.j0(strictness);
        bVar.i0(this.serializeNulls);
        return bVar;
    }

    public boolean serializeNulls() {
        return this.serializeNulls;
    }

    public String toJson(Object obj) {
        return obj == null ? toJson((f) g.f12247a) : toJson(obj, obj.getClass());
    }

    public f toJsonTree(Object obj) {
        return obj == null ? g.f12247a : toJsonTree(obj, obj.getClass());
    }

    public String toString() {
        return "{serializeNulls:" + this.serializeNulls + ",factories:" + this.factories + ",instanceCreators:" + this.constructorConstructor + "}";
    }

    Gson(d dVar) {
        this.threadLocalAdapterResults = new ThreadLocal<>();
        this.typeTokenCache = new ConcurrentHashMap();
        this.excluder = dVar.f12226a;
        this.fieldNamingStrategy = dVar.f12228c;
        HashMap map = new HashMap(dVar.f12229d);
        this.instanceCreators = map;
        this.serializeNulls = dVar.f12232g;
        this.complexMapKeySerialization = dVar.f12236k;
        this.generateNonExecutableJson = dVar.f12240o;
        this.htmlSafe = dVar.f12238m;
        this.formattingStyle = dVar.f12239n;
        this.strictness = dVar.f12241p;
        this.serializeSpecialFloatingPointValues = dVar.f12237l;
        boolean z10 = dVar.f12242q;
        this.useJdkUnsafe = z10;
        this.longSerializationPolicy = dVar.f12227b;
        this.datePattern = dVar.f12233h;
        this.dateStyle = dVar.f12234i;
        this.timeStyle = dVar.f12235j;
        this.builderFactories = d.f(dVar.f12230e);
        this.builderHierarchyFactories = d.f(dVar.f12231f);
        this.objectToNumberStrategy = dVar.f12243r;
        this.numberToNumberStrategy = dVar.f12244s;
        List<Object> listF = d.f(dVar.f12245t);
        this.reflectionFilters = listF;
        if (dVar == d.C) {
            this.constructorConstructor = d.A;
            this.jsonAdapterFactory = d.B;
            this.factories = d.D;
        } else {
            n nVar = new n(map, z10, listF);
            this.constructorConstructor = nVar;
            com.google.gson.internal.bind.f fVar = new com.google.gson.internal.bind.f(nVar);
            this.jsonAdapterFactory = fVar;
            this.factories = dVar.c(nVar, fVar);
        }
    }

    public <T> T fromJson(String str, Type type) {
        return (T) fromJson(str, TypeToken.get(type));
    }

    public <T> T fromJson(String str, TypeToken<T> typeToken) {
        if (str == null) {
            return null;
        }
        return (T) fromJson(new StringReader(str), typeToken);
    }

    public String toJson(Object obj, Type type) {
        StringBuilder sb = new StringBuilder();
        toJson(obj, type, sb);
        return sb.toString();
    }

    public f toJsonTree(Object obj, Type type) {
        com.google.gson.internal.bind.i iVar = new com.google.gson.internal.bind.i();
        toJson(obj, type, iVar);
        return iVar.I0();
    }

    public <T> T fromJson(Reader reader, Class<T> cls) {
        return (T) fromJson(reader, TypeToken.get((Class) cls));
    }

    public <T> T fromJson(Reader reader, Type type) {
        return (T) fromJson(reader, TypeToken.get(type));
    }

    public void toJson(Object obj, Appendable appendable) {
        if (obj != null) {
            toJson(obj, obj.getClass(), appendable);
        } else {
            toJson((f) g.f12247a, appendable);
        }
    }

    public <T> T fromJson(Reader reader, TypeToken<T> typeToken) {
        j7.a aVarNewJsonReader = newJsonReader(reader);
        T t10 = (T) fromJson(aVarNewJsonReader, typeToken);
        assertFullConsumption(t10, aVarNewJsonReader);
        return t10;
    }

    public void toJson(Object obj, Type type, Appendable appendable) {
        try {
            toJson(obj, type, newJsonWriter(x.b(appendable)));
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }

    public <T> T fromJson(j7.a aVar, Type type) {
        return (T) fromJson(aVar, TypeToken.get(type));
    }

    public <T> T fromJson(j7.a aVar, TypeToken<T> typeToken) {
        boolean z10;
        Strictness strictnessZ = aVar.z();
        Strictness strictness = this.strictness;
        if (strictness != null) {
            aVar.I0(strictness);
        } else if (aVar.z() == Strictness.LEGACY_STRICT) {
            aVar.I0(Strictness.LENIENT);
        }
        try {
            try {
                try {
                    try {
                        aVar.w0();
                        z10 = false;
                        try {
                            k adapter = getAdapter(typeToken);
                            T t10 = (T) adapter.b(aVar);
                            Class clsB = v.b(typeToken.getRawType());
                            if (t10 != null && !clsB.isInstance(t10)) {
                                throw new ClassCastException("Type adapter '" + adapter + "' returned wrong type; requested " + typeToken.getRawType() + " but got instance of " + t10.getClass() + "\nVerify that the adapter was registered for the correct type.");
                            }
                            aVar.I0(strictnessZ);
                            return t10;
                        } catch (EOFException e10) {
                            e = e10;
                            if (z10) {
                                aVar.I0(strictnessZ);
                                return null;
                            }
                            throw new JsonSyntaxException(e);
                        }
                    } catch (EOFException e11) {
                        e = e11;
                        z10 = true;
                    }
                } catch (IOException e12) {
                    throw new JsonSyntaxException(e12);
                }
            } catch (AssertionError e13) {
                throw new AssertionError("AssertionError (GSON 2.14.0): " + e13.getMessage(), e13);
            } catch (IllegalStateException e14) {
                throw new JsonSyntaxException(e14);
            }
        } catch (Throwable th) {
            aVar.I0(strictnessZ);
            throw th;
        }
    }

    public void toJson(Object obj, Type type, j7.b bVar) {
        k adapter = getAdapter(TypeToken.get(type));
        Strictness strictnessX = bVar.x();
        Strictness strictness = this.strictness;
        if (strictness != null) {
            bVar.j0(strictness);
        } else if (bVar.x() == Strictness.LEGACY_STRICT) {
            bVar.j0(Strictness.LENIENT);
        }
        boolean zY = bVar.y();
        boolean zP = bVar.p();
        bVar.f0(this.htmlSafe);
        bVar.i0(this.serializeNulls);
        try {
            try {
                try {
                    adapter.d(bVar, obj);
                    bVar.j0(strictnessX);
                    bVar.f0(zY);
                    bVar.i0(zP);
                } catch (AssertionError e10) {
                    throw new AssertionError("AssertionError (GSON 2.14.0): " + e10.getMessage(), e10);
                }
            } catch (IOException e11) {
                throw new JsonIOException(e11);
            }
        } catch (Throwable th) {
            bVar.j0(strictnessX);
            bVar.f0(zY);
            bVar.i0(zP);
            throw th;
        }
    }

    public <T> k getAdapter(Class<T> cls) {
        return getAdapter(TypeToken.get((Class) cls));
    }

    public String toJson(f fVar) {
        StringBuilder sb = new StringBuilder();
        toJson(fVar, (Appendable) sb);
        return sb.toString();
    }

    public <T> T fromJson(f fVar, Class<T> cls) {
        return (T) fromJson(fVar, TypeToken.get((Class) cls));
    }

    public <T> T fromJson(f fVar, Type type) {
        return (T) fromJson(fVar, TypeToken.get(type));
    }

    public <T> T fromJson(f fVar, TypeToken<T> typeToken) {
        if (fVar == null) {
            return null;
        }
        return (T) fromJson(new com.google.gson.internal.bind.h(fVar), typeToken);
    }

    public void toJson(f fVar, Appendable appendable) {
        try {
            toJson(fVar, newJsonWriter(x.b(appendable)));
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }

    public void toJson(f fVar, j7.b bVar) {
        Strictness strictnessX = bVar.x();
        boolean zY = bVar.y();
        boolean zP = bVar.p();
        bVar.f0(this.htmlSafe);
        bVar.i0(this.serializeNulls);
        Strictness strictness = this.strictness;
        if (strictness != null) {
            bVar.j0(strictness);
        } else if (bVar.x() == Strictness.LEGACY_STRICT) {
            bVar.j0(Strictness.LENIENT);
        }
        try {
            try {
                x.a(fVar, bVar);
                bVar.j0(strictnessX);
                bVar.f0(zY);
                bVar.i0(zP);
            } catch (IOException e10) {
                throw new JsonIOException(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.14.0): " + e11.getMessage(), e11);
            }
        } catch (Throwable th) {
            bVar.j0(strictnessX);
            bVar.f0(zY);
            bVar.i0(zP);
            throw th;
        }
    }
}
