package ca;

import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class b implements Runnable, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f6503a = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f6504c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f6505e;

    b(c cVar) {
        this.f6504c = cVar;
    }

    @Override // ca.k
    public void a(p pVar, Object obj) {
        i iVarA = i.a(pVar, obj);
        synchronized (this) {
            try {
                this.f6503a.a(iVarA);
                if (!this.f6505e) {
                    this.f6505e = true;
                    this.f6504c.d().execute(this);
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
                    i iVarC = this.f6503a.c(1000);
                    if (iVarC == null) {
                        synchronized (this) {
                            iVarC = this.f6503a.b();
                            if (iVarC == null) {
                                this.f6505e = false;
                                this.f6505e = false;
                                return;
                            }
                        }
                    }
                    this.f6504c.h(iVarC);
                } catch (InterruptedException e10) {
                    this.f6504c.e().b(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e10);
                    this.f6505e = false;
                    return;
                }
            } catch (Throwable th) {
                this.f6505e = false;
                throw th;
            }
        }
    }
}
