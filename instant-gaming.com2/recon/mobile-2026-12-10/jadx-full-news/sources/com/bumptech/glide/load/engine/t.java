package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class t implements e, e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f6948a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f6949c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile int f6950e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile b f6951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Object f6952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile a3.n.a f6953j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile c f6954k;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements com.bumptech.glide.load.data.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a3.n.a f6955a;

        a(a3.n.a aVar) {
            this.f6955a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            if (t.this.g(this.f6955a)) {
                t.this.i(this.f6955a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Object obj) {
            if (t.this.g(this.f6955a)) {
                t.this.h(this.f6955a, obj);
            }
        }
    }

    t(f fVar, e.a aVar) {
        this.f6948a = fVar;
        this.f6949c = aVar;
    }

    private boolean e(Object obj) throws Throwable {
        Throwable th;
        long jB = p3.g.b();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.e eVarO = this.f6948a.o(obj);
            Object objA = eVarO.a();
            u2.a aVarQ = this.f6948a.q(objA);
            d dVar = new d(aVarQ, objA, this.f6948a.k());
            c cVar = new c(this.f6953j.f181a, this.f6948a.p());
            y2.a aVarD = this.f6948a.d();
            aVarD.a(cVar, dVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                cVar.toString();
                Objects.toString(obj);
                Objects.toString(aVarQ);
                p3.g.a(jB);
            }
            if (aVarD.b(cVar) != null) {
                this.f6954k = cVar;
                this.f6951h = new b(Collections.singletonList(this.f6953j.f181a), this.f6948a, this);
                this.f6953j.f183c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.f6954k);
                Objects.toString(obj);
            }
            try {
                this.f6949c.c(this.f6953j.f181a, eVarO.a(), this.f6953j.f183c, this.f6953j.f183c.d(), this.f6953j.f181a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                if (z10) {
                    throw th;
                }
                this.f6953j.f183c.b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean f() {
        return this.f6950e < this.f6948a.g().size();
    }

    private void j(a3.n.a aVar) {
        this.f6953j.f183c.e(this.f6948a.l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void a(u2.b bVar, Exception exc, com.bumptech.glide.load.data.d dVar, DataSource dataSource) {
        this.f6949c.a(bVar, exc, dVar, this.f6953j.f183c.d());
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean b() {
        if (this.f6952i != null) {
            Object obj = this.f6952i;
            this.f6952i = null;
            try {
                if (!e(obj)) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        if (this.f6951h != null && this.f6951h.b()) {
            return true;
        }
        this.f6951h = null;
        this.f6953j = null;
        boolean z10 = false;
        while (!z10 && f()) {
            List listG = this.f6948a.g();
            int i10 = this.f6950e;
            this.f6950e = i10 + 1;
            this.f6953j = (a3.n.a) listG.get(i10);
            if (this.f6953j != null && (this.f6948a.e().c(this.f6953j.f183c.d()) || this.f6948a.u(this.f6953j.f183c.a()))) {
                j(this.f6953j);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void c(u2.b bVar, Object obj, com.bumptech.glide.load.data.d dVar, DataSource dataSource, u2.b bVar2) {
        this.f6949c.c(bVar, obj, dVar, this.f6953j.f183c.d(), bVar);
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        a3.n.a aVar = this.f6953j;
        if (aVar != null) {
            aVar.f183c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void d() {
        throw new UnsupportedOperationException();
    }

    boolean g(a3.n.a aVar) {
        a3.n.a aVar2 = this.f6953j;
        return aVar2 != null && aVar2 == aVar;
    }

    void h(a3.n.a aVar, Object obj) {
        w2.a aVarE = this.f6948a.e();
        if (obj != null && aVarE.c(aVar.f183c.d())) {
            this.f6952i = obj;
            this.f6949c.d();
        } else {
            e.a aVar2 = this.f6949c;
            u2.b bVar = aVar.f181a;
            com.bumptech.glide.load.data.d dVar = aVar.f183c;
            aVar2.c(bVar, obj, dVar, dVar.d(), this.f6954k);
        }
    }

    void i(a3.n.a aVar, Exception exc) {
        e.a aVar2 = this.f6949c;
        c cVar = this.f6954k;
        com.bumptech.glide.load.data.d dVar = aVar.f183c;
        aVar2.a(cVar, exc, dVar, dVar.d());
    }
}
