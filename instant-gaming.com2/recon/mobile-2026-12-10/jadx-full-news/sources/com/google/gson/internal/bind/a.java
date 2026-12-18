package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.google.gson.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.l f12254c = new C0149a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f12255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.gson.k f12256b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0149a implements com.google.gson.l {
        C0149a() {
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            Type type = typeToken.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type typeG = com.google.gson.internal.p.g(type);
            return new a(gson, gson.getAdapter(TypeToken.get(typeG)), com.google.gson.internal.p.k(typeG));
        }
    }

    public a(Gson gson, com.google.gson.k kVar, Class cls) {
        this.f12256b = new o(gson, kVar, cls);
        this.f12255a = cls;
    }

    @Override // com.google.gson.k
    public Object b(j7.a aVar) throws IOException {
        if (aVar.w0() == JsonToken.NULL) {
            aVar.j0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.b();
        while (aVar.E()) {
            arrayList.add(this.f12256b.b(aVar));
        }
        aVar.n();
        int size = arrayList.size();
        if (!this.f12255a.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f12255a, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) this.f12255a, size);
        for (int i10 = 0; i10 < size; i10++) {
            Array.set(objNewInstance, i10, arrayList.get(i10));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.k
    public void d(j7.b bVar, Object obj) throws IOException {
        if (obj == null) {
            bVar.J();
            return;
        }
        bVar.e();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f12256b.d(bVar, Array.get(obj, i10));
        }
        bVar.n();
    }
}
