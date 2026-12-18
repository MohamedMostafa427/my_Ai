package f1;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.t;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ThreadLocal f13253j = new ThreadLocal();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j f13258e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f13262i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f13254a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList f13255b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f13256c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f13257d = new Runnable() { // from class: f1.b
        @Override // java.lang.Runnable
        public final void run() {
            this.f13252a.f13256c.a();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f13259f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13260g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13261h = 1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            c.this.f13259f = SystemClock.uptimeMillis();
            c cVar = c.this;
            cVar.f(cVar.f13259f);
            if (c.this.f13255b.size() > 0) {
                c.this.f13258e.a(c.this.f13257d);
            }
        }
    }

    /* JADX INFO: renamed from: f1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface InterfaceC0166c {
        boolean a(long j10);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ValueAnimator.DurationScaleChangeListener f13264a;

        public d() {
        }

        @Override // f1.c.e
        public boolean a() {
            if (this.f13264a != null) {
                return true;
            }
            ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: f1.f
                @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                public final void onChanged(float f10) {
                    c.this.f13261h = f10;
                }
            };
            this.f13264a = durationScaleChangeListener;
            return ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
        }

        @Override // f1.c.e
        public boolean unregister() {
            boolean zUnregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.f13264a);
            this.f13264a = null;
            return zUnregisterDurationScaleChangeListener;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface e {
        boolean a();

        boolean unregister();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class f implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Choreographer f13266a = Choreographer.getInstance();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Looper f13267b = Looper.myLooper();

        f() {
        }

        @Override // f1.j
        public void a(final Runnable runnable) {
            this.f13266a.postFrameCallback(new Choreographer.FrameCallback() { // from class: f1.g
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j10) {
                    runnable.run();
                }
            });
        }

        @Override // f1.j
        public boolean b() {
            return Thread.currentThread() == this.f13267b.getThread();
        }
    }

    public c(j jVar) {
        this.f13258e = jVar;
    }

    private void e() {
        if (this.f13260g) {
            for (int size = this.f13255b.size() - 1; size >= 0; size--) {
                if (this.f13255b.get(size) == null) {
                    this.f13255b.remove(size);
                }
            }
            if (this.f13255b.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                this.f13262i.unregister();
            }
            this.f13260g = false;
        }
    }

    static c h() {
        ThreadLocal threadLocal = f13253j;
        if (threadLocal.get() == null) {
            threadLocal.set(new c(new f()));
        }
        return (c) threadLocal.get();
    }

    private boolean i(InterfaceC0166c interfaceC0166c, long j10) {
        Long l10 = (Long) this.f13254a.get(interfaceC0166c);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.f13254a.remove(interfaceC0166c);
        return true;
    }

    void d(InterfaceC0166c interfaceC0166c, long j10) {
        if (this.f13255b.size() == 0) {
            this.f13258e.a(this.f13257d);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f13261h = ValueAnimator.getDurationScale();
                if (this.f13262i == null) {
                    this.f13262i = new d();
                }
                this.f13262i.a();
            }
        }
        if (!this.f13255b.contains(interfaceC0166c)) {
            this.f13255b.add(interfaceC0166c);
        }
        if (j10 > 0) {
            this.f13254a.put(interfaceC0166c, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    void f(long j10) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.f13255b.size(); i10++) {
            InterfaceC0166c interfaceC0166c = (InterfaceC0166c) this.f13255b.get(i10);
            if (interfaceC0166c != null && i(interfaceC0166c, jUptimeMillis)) {
                interfaceC0166c.a(j10);
            }
        }
        e();
    }

    public float g() {
        return this.f13261h;
    }

    boolean j() {
        return this.f13258e.b();
    }

    void k(InterfaceC0166c interfaceC0166c) {
        this.f13254a.remove(interfaceC0166c);
        int iIndexOf = this.f13255b.indexOf(interfaceC0166c);
        if (iIndexOf >= 0) {
            this.f13255b.set(iIndexOf, null);
            this.f13260g = true;
        }
    }
}
