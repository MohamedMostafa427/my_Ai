package p9;

import okhttp3.a0;
import okhttp3.u;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16672c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f16673e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w9.e f16674h;

    public h(String str, long j10, w9.e source) {
        kotlin.jvm.internal.j.f(source, "source");
        this.f16672c = str;
        this.f16673e = j10;
        this.f16674h = source;
    }

    @Override // okhttp3.a0
    public long d() {
        return this.f16673e;
    }

    @Override // okhttp3.a0
    public u e() {
        String str = this.f16672c;
        if (str != null) {
            return u.f16417e.b(str);
        }
        return null;
    }

    @Override // okhttp3.a0
    public w9.e f() {
        return this.f16674h;
    }
}
