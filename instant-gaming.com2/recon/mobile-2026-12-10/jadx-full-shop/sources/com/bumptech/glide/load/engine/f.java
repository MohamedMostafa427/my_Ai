package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f6835a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f6836b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.d f6837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f6838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class f6841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DecodeJob.e f6842h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u2.d f6843i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f6844j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class f6845k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f6846l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f6847m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private u2.b f6848n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Priority f6849o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private w2.a f6850p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6851q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6852r;

    f() {
    }

    void a() {
        this.f6837c = null;
        this.f6838d = null;
        this.f6848n = null;
        this.f6841g = null;
        this.f6845k = null;
        this.f6843i = null;
        this.f6849o = null;
        this.f6844j = null;
        this.f6850p = null;
        this.f6835a.clear();
        this.f6846l = false;
        this.f6836b.clear();
        this.f6847m = false;
    }

    x2.b b() {
        return this.f6837c.a();
    }

    List c() {
        if (!this.f6847m) {
            this.f6847m = true;
            this.f6836b.clear();
            List listG = g();
            int size = listG.size();
            for (int i10 = 0; i10 < size; i10++) {
                a3.n.a aVar = (a3.n.a) listG.get(i10);
                if (!this.f6836b.contains(aVar.f177a)) {
                    this.f6836b.add(aVar.f177a);
                }
                for (int i11 = 0; i11 < aVar.f178b.size(); i11++) {
                    if (!this.f6836b.contains(aVar.f178b.get(i11))) {
                        this.f6836b.add((u2.b) aVar.f178b.get(i11));
                    }
                }
            }
        }
        return this.f6836b;
    }

    y2.a d() {
        return this.f6842h.a();
    }

    w2.a e() {
        return this.f6850p;
    }

    int f() {
        return this.f6840f;
    }

    List g() {
        if (!this.f6846l) {
            this.f6846l = true;
            this.f6835a.clear();
            List listI = this.f6837c.h().i(this.f6838d);
            int size = listI.size();
            for (int i10 = 0; i10 < size; i10++) {
                a3.n.a aVarB = ((a3.n) listI.get(i10)).b(this.f6838d, this.f6839e, this.f6840f, this.f6843i);
                if (aVarB != null) {
                    this.f6835a.add(aVarB);
                }
            }
        }
        return this.f6835a;
    }

    o h(Class cls) {
        return this.f6837c.h().h(cls, this.f6841g, this.f6845k);
    }

    Class i() {
        return this.f6838d.getClass();
    }

    List j(File file) {
        return this.f6837c.h().i(file);
    }

    u2.d k() {
        return this.f6843i;
    }

    Priority l() {
        return this.f6849o;
    }

    List m() {
        return this.f6837c.h().j(this.f6838d.getClass(), this.f6841g, this.f6845k);
    }

    u2.f n(w2.c cVar) {
        return this.f6837c.h().k(cVar);
    }

    com.bumptech.glide.load.data.e o(Object obj) {
        return this.f6837c.h().l(obj);
    }

    u2.b p() {
        return this.f6848n;
    }

    u2.a q(Object obj) {
        return this.f6837c.h().m(obj);
    }

    Class r() {
        return this.f6845k;
    }

    u2.g s(Class cls) {
        u2.g gVar = (u2.g) this.f6844j.get(cls);
        if (gVar == null) {
            for (Map.Entry entry : this.f6844j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    gVar = (u2.g) entry.getValue();
                    break;
                }
            }
        }
        if (gVar != null) {
            return gVar;
        }
        if (!this.f6844j.isEmpty() || !this.f6851q) {
            return c3.j.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int t() {
        return this.f6839e;
    }

    boolean u(Class cls) {
        return h(cls) != null;
    }

    void v(com.bumptech.glide.d dVar, Object obj, u2.b bVar, int i10, int i11, w2.a aVar, Class cls, Class cls2, Priority priority, u2.d dVar2, Map map, boolean z10, boolean z11, DecodeJob.e eVar) {
        this.f6837c = dVar;
        this.f6838d = obj;
        this.f6848n = bVar;
        this.f6839e = i10;
        this.f6840f = i11;
        this.f6850p = aVar;
        this.f6841g = cls;
        this.f6842h = eVar;
        this.f6845k = cls2;
        this.f6849o = priority;
        this.f6843i = dVar2;
        this.f6844j = map;
        this.f6851q = z10;
        this.f6852r = z11;
    }

    boolean w(w2.c cVar) {
        return this.f6837c.h().n(cVar);
    }

    boolean x() {
        return this.f6852r;
    }

    boolean y(u2.b bVar) {
        List listG = g();
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((a3.n.a) listG.get(i10)).f177a.equals(bVar)) {
                return true;
            }
        }
        return false;
    }
}
