package w6;

import com.google.crypto.tink.internal.TinkBugException;
import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i f17967b = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f17968a = new AtomicReference(new r.b().e());

    public static i a() {
        return f17967b;
    }

    public boolean b(q qVar) {
        return ((r) this.f17968a.get()).e(qVar);
    }

    public p6.f c(q qVar, p6.p pVar) {
        return ((r) this.f17968a.get()).f(qVar, pVar);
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
        this.f17968a.set(new r.b((r) this.f17968a.get()).f(bVar).e());
    }

    public synchronized void f(c cVar) {
        this.f17968a.set(new r.b((r) this.f17968a.get()).g(cVar).e());
    }

    public synchronized void g(j jVar) {
        this.f17968a.set(new r.b((r) this.f17968a.get()).h(jVar).e());
    }

    public synchronized void h(k kVar) {
        this.f17968a.set(new r.b((r) this.f17968a.get()).i(kVar).e());
    }
}
