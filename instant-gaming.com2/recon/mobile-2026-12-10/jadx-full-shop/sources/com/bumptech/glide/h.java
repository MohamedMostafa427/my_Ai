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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class h implements ComponentCallbacks2, l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final l3.e f6678q = (l3.e) l3.e.W(Bitmap.class).K();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final l3.e f6679r = (l3.e) l3.e.W(g3.c.class).K();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final l3.e f6680s = (l3.e) ((l3.e) l3.e.X(w2.a.f17926c).M(Priority.LOW)).R(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.bumptech.glide.b f6681a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Context f6682c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final j f6683e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q f6684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p f6685i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final s f6686j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f6687k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i3.b f6688l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CopyOnWriteArrayList f6689m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private l3.e f6690n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6691o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6692p;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.f6683e.c(hVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class b implements i3.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f6694a;

        b(q qVar) {
            this.f6694a = qVar;
        }

        @Override // i3.b.a
        public void a(boolean z10) {
            if (z10) {
                synchronized (h.this) {
                    this.f6694a.e();
                }
            }
        }
    }

    public h(com.bumptech.glide.b bVar, j jVar, p pVar, Context context) {
        this(bVar, jVar, pVar, new q(), bVar.g(), context);
    }

    private synchronized void l() {
        try {
            Iterator it = this.f6686j.f().iterator();
            while (it.hasNext()) {
                k((m3.d) it.next());
            }
            this.f6686j.b();
        } catch (Throwable th) {
            throw th;
        }
    }

    private void w(m3.d dVar) {
        boolean zV = v(dVar);
        l3.b bVarH = dVar.h();
        if (zV || this.f6681a.p(dVar) || bVarH == null) {
            return;
        }
        dVar.j(null);
        bVarH.clear();
    }

    public g b(Class cls) {
        return new g(this.f6681a, this, cls, this.f6682c);
    }

    public g f() {
        return b(Bitmap.class).d(f6678q);
    }

    public void k(m3.d dVar) {
        if (dVar == null) {
            return;
        }
        w(dVar);
    }

    List m() {
        return this.f6689m;
    }

    synchronized l3.e n() {
        return this.f6690n;
    }

    i o(Class cls) {
        return this.f6681a.i().d(cls);
    }

    @Override // i3.l
    public synchronized void onDestroy() {
        this.f6686j.onDestroy();
        l();
        this.f6684h.b();
        this.f6683e.f(this);
        this.f6683e.f(this.f6688l);
        p3.l.x(this.f6687k);
        this.f6681a.s(this);
    }

    @Override // i3.l
    public synchronized void onStart() {
        s();
        this.f6686j.onStart();
    }

    @Override // i3.l
    public synchronized void onStop() {
        try {
            this.f6686j.onStop();
            if (this.f6692p) {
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
        if (i10 == 60 && this.f6691o) {
            q();
        }
    }

    public synchronized void p() {
        this.f6684h.c();
    }

    public synchronized void q() {
        p();
        Iterator it = this.f6685i.a().iterator();
        while (it.hasNext()) {
            ((h) it.next()).p();
        }
    }

    public synchronized void r() {
        this.f6684h.d();
    }

    public synchronized void s() {
        this.f6684h.f();
    }

    protected synchronized void t(l3.e eVar) {
        this.f6690n = (l3.e) ((l3.e) eVar.clone()).e();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f6684h + ", treeNode=" + this.f6685i + "}";
    }

    synchronized void u(m3.d dVar, l3.b bVar) {
        this.f6686j.k(dVar);
        this.f6684h.g(bVar);
    }

    synchronized boolean v(m3.d dVar) {
        l3.b bVarH = dVar.h();
        if (bVarH == null) {
            return true;
        }
        if (!this.f6684h.a(bVarH)) {
            return false;
        }
        this.f6686j.l(dVar);
        dVar.j(null);
        return true;
    }

    h(com.bumptech.glide.b bVar, j jVar, p pVar, q qVar, i3.c cVar, Context context) {
        this.f6686j = new s();
        a aVar = new a();
        this.f6687k = aVar;
        this.f6681a = bVar;
        this.f6683e = jVar;
        this.f6685i = pVar;
        this.f6684h = qVar;
        this.f6682c = context;
        i3.b bVarA = cVar.a(context.getApplicationContext(), new b(qVar));
        this.f6688l = bVarA;
        bVar.o(this);
        if (p3.l.r()) {
            p3.l.w(aVar);
        } else {
            jVar.c(this);
        }
        jVar.c(bVarA);
        this.f6689m = new CopyOnWriteArrayList(bVar.i().b());
        t(bVar.i().c());
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
