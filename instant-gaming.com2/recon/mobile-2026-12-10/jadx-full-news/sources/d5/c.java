package d5;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import v4.j;
import x4.p;
import x4.u;
import y4.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f13030f = Logger.getLogger(u.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e5.u f13031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f13032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y4.d f13033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f5.d f13034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g5.a f13035e;

    public c(Executor executor, y4.d dVar, e5.u uVar, f5.d dVar2, g5.a aVar) {
        this.f13032b = executor;
        this.f13033c = dVar;
        this.f13031a = uVar;
        this.f13034d = dVar2;
        this.f13035e = aVar;
    }

    public static /* synthetic */ Object b(c cVar, p pVar, x4.i iVar) {
        cVar.f13034d.R(pVar, iVar);
        cVar.f13031a.a(pVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final p pVar, j jVar, x4.i iVar) {
        cVar.getClass();
        try {
            k kVarA = cVar.f13033c.a(pVar.b());
            if (kVarA == null) {
                String str = String.format("Transport backend '%s' is not registered", pVar.b());
                f13030f.warning(str);
                jVar.a(new IllegalArgumentException(str));
            } else {
                final x4.i iVarB = kVarA.b(iVar);
                cVar.f13035e.e(new g5.a.InterfaceC0171a() { // from class: d5.b
                    @Override // g5.a.InterfaceC0171a
                    public final Object c() {
                        return c.b(this.f13027a, pVar, iVarB);
                    }
                });
                jVar.a(null);
            }
        } catch (Exception e10) {
            f13030f.warning("Error scheduling event " + e10.getMessage());
            jVar.a(e10);
        }
    }

    @Override // d5.e
    public void a(final p pVar, final x4.i iVar, final j jVar) {
        this.f13032b.execute(new Runnable() { // from class: d5.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(this.f13023a, pVar, jVar, iVar);
            }
        });
    }
}
