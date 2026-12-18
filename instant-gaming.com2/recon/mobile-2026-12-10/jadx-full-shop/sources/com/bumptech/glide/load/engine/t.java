package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class t implements e, e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f6961a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f6962c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile int f6963e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile b f6964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Object f6965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile a3.n.a f6966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile c f6967k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements com.bumptech.glide.load.data.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a3.n.a f6968a;

        a(a3.n.a aVar) {
            this.f6968a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            if (t.this.g(this.f6968a)) {
                t.this.i(this.f6968a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Object obj) {
            if (t.this.g(this.f6968a)) {
                t.this.h(this.f6968a, obj);
            }
        }
    }

    t(f fVar, e.a aVar) {
        this.f6961a = fVar;
        this.f6962c = aVar;
    }

    private boolean e(Object obj) throws Throwable {
        Throwable th;
        long jB = p3.g.b();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.e eVarO = this.f6961a.o(obj);
            Object objA = eVarO.a();
            u2.a aVarQ = this.f6961a.q(objA);
            d dVar = new d(aVarQ, objA, this.f6961a.k());
            c cVar = new c(this.f6966j.f177a, this.f6961a.p());
            y2.a aVarD = this.f6961a.d();
            aVarD.a(cVar, dVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                cVar.toString();
                Objects.toString(obj);
                Objects.toString(aVarQ);
                p3.g.a(jB);
            }
            if (aVarD.b(cVar) != null) {
                this.f6967k = cVar;
                this.f6964h = new b(Collections.singletonList(this.f6966j.f177a), this.f6961a, this);
                this.f6966j.f179c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.f6967k);
                Objects.toString(obj);
            }
            try {
                this.f6962c.c(this.f6966j.f177a, eVarO.a(), this.f6966j.f179c, this.f6966j.f179c.d(), this.f6966j.f177a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                if (z10) {
                    throw th;
                }
                this.f6966j.f179c.b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean f() {
        return this.f6963e < this.f6961a.g().size();
    }

    private void j(a3.n.a aVar) {
        this.f6966j.f179c.e(this.f6961a.l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void a(u2.b bVar, Exception exc, com.bumptech.glide.load.data.d dVar, DataSource dataSource) {
        this.f6962c.a(bVar, exc, dVar, this.f6966j.f179c.d());
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean b() {
        if (this.f6965i != null) {
            Object obj = this.f6965i;
            this.f6965i = null;
            try {
                if (!e(obj)) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        if (this.f6964h != null && this.f6964h.b()) {
            return true;
        }
        this.f6964h = null;
        this.f6966j = null;
        boolean z10 = false;
        while (!z10 && f()) {
            List listG = this.f6961a.g();
            int i10 = this.f6963e;
            this.f6963e = i10 + 1;
            this.f6966j = (a3.n.a) listG.get(i10);
            if (this.f6966j != null && (this.f6961a.e().c(this.f6966j.f179c.d()) || this.f6961a.u(this.f6966j.f179c.a()))) {
                j(this.f6966j);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void c(u2.b bVar, Object obj, com.bumptech.glide.load.data.d dVar, DataSource dataSource, u2.b bVar2) {
        this.f6962c.c(bVar, obj, dVar, this.f6966j.f179c.d(), bVar);
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        a3.n.a aVar = this.f6966j;
        if (aVar != null) {
            aVar.f179c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void d() {
        throw new UnsupportedOperationException();
    }

    boolean g(a3.n.a aVar) {
        a3.n.a aVar2 = this.f6966j;
        return aVar2 != null && aVar2 == aVar;
    }

    void h(a3.n.a aVar, Object obj) {
        w2.a aVarE = this.f6961a.e();
        if (obj != null && aVarE.c(aVar.f179c.d())) {
            this.f6965i = obj;
            this.f6962c.d();
        } else {
            e.a aVar2 = this.f6962c;
            u2.b bVar = aVar.f177a;
            com.bumptech.glide.load.data.d dVar = aVar.f179c;
            aVar2.c(bVar, obj, dVar, dVar.d(), this.f6967k);
        }
    }

    void i(a3.n.a aVar, Exception exc) {
        e.a aVar2 = this.f6962c;
        c cVar = this.f6967k;
        com.bumptech.glide.load.data.d dVar = aVar.f179c;
        aVar2.a(cVar, exc, dVar, dVar.d());
    }
}
