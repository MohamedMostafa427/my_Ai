package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import i3.j;
import i3.l;
import i3.p;
import i3.q;
import i3.s;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h implements ComponentCallbacks2, l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final l3.e f6665q = (l3.e) l3.e.W(Bitmap.class).K();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final l3.e f6666r = (l3.e) l3.e.W(g3.c.class).K();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final l3.e f6667s = (l3.e) ((l3.e) l3.e.X(w2.a.f17911c).M(Priority.LOW)).R(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.bumptech.glide.b f6668a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Context f6669c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final j f6670e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q f6671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p f6672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final s f6673j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f6674k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i3.b f6675l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CopyOnWriteArrayList f6676m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private l3.e f6677n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6678o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6679p;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.f6670e.c(hVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class b implements i3.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f6681a;

        b(q qVar) {
            this.f6681a = qVar;
        }

        @Override // i3.b.a
        public void a(boolean z10) {
            if (z10) {
                synchronized (h.this) {
                    this.f6681a.e();
                }
            }
        }
    }

    public h(com.bumptech.glide.b bVar, j jVar, p pVar, Context context) {
        this(bVar, jVar, pVar, new q(), bVar.g(), context);
    }

    private synchronized void l() {
        try {
            Iterator it = this.f6673j.f().iterator();
            while (it.hasNext()) {
                k((m3.d) it.next());
            }
            this.f6673j.b();
        } catch (Throwable th) {
            throw th;
        }
    }

    private void w(m3.d dVar) {
        boolean zV = v(dVar);
        l3.b bVarH = dVar.h();
        if (zV || this.f6668a.p(dVar) || bVarH == null) {
            return;
        }
        dVar.j(null);
        bVarH.clear();
    }

    public g b(Class cls) {
        return new g(this.f6668a, this, cls, this.f6669c);
    }

    public g f() {
        return b(Bitmap.class).d(f6665q);
    }

    public void k(m3.d dVar) {
        if (dVar == null) {
            return;
        }
        w(dVar);
    }

    List m() {
        return this.f6676m;
    }

    synchronized l3.e n() {
        return this.f6677n;
    }

    i o(Class cls) {
        return this.f6668a.i().d(cls);
    }

    @Override // i3.l
    public synchronized void onDestroy() {
        this.f6673j.onDestroy();
        l();
        this.f6671h.b();
        this.f6670e.f(this);
        this.f6670e.f(this.f6675l);
        p3.l.x(this.f6674k);
        this.f6668a.s(this);
    }

    @Override // i3.l
    public synchronized void onStart() {
        s();
        this.f6673j.onStart();
    }

    @Override // i3.l
    public synchronized void onStop() {
        try {
            this.f6673j.onStop();
            if (this.f6679p) {
                l();
            } else {
                r();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.f6678o) {
            q();
        }
    }

    public synchronized void p() {
        this.f6671h.c();
    }

    public synchronized void q() {
        p();
        Iterator it = this.f6672i.a().iterator();
        while (it.hasNext()) {
            ((h) it.next()).p();
        }
    }

    public synchronized void r() {
        this.f6671h.d();
    }

    public synchronized void s() {
        this.f6671h.f();
    }

    protected synchronized void t(l3.e eVar) {
        this.f6677n = (l3.e) ((l3.e) eVar.clone()).e();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f6671h + ", treeNode=" + this.f6672i + "}";
    }

    synchronized void u(m3.d dVar, l3.b bVar) {
        this.f6673j.k(dVar);
        this.f6671h.g(bVar);
    }

    synchronized boolean v(m3.d dVar) {
        l3.b bVarH = dVar.h();
        if (bVarH == null) {
            return true;
        }
        if (!this.f6671h.a(bVarH)) {
            return false;
        }
        this.f6673j.l(dVar);
        dVar.j(null);
        return true;
    }

    h(com.bumptech.glide.b bVar, j jVar, p pVar, q qVar, i3.c cVar, Context context) {
        this.f6673j = new s();
        a aVar = new a();
        this.f6674k = aVar;
        this.f6668a = bVar;
        this.f6670e = jVar;
        this.f6672i = pVar;
        this.f6671h = qVar;
        this.f6669c = context;
        i3.b bVarA = cVar.a(context.getApplicationContext(), new b(qVar));
        this.f6675l = bVarA;
        bVar.o(this);
        if (p3.l.r()) {
            p3.l.w(aVar);
        } else {
            jVar.c(this);
        }
        jVar.c(bVarA);
        this.f6676m = new CopyOnWriteArrayList(bVar.i().b());
        t(bVar.i().c());
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
