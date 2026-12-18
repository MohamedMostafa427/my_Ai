package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f6918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.d f6919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f6920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6921d;

    public o(Class cls, Class cls2, Class cls3, List list, p0.d dVar) {
        this.f6918a = cls;
        this.f6919b = dVar;
        this.f6920c = (List) p3.k.d(list);
        this.f6921d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private w2.c b(com.bumptech.glide.load.data.e eVar, u2.d dVar, int i10, int i11, g.a aVar, List list) throws GlideException {
        int size = this.f6920c.size();
        w2.c cVarA = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                cVarA = ((g) this.f6920c.get(i12)).a(eVar, i10, i11, dVar, aVar);
            } catch (GlideException e10) {
                list.add(e10);
            }
            if (cVarA != null) {
                break;
            }
        }
        if (cVarA != null) {
            return cVarA;
        }
        throw new GlideException(this.f6921d, new ArrayList(list));
    }

    public w2.c a(com.bumptech.glide.load.data.e eVar, u2.d dVar, int i10, int i11, g.a aVar) {
        List list = (List) p3.k.e((List) this.f6919b.b());
        try {
            return b(eVar, dVar, i10, i11, aVar, list);
        } finally {
            this.f6919b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f6920c.toArray()) + '}';
    }
}
