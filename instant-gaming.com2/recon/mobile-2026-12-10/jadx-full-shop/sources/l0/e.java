package l0;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f15433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f15434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15435d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void onCancel();
    }

    private void c() {
        while (this.f15435d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f15432a) {
                    return;
                }
                this.f15432a = true;
                this.f15435d = true;
                a aVar = this.f15433b;
                Object obj = this.f15434c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f15435d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f15435d = false;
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
                if (this.f15433b == aVar) {
                    return;
                }
                this.f15433b = aVar;
                if (this.f15432a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
