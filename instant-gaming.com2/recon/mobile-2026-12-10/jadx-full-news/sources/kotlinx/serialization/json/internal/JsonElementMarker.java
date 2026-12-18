package kotlinx.serialization.json.internal;

import f9.d;
import h9.e;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class JsonElementMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f15387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15388b;

    public JsonElementMarker(d descriptor) {
        k.f(descriptor, "descriptor");
        this.f15387a = new e(descriptor, new JsonElementMarker$origin$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(d dVar, int i10) {
        boolean z10 = !dVar.j(i10) && dVar.i(i10).c();
        this.f15388b = z10;
        return z10;
    }

    public final boolean b() {
        return this.f15388b;
    }

    public final void c(int i10) {
        this.f15387a.a(i10);
    }

    public final int d() {
        return this.f15387a.d();
    }
}
