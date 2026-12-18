package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.internal.t;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.google.gson.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.n f12257a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.gson.k f12258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f12259b;

        a(com.google.gson.k kVar, t tVar) {
            this.f12258a = kVar;
            this.f12259b = tVar;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            Collection collection = (Collection) this.f12259b.a();
            aVar.b();
            while (aVar.E()) {
                collection.add(this.f12258a.b(aVar));
            }
            aVar.n();
            return collection;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Collection collection) throws IOException {
            if (collection == null) {
                bVar.J();
                return;
            }
            bVar.e();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                this.f12258a.d(bVar, it.next());
            }
            bVar.n();
        }
    }

    public b(com.google.gson.internal.n nVar) {
        this.f12257a = nVar;
    }

    @Override // com.google.gson.l
    public com.google.gson.k d(Gson gson, TypeToken typeToken) {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type typeH = com.google.gson.internal.p.h(type, rawType);
        return new a(new o(gson, gson.getAdapter(TypeToken.get(typeH)), typeH), this.f12257a.g(typeToken, false));
    }
}
