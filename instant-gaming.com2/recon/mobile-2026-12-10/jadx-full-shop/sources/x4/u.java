package x4;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class u implements t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile v f18274e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h5.a f18275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h5.a f18276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d5.e f18277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e5.o f18278d;

    u(h5.a aVar, h5.a aVar2, d5.e eVar, e5.o oVar, e5.s sVar) {
        this.f18275a = aVar;
        this.f18276b = aVar2;
        this.f18277c = eVar;
        this.f18278d = oVar;
        sVar.c();
    }

    private i b(o oVar) {
        i.a aVarG = i.a().i(this.f18275a.a()).o(this.f18276b.a()).n(oVar.g()).h(new h(oVar.b(), oVar.d())).g(oVar.c().a());
        if (oVar.c().e() != null && oVar.c().e().a() != null) {
            aVarG.l(oVar.c().e().a());
        }
        oVar.c().b();
        return aVarG.d();
    }

    public static u c() {
        v vVar = f18274e;
        if (vVar != null) {
            return vVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(v4.c.b("proto"));
    }

    public static void f(Context context) {
        if (f18274e == null) {
            synchronized (u.class) {
                try {
                    if (f18274e == null) {
                        f18274e = e.a().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // x4.t
    public void a(o oVar, v4.j jVar) {
        this.f18277c.a(oVar.f().f(oVar.c().d()), b(oVar), jVar);
    }

    public e5.o e() {
        return this.f18278d;
    }

    public v4.i g(f fVar) {
        return new q(d(fVar), p.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
