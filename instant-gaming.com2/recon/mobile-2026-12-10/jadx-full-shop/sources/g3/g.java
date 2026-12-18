package g3;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p3.k;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t2.a f13503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f13504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f13505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.bumptech.glide.h f13506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x2.d f13507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.g f13511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f13512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f13513k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f13514l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f13515m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private u2.g f13516n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f13517o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f13518p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f13519q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f13520r;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a extends m3.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Handler f13521h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final int f13522i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f13523j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Bitmap f13524k;

        a(Handler handler, int i10, long j10) {
            this.f13521h = handler;
            this.f13522i = i10;
            this.f13523j = j10;
        }

        Bitmap b() {
            return this.f13524k;
        }

        @Override // m3.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void g(Bitmap bitmap, n3.b bVar) {
            this.f13524k = bitmap;
            this.f13521h.sendMessageAtTime(this.f13521h.obtainMessage(1, this), this.f13523j);
        }

        @Override // m3.d
        public void i(Drawable drawable) {
            this.f13524k = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                g.this.m((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            g.this.f13506d.k((a) message.obj);
            return false;
        }
    }

    g(com.bumptech.glide.b bVar, t2.a aVar, int i10, int i11, u2.g gVar, Bitmap bitmap) {
        this(bVar.f(), com.bumptech.glide.b.t(bVar.h()), aVar, null, i(com.bumptech.glide.b.t(bVar.h()), i10, i11), gVar, bitmap);
    }

    private static u2.b g() {
        return new o3.b(Double.valueOf(Math.random()));
    }

    private static com.bumptech.glide.g i(com.bumptech.glide.h hVar, int i10, int i11) {
        return hVar.f().d(((l3.e) ((l3.e) l3.e.X(w2.a.f17925b).V(true)).R(true)).L(i10, i11));
    }

    private void l() {
        if (!this.f13508f || this.f13509g) {
            return;
        }
        if (this.f13510h) {
            k.b(this.f13517o == null, "Pending target must be null when starting from the first frame");
            this.f13503a.f();
            this.f13510h = false;
        }
        a aVar = this.f13517o;
        if (aVar != null) {
            this.f13517o = null;
            m(aVar);
            return;
        }
        this.f13509g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f13503a.d());
        this.f13503a.b();
        this.f13514l = new a(this.f13504b, this.f13503a.g(), jUptimeMillis);
        this.f13511i.d(l3.e.Y(g())).j0(this.f13503a).e0(this.f13514l);
    }

    private void n() {
        Bitmap bitmap = this.f13515m;
        if (bitmap != null) {
            this.f13507e.c(bitmap);
            this.f13515m = null;
        }
    }

    private void p() {
        if (this.f13508f) {
            return;
        }
        this.f13508f = true;
        this.f13513k = false;
        l();
    }

    private void q() {
        this.f13508f = false;
    }

    void a() {
        this.f13505c.clear();
        n();
        q();
        a aVar = this.f13512j;
        if (aVar != null) {
            this.f13506d.k(aVar);
            this.f13512j = null;
        }
        a aVar2 = this.f13514l;
        if (aVar2 != null) {
            this.f13506d.k(aVar2);
            this.f13514l = null;
        }
        a aVar3 = this.f13517o;
        if (aVar3 != null) {
            this.f13506d.k(aVar3);
            this.f13517o = null;
        }
        this.f13503a.clear();
        this.f13513k = true;
    }

    ByteBuffer b() {
        return this.f13503a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f13512j;
        return aVar != null ? aVar.b() : this.f13515m;
    }

    int d() {
        a aVar = this.f13512j;
        if (aVar != null) {
            return aVar.f13522i;
        }
        return -1;
    }

    Bitmap e() {
        return this.f13515m;
    }

    int f() {
        return this.f13503a.c();
    }

    int h() {
        return this.f13520r;
    }

    int j() {
        return this.f13503a.h() + this.f13518p;
    }

    int k() {
        return this.f13519q;
    }

    void m(a aVar) {
        this.f13509g = false;
        if (this.f13513k) {
            this.f13504b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f13508f) {
            if (this.f13510h) {
                this.f13504b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f13517o = aVar;
                return;
            }
        }
        if (aVar.b() != null) {
            n();
            a aVar2 = this.f13512j;
            this.f13512j = aVar;
            for (int size = this.f13505c.size() - 1; size >= 0; size--) {
                ((b) this.f13505c.get(size)).a();
            }
            if (aVar2 != null) {
                this.f13504b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    void o(u2.g gVar, Bitmap bitmap) {
        this.f13516n = (u2.g) k.e(gVar);
        this.f13515m = (Bitmap) k.e(bitmap);
        this.f13511i = this.f13511i.d(new l3.e().T(gVar));
        this.f13518p = l.i(bitmap);
        this.f13519q = bitmap.getWidth();
        this.f13520r = bitmap.getHeight();
    }

    void r(b bVar) {
        if (this.f13513k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f13505c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f13505c.isEmpty();
        this.f13505c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    void s(b bVar) {
        this.f13505c.remove(bVar);
        if (this.f13505c.isEmpty()) {
            q();
        }
    }

    g(x2.d dVar, com.bumptech.glide.h hVar, t2.a aVar, Handler handler, com.bumptech.glide.g gVar, u2.g gVar2, Bitmap bitmap) {
        this.f13505c = new ArrayList();
        this.f13506d = hVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f13507e = dVar;
        this.f13504b = handler;
        this.f13511i = gVar;
        this.f13503a = aVar;
        o(gVar2, bitmap);
    }
}
