package com.bumptech.glide.load.engine;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f6840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f6841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h3.e f6842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p0.d f6843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6844e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface a {
        w2.c a(w2.c cVar);
    }

    public g(Class cls, Class cls2, Class cls3, List list, h3.e eVar, p0.d dVar) {
        this.f6840a = cls;
        this.f6841b = list;
        this.f6842c = eVar;
        this.f6843d = dVar;
        this.f6844e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private w2.c b(com.bumptech.glide.load.data.e eVar, int i10, int i11, u2.d dVar) {
        List list = (List) p3.k.e((List) this.f6843d.b());
        try {
            return c(eVar, i10, i11, dVar, list);
        } finally {
            this.f6843d.a(list);
        }
    }

    private w2.c c(com.bumptech.glide.load.data.e eVar, int i10, int i11, u2.d dVar, List list) throws GlideException {
        int size = this.f6841b.size();
        w2.c cVarB = null;
        for (int i12 = 0; i12 < size; i12++) {
            u2.e eVar2 = (u2.e) this.f6841b.get(i12);
            try {
                if (eVar2.a(eVar.a(), dVar)) {
                    cVarB = eVar2.b(eVar.a(), i10, i11, dVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(eVar2);
                }
                list.add(e10);
            }
            if (cVarB != null) {
                break;
            }
        }
        if (cVarB != null) {
            return cVarB;
        }
        throw new GlideException(this.f6844e, new ArrayList(list));
    }

    public w2.c a(com.bumptech.glide.load.data.e eVar, int i10, int i11, u2.d dVar, a aVar) {
        return this.f6842c.a(aVar.a(b(eVar, i10, i11, dVar)), dVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f6840a + ", decoders=" + this.f6841b + ", transcoder=" + this.f6842c + '}';
    }
}
