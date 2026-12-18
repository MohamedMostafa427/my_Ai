package x4;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class u implements t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile v f18258e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h5.a f18259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h5.a f18260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d5.e f18261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e5.o f18262d;

    u(h5.a aVar, h5.a aVar2, d5.e eVar, e5.o oVar, e5.s sVar) {
        this.f18259a = aVar;
        this.f18260b = aVar2;
        this.f18261c = eVar;
        this.f18262d = oVar;
        sVar.c();
    }

    private i b(o oVar) {
        i.a aVarG = i.a().i(this.f18259a.a()).o(this.f18260b.a()).n(oVar.g()).h(new h(oVar.b(), oVar.d())).g(oVar.c().a());
        if (oVar.c().e() != null && oVar.c().e().a() != null) {
            aVarG.l(oVar.c().e().a());
        }
        oVar.c().b();
        return aVarG.d();
    }

    public static u c() {
        v vVar = f18258e;
        if (vVar != null) {
            return vVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(v4.c.b("proto"));
    }

    public static void f(Context context) {
        if (f18258e == null) {
            synchronized (u.class) {
                try {
                    if (f18258e == null) {
                        f18258e = e.a().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // x4.t
    public void a(o oVar, v4.j jVar) {
        this.f18261c.a(oVar.f().f(oVar.c().d()), b(oVar), jVar);
    }

    public e5.o e() {
        return this.f18262d;
    }

    public v4.i g(f fVar) {
        return new q(d(fVar), p.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
