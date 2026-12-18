package f1;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.t;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ThreadLocal f13236j = new ThreadLocal();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j f13241e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f13245i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f13237a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList f13238b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f13239c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f13240d = new Runnable() { // from class: f1.b
        @Override // java.lang.Runnable
        public final void run() {
            this.f13235a.f13239c.a();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f13242f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13243g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13244h = 1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            c.this.f13242f = SystemClock.uptimeMillis();
            c cVar = c.this;
            cVar.f(cVar.f13242f);
            if (c.this.f13238b.size() > 0) {
                c.this.f13241e.a(c.this.f13240d);
            }
        }
    }

    /* JADX INFO: renamed from: f1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface InterfaceC0165c {
        boolean a(long j10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ValueAnimator.DurationScaleChangeListener f13247a;

        public d() {
        }

        @Override // f1.c.e
        public boolean a() {
            if (this.f13247a != null) {
                return true;
            }
            ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: f1.f
                @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                public final void onChanged(float f10) {
                    c.this.f13244h = f10;
                }
            };
            this.f13247a = durationScaleChangeListener;
            return ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
        }

        @Override // f1.c.e
        public boolean unregister() {
            boolean zUnregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.f13247a);
            this.f13247a = null;
            return zUnregisterDurationScaleChangeListener;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface e {
        boolean a();

        boolean unregister();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class f implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Choreographer f13249a = Choreographer.getInstance();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Looper f13250b = Looper.myLooper();

        f() {
        }

        @Override // f1.j
        public void a(final Runnable runnable) {
            this.f13249a.postFrameCallback(new Choreographer.FrameCallback() { // from class: f1.g
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j10) {
                    runnable.run();
                }
            });
        }

        @Override // f1.j
        public boolean b() {
            return Thread.currentThread() == this.f13250b.getThread();
        }
    }

    public c(j jVar) {
        this.f13241e = jVar;
    }

    private void e() {
        if (this.f13243g) {
            for (int size = this.f13238b.size() - 1; size >= 0; size--) {
                if (this.f13238b.get(size) == null) {
                    this.f13238b.remove(size);
                }
            }
            if (this.f13238b.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                this.f13245i.unregister();
            }
            this.f13243g = false;
        }
    }

    static c h() {
        ThreadLocal threadLocal = f13236j;
        if (threadLocal.get() == null) {
            threadLocal.set(new c(new f()));
        }
        return (c) threadLocal.get();
    }

    private boolean i(InterfaceC0165c interfaceC0165c, long j10) {
        Long l10 = (Long) this.f13237a.get(interfaceC0165c);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.f13237a.remove(interfaceC0165c);
        return true;
    }

    void d(InterfaceC0165c interfaceC0165c, long j10) {
        if (this.f13238b.size() == 0) {
            this.f13241e.a(this.f13240d);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f13244h = ValueAnimator.getDurationScale();
                if (this.f13245i == null) {
                    this.f13245i = new d();
                }
                this.f13245i.a();
            }
        }
        if (!this.f13238b.contains(interfaceC0165c)) {
            this.f13238b.add(interfaceC0165c);
        }
        if (j10 > 0) {
            this.f13237a.put(interfaceC0165c, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    void f(long j10) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.f13238b.size(); i10++) {
            InterfaceC0165c interfaceC0165c = (InterfaceC0165c) this.f13238b.get(i10);
            if (interfaceC0165c != null && i(interfaceC0165c, jUptimeMillis)) {
                interfaceC0165c.a(j10);
            }
        }
        e();
    }

    public float g() {
        return this.f13244h;
    }

    boolean j() {
        return this.f13241e.b();
    }

    void k(InterfaceC0165c interfaceC0165c) {
        this.f13237a.remove(interfaceC0165c);
        int iIndexOf = this.f13238b.indexOf(interfaceC0165c);
        if (iIndexOf >= 0) {
            this.f13238b.set(iIndexOf, null);
            this.f13243g = true;
        }
    }
}
