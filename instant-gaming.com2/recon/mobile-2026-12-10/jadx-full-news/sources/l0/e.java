package l0;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f15417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f15418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15419d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void onCancel();
    }

    private void c() {
        while (this.f15419d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f15416a) {
                    return;
                }
                this.f15416a = true;
                this.f15419d = true;
                a aVar = this.f15417b;
                Object obj = this.f15418c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f15419d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f15419d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(a aVar) {
        synchronized (this) {
            try {
                c();
                if (this.f15417b == aVar) {
                    return;
                }
                this.f15417b = aVar;
                if (this.f15416a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
