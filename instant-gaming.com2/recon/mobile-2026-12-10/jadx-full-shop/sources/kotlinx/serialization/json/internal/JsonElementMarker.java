package kotlinx.serialization.json.internal;

import f9.d;
import h9.e;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class JsonElementMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f15403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15404b;

    public JsonElementMarker(d descriptor) {
        j.f(descriptor, "descriptor");
        this.f15403a = new e(descriptor, new JsonElementMarker$origin$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(d dVar, int i10) {
        boolean z10 = !dVar.j(i10) && dVar.i(i10).c();
        this.f15404b = z10;
        return z10;
    }

    public final boolean b() {
        return this.f15404b;
    }

    public final void c(int i10) {
        this.f15403a.a(i10);
    }

    public final int d() {
        return this.f15403a.d();
    }
}
