package kotlin.coroutines;

import kotlin.jvm.internal.k;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.c f14978a;

    public a(d.c key) {
        k.f(key, "key");
        this.f14978a = key;
    }

    @Override // kotlin.coroutines.d.b, kotlin.coroutines.d
    public d.b a(d.c cVar) {
        return d.b.a.b(this, cVar);
    }

    @Override // kotlin.coroutines.d
    public d f(d dVar) {
        return d.b.a.d(this, dVar);
    }

    @Override // kotlin.coroutines.d.b
    public d.c getKey() {
        return this.f14978a;
    }

    @Override // kotlin.coroutines.d
    public Object j0(Object obj, p pVar) {
        return d.b.a.a(this, obj, pVar);
    }

    @Override // kotlin.coroutines.d
    public d y(d.c cVar) {
        return d.b.a.c(this, cVar);
    }
}
