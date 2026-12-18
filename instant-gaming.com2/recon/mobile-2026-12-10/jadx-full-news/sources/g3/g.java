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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t2.a f13486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f13487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f13488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.bumptech.glide.h f13489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x2.d f13490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.g f13494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f13495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f13496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f13497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f13498m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private u2.g f13499n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f13500o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f13501p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f13502q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f13503r;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a extends m3.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Handler f13504h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final int f13505i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f13506j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Bitmap f13507k;

        a(Handler handler, int i10, long j10) {
            this.f13504h = handler;
            this.f13505i = i10;
            this.f13506j = j10;
        }

        Bitmap b() {
            return this.f13507k;
        }

        @Override // m3.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void g(Bitmap bitmap, n3.b bVar) {
            this.f13507k = bitmap;
            this.f13504h.sendMessageAtTime(this.f13504h.obtainMessage(1, this), this.f13506j);
        }

        @Override // m3.d
        public void i(Drawable drawable) {
            this.f13507k = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
            g.this.f13489d.k((a) message.obj);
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
        return hVar.f().d(((l3.e) ((l3.e) l3.e.X(w2.a.f17910b).V(true)).R(true)).L(i10, i11));
    }

    private void l() {
        if (!this.f13491f || this.f13492g) {
            return;
        }
        if (this.f13493h) {
            k.b(this.f13500o == null, "Pending target must be null when starting from the first frame");
            this.f13486a.f();
            this.f13493h = false;
        }
        a aVar = this.f13500o;
        if (aVar != null) {
            this.f13500o = null;
            m(aVar);
            return;
        }
        this.f13492g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f13486a.d());
        this.f13486a.b();
        this.f13497l = new a(this.f13487b, this.f13486a.g(), jUptimeMillis);
        this.f13494i.d(l3.e.Y(g())).i0(this.f13486a).e0(this.f13497l);
    }

    private void n() {
        Bitmap bitmap = this.f13498m;
        if (bitmap != null) {
            this.f13490e.c(bitmap);
            this.f13498m = null;
        }
    }

    private void p() {
        if (this.f13491f) {
            return;
        }
        this.f13491f = true;
        this.f13496k = false;
        l();
    }

    private void q() {
        this.f13491f = false;
    }

    void a() {
        this.f13488c.clear();
        n();
        q();
        a aVar = this.f13495j;
        if (aVar != null) {
            this.f13489d.k(aVar);
            this.f13495j = null;
        }
        a aVar2 = this.f13497l;
        if (aVar2 != null) {
            this.f13489d.k(aVar2);
            this.f13497l = null;
        }
        a aVar3 = this.f13500o;
        if (aVar3 != null) {
            this.f13489d.k(aVar3);
            this.f13500o = null;
        }
        this.f13486a.clear();
        this.f13496k = true;
    }

    ByteBuffer b() {
        return this.f13486a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f13495j;
        return aVar != null ? aVar.b() : this.f13498m;
    }

    int d() {
        a aVar = this.f13495j;
        if (aVar != null) {
            return aVar.f13505i;
        }
        return -1;
    }

    Bitmap e() {
        return this.f13498m;
    }

    int f() {
        return this.f13486a.c();
    }

    int h() {
        return this.f13503r;
    }

    int j() {
        return this.f13486a.h() + this.f13501p;
    }

    int k() {
        return this.f13502q;
    }

    void m(a aVar) {
        this.f13492g = false;
        if (this.f13496k) {
            this.f13487b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f13491f) {
            if (this.f13493h) {
                this.f13487b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f13500o = aVar;
                return;
            }
        }
        if (aVar.b() != null) {
            n();
            a aVar2 = this.f13495j;
            this.f13495j = aVar;
            for (int size = this.f13488c.size() - 1; size >= 0; size--) {
                ((b) this.f13488c.get(size)).a();
            }
            if (aVar2 != null) {
                this.f13487b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    void o(u2.g gVar, Bitmap bitmap) {
        this.f13499n = (u2.g) k.e(gVar);
        this.f13498m = (Bitmap) k.e(bitmap);
        this.f13494i = this.f13494i.d(new l3.e().T(gVar));
        this.f13501p = l.i(bitmap);
        this.f13502q = bitmap.getWidth();
        this.f13503r = bitmap.getHeight();
    }

    void r(b bVar) {
        if (this.f13496k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f13488c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f13488c.isEmpty();
        this.f13488c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    void s(b bVar) {
        this.f13488c.remove(bVar);
        if (this.f13488c.isEmpty()) {
            q();
        }
    }

    g(x2.d dVar, com.bumptech.glide.h hVar, t2.a aVar, Handler handler, com.bumptech.glide.g gVar, u2.g gVar2, Bitmap bitmap) {
        this.f13488c = new ArrayList();
        this.f13489d = hVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f13490e = dVar;
        this.f13487b = handler;
        this.f13494i = gVar;
        this.f13486a = aVar;
        o(gVar2, bitmap);
    }
}
