package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.reflect.TypeToken;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
class c extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final l f12431b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f12432a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements l {
        a() {
        }

        @Override // com.google.gson.l
        public k d(Gson gson, TypeToken typeToken) {
            a aVar = null;
            if (typeToken.getRawType() == Timestamp.class) {
                return new c(gson.getAdapter(Date.class), aVar);
            }
            return null;
        }
    }

    /* synthetic */ c(k kVar, a aVar) {
        this(kVar);
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp b(j7.a aVar) {
        Date date = (Date) this.f12432a.b(aVar);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(j7.b bVar, Timestamp timestamp) {
        this.f12432a.d(bVar, timestamp);
    }

    private c(k kVar) {
        this.f12432a = kVar;
    }
}
