package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f6822a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f6823b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.d f6824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f6825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class f6828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DecodeJob.e f6829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u2.d f6830i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f6831j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class f6832k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f6833l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f6834m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private u2.b f6835n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Priority f6836o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private w2.a f6837p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6838q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6839r;

    f() {
    }

    void a() {
        this.f6824c = null;
        this.f6825d = null;
        this.f6835n = null;
        this.f6828g = null;
        this.f6832k = null;
        this.f6830i = null;
        this.f6836o = null;
        this.f6831j = null;
        this.f6837p = null;
        this.f6822a.clear();
        this.f6833l = false;
        this.f6823b.clear();
        this.f6834m = false;
    }

    x2.b b() {
        return this.f6824c.a();
    }

    List c() {
        if (!this.f6834m) {
            this.f6834m = true;
            this.f6823b.clear();
            List listG = g();
            int size = listG.size();
            for (int i10 = 0; i10 < size; i10++) {
                a3.n.a aVar = (a3.n.a) listG.get(i10);
                if (!this.f6823b.contains(aVar.f181a)) {
                    this.f6823b.add(aVar.f181a);
                }
                for (int i11 = 0; i11 < aVar.f182b.size(); i11++) {
                    if (!this.f6823b.contains(aVar.f182b.get(i11))) {
                        this.f6823b.add((u2.b) aVar.f182b.get(i11));
                    }
                }
            }
        }
        return this.f6823b;
    }

    y2.a d() {
        return this.f6829h.a();
    }

    w2.a e() {
        return this.f6837p;
    }

    int f() {
        return this.f6827f;
    }

    List g() {
        if (!this.f6833l) {
            this.f6833l = true;
            this.f6822a.clear();
            List listI = this.f6824c.h().i(this.f6825d);
            int size = listI.size();
            for (int i10 = 0; i10 < size; i10++) {
                a3.n.a aVarB = ((a3.n) listI.get(i10)).b(this.f6825d, this.f6826e, this.f6827f, this.f6830i);
                if (aVarB != null) {
                    this.f6822a.add(aVarB);
                }
            }
        }
        return this.f6822a;
    }

    o h(Class cls) {
        return this.f6824c.h().h(cls, this.f6828g, this.f6832k);
    }

    Class i() {
        return this.f6825d.getClass();
    }

    List j(File file) {
        return this.f6824c.h().i(file);
    }

    u2.d k() {
        return this.f6830i;
    }

    Priority l() {
        return this.f6836o;
    }

    List m() {
        return this.f6824c.h().j(this.f6825d.getClass(), this.f6828g, this.f6832k);
    }

    u2.f n(w2.c cVar) {
        return this.f6824c.h().k(cVar);
    }

    com.bumptech.glide.load.data.e o(Object obj) {
        return this.f6824c.h().l(obj);
    }

    u2.b p() {
        return this.f6835n;
    }

    u2.a q(Object obj) {
        return this.f6824c.h().m(obj);
    }

    Class r() {
        return this.f6832k;
    }

    u2.g s(Class cls) {
        u2.g gVar = (u2.g) this.f6831j.get(cls);
        if (gVar == null) {
            for (Map.Entry entry : this.f6831j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    gVar = (u2.g) entry.getValue();
                    break;
                }
            }
        }
        if (gVar != null) {
            return gVar;
        }
        if (!this.f6831j.isEmpty() || !this.f6838q) {
            return c3.j.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int t() {
        return this.f6826e;
    }

    boolean u(Class cls) {
        return h(cls) != null;
    }

    void v(com.bumptech.glide.d dVar, Object obj, u2.b bVar, int i10, int i11, w2.a aVar, Class cls, Class cls2, Priority priority, u2.d dVar2, Map map, boolean z10, boolean z11, DecodeJob.e eVar) {
        this.f6824c = dVar;
        this.f6825d = obj;
        this.f6835n = bVar;
        this.f6826e = i10;
        this.f6827f = i11;
        this.f6837p = aVar;
        this.f6828g = cls;
        this.f6829h = eVar;
        this.f6832k = cls2;
        this.f6836o = priority;
        this.f6830i = dVar2;
        this.f6831j = map;
        this.f6838q = z10;
        this.f6839r = z11;
    }

    boolean w(w2.c cVar) {
        return this.f6824c.h().n(cVar);
    }

    boolean x() {
        return this.f6839r;
    }

    boolean y(u2.b bVar) {
        List listG = g();
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((a3.n.a) listG.get(i10)).f181a.equals(bVar)) {
                return true;
            }
        }
        return false;
    }
}
