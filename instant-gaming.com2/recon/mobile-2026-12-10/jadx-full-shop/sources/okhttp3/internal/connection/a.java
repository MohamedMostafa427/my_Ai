package okhttp3.internal.connection;

import kotlin.jvm.internal.j;
import okhttp3.t;
import okhttp3.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16138a = new a();

    private a() {
    }

    @Override // okhttp3.t
    public z a(t.a chain) {
        j.f(chain, "chain");
        p9.g gVar = (p9.g) chain;
        return p9.g.d(gVar, 0, gVar.e().t(gVar), null, 0, 0, 0, 61, null).b(gVar.i());
    }
}
