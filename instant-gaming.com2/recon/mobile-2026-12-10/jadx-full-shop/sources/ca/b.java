package ca;

import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class b implements Runnable, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f6516a = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f6517c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f6518e;

    b(c cVar) {
        this.f6517c = cVar;
    }

    @Override // ca.k
    public void a(p pVar, Object obj) {
        i iVarA = i.a(pVar, obj);
        synchronized (this) {
            try {
                this.f6516a.a(iVarA);
                if (!this.f6518e) {
                    this.f6518e = true;
                    this.f6517c.d().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    i iVarC = this.f6516a.c(1000);
                    if (iVarC == null) {
                        synchronized (this) {
                            iVarC = this.f6516a.b();
                            if (iVarC == null) {
                                this.f6518e = false;
                                this.f6518e = false;
                                return;
                            }
                        }
                    }
                    this.f6517c.h(iVarC);
                } catch (InterruptedException e10) {
                    this.f6517c.e().b(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e10);
                    this.f6518e = false;
                    return;
                }
            } catch (Throwable th) {
                this.f6518e = false;
                throw th;
            }
        }
    }
}
