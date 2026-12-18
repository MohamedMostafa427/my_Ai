package o1;

import androidx.lifecycle.o0;
import androidx.lifecycle.p0;
import androidx.lifecycle.q0;
import kotlin.jvm.internal.j;
import p1.h;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f15938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.c f15939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f15940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p1.c f15941d;

    public d(q0 store, p0.c factory, a defaultExtras) {
        j.f(store, "store");
        j.f(factory, "factory");
        j.f(defaultExtras, "defaultExtras");
        this.f15938a = store;
        this.f15939b = factory;
        this.f15940c = defaultExtras;
        this.f15941d = new p1.c();
    }

    public static /* synthetic */ o0 e(d dVar, s8.c cVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = h.f16575a.c(cVar);
        }
        return dVar.d(cVar, str);
    }

    public final o0 d(s8.c modelClass, String key) {
        o0 o0VarB;
        j.f(modelClass, "modelClass");
        j.f(key, "key");
        synchronized (this.f15941d) {
            try {
                o0VarB = this.f15938a.b(key);
                if (modelClass.c(o0VarB)) {
                    if (this.f15939b instanceof p0.e) {
                        p0.e eVar = (p0.e) this.f15939b;
                        j.c(o0VarB);
                        eVar.d(o0VarB);
                    }
                    j.d(o0VarB, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    b bVar = new b(this.f15940c);
                    bVar.c(p0.f3937c, key);
                    o0VarB = e.a(this.f15939b, modelClass, bVar);
                    this.f15938a.d(key, o0VarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0VarB;
    }
}
