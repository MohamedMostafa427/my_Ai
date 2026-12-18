package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class o extends com.google.gson.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f12346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.gson.k f12347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f12348c;

    o(Gson gson, com.google.gson.k kVar, Type type) {
        this.f12346a = gson;
        this.f12347b = kVar;
        this.f12348c = type;
    }

    private static Type e(Type type, Object obj) {
        if (obj != null) {
            return ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type;
        }
        return type;
    }

    private static boolean f(com.google.gson.k kVar) {
        com.google.gson.k kVarE;
        while ((kVar instanceof n) && (kVarE = ((n) kVar).e()) != kVar) {
            kVar = kVarE;
        }
        return kVar instanceof m.c;
    }

    @Override // com.google.gson.k
    public Object b(j7.a aVar) {
        return this.f12347b.b(aVar);
    }

    @Override // com.google.gson.k
    public void d(j7.b bVar, Object obj) {
        com.google.gson.k adapter = this.f12347b;
        Type typeE = e(this.f12348c, obj);
        if (typeE != this.f12348c) {
            adapter = this.f12346a.getAdapter(TypeToken.get(typeE));
            if ((adapter instanceof m.c) && !f(this.f12347b)) {
                adapter = this.f12347b;
            }
        }
        adapter.d(bVar, obj);
    }
}
