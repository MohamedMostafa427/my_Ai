package kotlin.coroutines;

import kotlin.jvm.internal.j;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f14996a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.c f14997c;

    public b(d.c baseKey, l safeCast) {
        j.f(baseKey, "baseKey");
        j.f(safeCast, "safeCast");
        this.f14996a = safeCast;
        this.f14997c = baseKey instanceof b ? ((b) baseKey).f14997c : baseKey;
    }

    public final boolean a(d.c key) {
        j.f(key, "key");
        return key == this || this.f14997c == key;
    }

    public final d.b b(d.b element) {
        j.f(element, "element");
        return (d.b) this.f14996a.invoke(element);
    }
}
