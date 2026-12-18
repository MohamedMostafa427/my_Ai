package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f6931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.d f6932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f6933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6934d;

    public o(Class cls, Class cls2, Class cls3, List list, p0.d dVar) {
        this.f6931a = cls;
        this.f6932b = dVar;
        this.f6933c = (List) p3.k.d(list);
        this.f6934d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private w2.c b(com.bumptech.glide.load.data.e eVar, u2.d dVar, int i10, int i11, g.a aVar, List list) throws GlideException {
        int size = this.f6933c.size();
        w2.c cVarA = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                cVarA = ((g) this.f6933c.get(i12)).a(eVar, i10, i11, dVar, aVar);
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
        throw new GlideException(this.f6934d, new ArrayList(list));
    }

    public w2.c a(com.bumptech.glide.load.data.e eVar, u2.d dVar, int i10, int i11, g.a aVar) {
        List list = (List) p3.k.e((List) this.f6932b.b());
        try {
            return b(eVar, dVar, i10, i11, aVar, list);
        } finally {
            this.f6932b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f6933c.toArray()) + '}';
    }
}
