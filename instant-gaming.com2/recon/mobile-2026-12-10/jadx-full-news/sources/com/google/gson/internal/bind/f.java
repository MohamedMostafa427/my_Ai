package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements com.google.gson.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.gson.l f12288e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.gson.l f12289h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.n f12290a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentMap f12291c = new ConcurrentHashMap();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b implements com.google.gson.l {
        private b() {
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            throw new AssertionError("Factory should not be used");
        }
    }

    static {
        f12288e = new b();
        f12289h = new b();
    }

    public f(com.google.gson.internal.n nVar) {
        this.f12290a = nVar;
    }

    private static Object a(com.google.gson.internal.n nVar, Class cls) {
        return nVar.g(TypeToken.get(cls), true).a();
    }

    private static g7.b b(Class cls) {
        return (g7.b) cls.getAnnotation(g7.b.class);
    }

    private com.google.gson.l f(Class cls, com.google.gson.l lVar) {
        com.google.gson.l lVar2 = (com.google.gson.l) this.f12291c.putIfAbsent(cls, lVar);
        return lVar2 != null ? lVar2 : lVar;
    }

    com.google.gson.k c(com.google.gson.internal.n nVar, Gson gson, TypeToken typeToken, g7.b bVar, boolean z10) {
        com.google.gson.k kVarD;
        Object objA = a(nVar, bVar.value());
        boolean zNullSafe = bVar.nullSafe();
        if (objA instanceof com.google.gson.k) {
            kVarD = (com.google.gson.k) objA;
        } else {
            if (!(objA instanceof com.google.gson.l)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            com.google.gson.l lVarF = (com.google.gson.l) objA;
            if (z10) {
                lVarF = f(typeToken.getRawType(), lVarF);
            }
            kVarD = lVarF.d(gson, typeToken);
        }
        return (kVarD == null || !zNullSafe) ? kVarD : kVarD.a();
    }

    @Override // com.google.gson.l
    public com.google.gson.k d(Gson gson, TypeToken typeToken) {
        g7.b bVarB = b(typeToken.getRawType());
        if (bVarB == null) {
            return null;
        }
        return c(this.f12290a, gson, typeToken, bVarB, true);
    }

    public boolean e(TypeToken typeToken, com.google.gson.l lVar) {
        Objects.requireNonNull(typeToken);
        Objects.requireNonNull(lVar);
        if (lVar == f12288e) {
            return true;
        }
        Class rawType = typeToken.getRawType();
        com.google.gson.l lVar2 = (com.google.gson.l) this.f12291c.get(rawType);
        if (lVar2 != null) {
            return lVar2 == lVar;
        }
        g7.b bVarB = b(rawType);
        if (bVarB == null) {
            return false;
        }
        Class clsValue = bVarB.value();
        return com.google.gson.l.class.isAssignableFrom(clsValue) && f(rawType, (com.google.gson.l) a(this.f12290a, clsValue)) == lVar;
    }
}
