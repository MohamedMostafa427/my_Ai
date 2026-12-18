package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class o extends com.google.gson.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f12360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.gson.k f12361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f12362c;

    o(Gson gson, com.google.gson.k kVar, Type type) {
        this.f12360a = gson;
        this.f12361b = kVar;
        this.f12362c = type;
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
        return this.f12361b.b(aVar);
    }

    @Override // com.google.gson.k
    public void d(j7.b bVar, Object obj) {
        com.google.gson.k adapter = this.f12361b;
        Type typeE = e(this.f12362c, obj);
        if (typeE != this.f12362c) {
            adapter = this.f12360a.getAdapter(TypeToken.get(typeE));
            if ((adapter instanceof m.c) && !f(this.f12361b)) {
                adapter = this.f12361b;
            }
        }
        adapter.d(bVar, obj);
    }
}
