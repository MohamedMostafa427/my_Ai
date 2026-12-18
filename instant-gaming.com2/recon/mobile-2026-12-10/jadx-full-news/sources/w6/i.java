package w6;

import com.google.crypto.tink.internal.TinkBugException;
import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i f17952b = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f17953a = new AtomicReference(new r.b().e());

    public static i a() {
        return f17952b;
    }

    public boolean b(q qVar) {
        return ((r) this.f17953a.get()).e(qVar);
    }

    public p6.f c(q qVar, p6.p pVar) {
        return ((r) this.f17953a.get()).f(qVar, pVar);
    }

    public p6.f d(o oVar, p6.p pVar) {
        if (pVar == null) {
            throw new NullPointerException("access cannot be null");
        }
        if (b(oVar)) {
            return c(oVar, pVar);
        }
        try {
            return new e(oVar, pVar);
        } catch (GeneralSecurityException e10) {
            throw new TinkBugException("Creating a LegacyProtoKey failed", e10);
        }
    }

    public synchronized void e(b bVar) {
        this.f17953a.set(new r.b((r) this.f17953a.get()).f(bVar).e());
    }

    public synchronized void f(c cVar) {
        this.f17953a.set(new r.b((r) this.f17953a.get()).g(cVar).e());
    }

    public synchronized void g(j jVar) {
        this.f17953a.set(new r.b((r) this.f17953a.get()).h(jVar).e());
    }

    public synchronized void h(k kVar) {
        this.f17953a.set(new r.b((r) this.f17953a.get()).i(kVar).e());
    }
}
