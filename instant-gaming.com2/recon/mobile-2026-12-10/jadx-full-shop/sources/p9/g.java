package p9;

import java.util.List;
import okhttp3.t;
import okhttp3.x;
import okhttp3.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.internal.connection.e f16663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f16664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final okhttp3.internal.connection.c f16666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x f16667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f16668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f16669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f16670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16671i;

    public g(okhttp3.internal.connection.e call, List interceptors, int i10, okhttp3.internal.connection.c cVar, x request, int i11, int i12, int i13) {
        kotlin.jvm.internal.j.f(call, "call");
        kotlin.jvm.internal.j.f(interceptors, "interceptors");
        kotlin.jvm.internal.j.f(request, "request");
        this.f16663a = call;
        this.f16664b = interceptors;
        this.f16665c = i10;
        this.f16666d = cVar;
        this.f16667e = request;
        this.f16668f = i11;
        this.f16669g = i12;
        this.f16670h = i13;
    }

    public static /* synthetic */ g d(g gVar, int i10, okhttp3.internal.connection.c cVar, x xVar, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = gVar.f16665c;
        }
        if ((i14 & 2) != 0) {
            cVar = gVar.f16666d;
        }
        if ((i14 & 4) != 0) {
            xVar = gVar.f16667e;
        }
        if ((i14 & 8) != 0) {
            i11 = gVar.f16668f;
        }
        if ((i14 & 16) != 0) {
            i12 = gVar.f16669g;
        }
        if ((i14 & 32) != 0) {
            i13 = gVar.f16670h;
        }
        int i15 = i12;
        int i16 = i13;
        return gVar.c(i10, cVar, xVar, i11, i15, i16);
    }

    @Override // okhttp3.t.a
    public x a() {
        return this.f16667e;
    }

    @Override // okhttp3.t.a
    public z b(x request) {
        kotlin.jvm.internal.j.f(request, "request");
        if (this.f16665c >= this.f16664b.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.f16671i++;
        okhttp3.internal.connection.c cVar = this.f16666d;
        if (cVar != null) {
            if (!cVar.j().g(request.i())) {
                throw new IllegalStateException(("network interceptor " + this.f16664b.get(this.f16665c - 1) + " must retain the same host and port").toString());
            }
            if (this.f16671i != 1) {
                throw new IllegalStateException(("network interceptor " + this.f16664b.get(this.f16665c - 1) + " must call proceed() exactly once").toString());
            }
        }
        g gVarD = d(this, this.f16665c + 1, null, request, 0, 0, 0, 58, null);
        t tVar = (t) this.f16664b.get(this.f16665c);
        z zVarA = tVar.a(gVarD);
        if (zVarA == null) {
            throw new NullPointerException("interceptor " + tVar + " returned null");
        }
        if (this.f16666d != null && this.f16665c + 1 < this.f16664b.size() && gVarD.f16671i != 1) {
            throw new IllegalStateException(("network interceptor " + tVar + " must call proceed() exactly once").toString());
        }
        if (zVarA.a() != null) {
            return zVarA;
        }
        throw new IllegalStateException(("interceptor " + tVar + " returned a response with no body").toString());
    }

    public final g c(int i10, okhttp3.internal.connection.c cVar, x request, int i11, int i12, int i13) {
        kotlin.jvm.internal.j.f(request, "request");
        return new g(this.f16663a, this.f16664b, i10, cVar, request, i11, i12, i13);
    }

    @Override // okhttp3.t.a
    public okhttp3.e call() {
        return this.f16663a;
    }

    public final okhttp3.internal.connection.e e() {
        return this.f16663a;
    }

    public final int f() {
        return this.f16668f;
    }

    public final okhttp3.internal.connection.c g() {
        return this.f16666d;
    }

    public final int h() {
        return this.f16669g;
    }

    public final x i() {
        return this.f16667e;
    }

    public final int j() {
        return this.f16670h;
    }

    public int k() {
        return this.f16669g;
    }
}
