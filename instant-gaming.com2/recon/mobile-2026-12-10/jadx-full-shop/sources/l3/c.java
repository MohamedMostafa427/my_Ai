package l3;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c implements l3.a, d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final a f15474o = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15475a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15476c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f15477e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f15478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f15479i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f15480j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f15481k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f15482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f15483m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private GlideException f15484n;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j10) throws InterruptedException {
            obj.wait(j10);
        }
    }

    public c(int i10, int i11) {
        this(i10, i11, true, f15474o);
    }

    private synchronized Object k(Long l10) {
        try {
            if (this.f15477e && !isDone()) {
                l.a();
            }
            if (this.f15481k) {
                throw new CancellationException();
            }
            if (this.f15483m) {
                throw new ExecutionException(this.f15484n);
            }
            if (this.f15482l) {
                return this.f15479i;
            }
            if (l10 == null) {
                this.f15478h.b(this, 0L);
            } else if (l10.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l10.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f15478h.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f15483m) {
                throw new ExecutionException(this.f15484n);
            }
            if (this.f15481k) {
                throw new CancellationException();
            }
            if (!this.f15482l) {
                throw new TimeoutException();
            }
            return this.f15479i;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // l3.d
    public synchronized boolean b(GlideException glideException, Object obj, m3.d dVar, boolean z10) {
        this.f15483m = true;
        this.f15484n = glideException;
        this.f15478h.a(this);
        return false;
    }

    @Override // m3.d
    public void c(m3.c cVar) {
        cVar.d(this.f15475a, this.f15476c);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f15481k = true;
                this.f15478h.a(this);
                b bVar = null;
                if (z10) {
                    b bVar2 = this.f15480j;
                    this.f15480j = null;
                    bVar = bVar2;
                }
                if (bVar != null) {
                    bVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // m3.d
    public synchronized void d(Drawable drawable) {
    }

    @Override // l3.d
    public synchronized boolean f(Object obj, Object obj2, m3.d dVar, DataSource dataSource, boolean z10) {
        this.f15482l = true;
        this.f15479i = obj;
        this.f15478h.a(this);
        return false;
    }

    @Override // m3.d
    public synchronized void g(Object obj, n3.b bVar) {
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        try {
            return k(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // m3.d
    public synchronized b h() {
        return this.f15480j;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f15481k;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.f15481k || this.f15482l || this.f15483m;
    }

    @Override // m3.d
    public synchronized void j(b bVar) {
        this.f15480j = bVar;
    }

    public String toString() {
        b bVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                bVar = null;
                if (this.f15481k) {
                    str = "CANCELLED";
                } else if (this.f15483m) {
                    str = "FAILURE";
                } else if (this.f15482l) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    bVar = this.f15480j;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bVar == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + bVar + "]]";
    }

    c(int i10, int i11, boolean z10, a aVar) {
        this.f15475a = i10;
        this.f15476c = i11;
        this.f15477e = z10;
        this.f15478h = aVar;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return k(Long.valueOf(timeUnit.toMillis(j10)));
    }

    @Override // i3.l
    public void onDestroy() {
    }

    @Override // i3.l
    public void onStart() {
    }

    @Override // i3.l
    public void onStop() {
    }

    @Override // m3.d
    public void a(m3.c cVar) {
    }

    @Override // m3.d
    public void e(Drawable drawable) {
    }

    @Override // m3.d
    public void i(Drawable drawable) {
    }
}
