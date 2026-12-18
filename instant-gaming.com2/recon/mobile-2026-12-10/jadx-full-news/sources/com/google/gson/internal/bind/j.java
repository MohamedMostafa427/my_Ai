package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.r;
import com.google.gson.internal.t;
import com.google.gson.internal.x;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements com.google.gson.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.n f12306a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f12307c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class a extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.gson.k f12308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.gson.k f12309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final t f12310c;

        a(com.google.gson.k kVar, com.google.gson.k kVar2, t tVar) {
            this.f12308a = kVar;
            this.f12309b = kVar2;
            this.f12310c = tVar;
        }

        private String e(com.google.gson.f fVar) {
            if (!fVar.j()) {
                if (fVar.h()) {
                    return "null";
                }
                throw new AssertionError();
            }
            com.google.gson.i iVarF = fVar.f();
            if (iVarF.x()) {
                return String.valueOf(iVarF.t());
            }
            if (iVarF.v()) {
                return Boolean.toString(iVarF.p());
            }
            if (iVarF.y()) {
                return iVarF.u();
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map b(j7.a aVar) throws IOException {
            JsonToken jsonTokenW0 = aVar.w0();
            if (jsonTokenW0 == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            Map map = (Map) this.f12310c.a();
            if (jsonTokenW0 != JsonToken.BEGIN_ARRAY) {
                aVar.d();
                while (aVar.E()) {
                    r.f12426a.a(aVar);
                    Object objB = this.f12308a.b(aVar);
                    Object objB2 = this.f12309b.b(aVar);
                    if (map.containsKey(objB)) {
                        throw new JsonSyntaxException("duplicate key: " + objB);
                    }
                    map.put(objB, objB2);
                }
                aVar.o();
                return map;
            }
            aVar.b();
            while (aVar.E()) {
                aVar.b();
                Object objB3 = this.f12308a.b(aVar);
                Object objB4 = this.f12309b.b(aVar);
                if (map.containsKey(objB3)) {
                    throw new JsonSyntaxException("duplicate key: " + objB3);
                }
                map.put(objB3, objB4);
                aVar.n();
            }
            aVar.n();
            return map;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Map map) throws IOException {
            if (map == null) {
                bVar.J();
                return;
            }
            if (!j.this.f12307c) {
                bVar.f();
                for (Map.Entry entry : map.entrySet()) {
                    bVar.E(String.valueOf(entry.getKey()));
                    this.f12309b.d(bVar, entry.getValue());
                }
                bVar.o();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i10 = 0;
            boolean z10 = false;
            for (Map.Entry entry2 : map.entrySet()) {
                com.google.gson.f fVarC = this.f12308a.c(entry2.getKey());
                arrayList.add(fVarC);
                arrayList2.add(entry2.getValue());
                z10 |= fVarC.g() || fVarC.i();
            }
            if (!z10) {
                bVar.f();
                int size = arrayList.size();
                while (i10 < size) {
                    bVar.E(e((com.google.gson.f) arrayList.get(i10)));
                    this.f12309b.d(bVar, arrayList2.get(i10));
                    i10++;
                }
                bVar.o();
                return;
            }
            bVar.e();
            int size2 = arrayList.size();
            while (i10 < size2) {
                bVar.e();
                x.a((com.google.gson.f) arrayList.get(i10), bVar);
                this.f12309b.d(bVar, arrayList2.get(i10));
                bVar.n();
                i10++;
            }
            bVar.n();
        }
    }

    public j(com.google.gson.internal.n nVar, boolean z10) {
        this.f12306a = nVar;
        this.f12307c = z10;
    }

    private com.google.gson.k a(Gson gson, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? p.f12358f : gson.getAdapter(TypeToken.get(type));
    }

    @Override // com.google.gson.l
    public com.google.gson.k d(Gson gson, TypeToken typeToken) {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type[] typeArrJ = com.google.gson.internal.p.j(type, rawType);
        Type type2 = typeArrJ[0];
        Type type3 = typeArrJ[1];
        return new a(new o(gson, a(gson, type2), type2), new o(gson, gson.getAdapter(TypeToken.get(type3)), type3), this.f12306a.g(typeToken, false));
    }
}
