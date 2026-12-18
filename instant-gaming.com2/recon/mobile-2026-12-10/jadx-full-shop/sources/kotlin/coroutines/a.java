package kotlin.coroutines;

import kotlin.jvm.internal.j;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.c f14995a;

    public a(d.c key) {
        j.f(key, "key");
        this.f14995a = key;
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
        return this.f14995a;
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
