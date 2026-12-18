package kotlin.coroutines;

import kotlin.jvm.internal.k;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f14979a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.c f14980c;

    public b(d.c baseKey, l safeCast) {
        k.f(baseKey, "baseKey");
        k.f(safeCast, "safeCast");
        this.f14979a = safeCast;
        this.f14980c = baseKey instanceof b ? ((b) baseKey).f14980c : baseKey;
    }

    public final boolean a(d.c key) {
        k.f(key, "key");
        return key == this || this.f14980c == key;
    }

    public final d.b b(d.b element) {
        k.f(element, "element");
        return (d.b) this.f14979a.invoke(element);
    }
}
