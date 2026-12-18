package o1;

import androidx.lifecycle.o0;
import androidx.lifecycle.p0;
import androidx.lifecycle.q0;
import kotlin.jvm.internal.k;
import p1.h;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f15922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.c f15923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f15924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p1.c f15925d;

    public d(q0 store, p0.c factory, a defaultExtras) {
        k.f(store, "store");
        k.f(factory, "factory");
        k.f(defaultExtras, "defaultExtras");
        this.f15922a = store;
        this.f15923b = factory;
        this.f15924c = defaultExtras;
        this.f15925d = new p1.c();
    }

    public static /* synthetic */ o0 e(d dVar, s8.c cVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = h.f16559a.c(cVar);
        }
        return dVar.d(cVar, str);
    }

    public final o0 d(s8.c modelClass, String key) {
        o0 o0VarB;
        k.f(modelClass, "modelClass");
        k.f(key, "key");
        synchronized (this.f15925d) {
            try {
                o0VarB = this.f15922a.b(key);
                if (modelClass.c(o0VarB)) {
                    if (this.f15923b instanceof p0.e) {
                        p0.e eVar = (p0.e) this.f15923b;
                        k.c(o0VarB);
                        eVar.d(o0VarB);
                    }
                    k.d(o0VarB, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    b bVar = new b(this.f15924c);
                    bVar.c(p0.f3942c, key);
                    o0VarB = e.a(this.f15923b, modelClass, bVar);
                    this.f15922a.d(key, o0VarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0VarB;
    }
}
