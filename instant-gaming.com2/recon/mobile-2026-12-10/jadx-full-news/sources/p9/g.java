package p9;

import java.util.List;
import okhttp3.t;
import okhttp3.x;
import okhttp3.z;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.internal.connection.e f16647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f16648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final okhttp3.internal.connection.c f16650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x f16651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f16652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f16653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f16654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16655i;

    public g(okhttp3.internal.connection.e call, List interceptors, int i10, okhttp3.internal.connection.c cVar, x request, int i11, int i12, int i13) {
        kotlin.jvm.internal.k.f(call, "call");
        kotlin.jvm.internal.k.f(interceptors, "interceptors");
        kotlin.jvm.internal.k.f(request, "request");
        this.f16647a = call;
        this.f16648b = interceptors;
        this.f16649c = i10;
        this.f16650d = cVar;
        this.f16651e = request;
        this.f16652f = i11;
        this.f16653g = i12;
        this.f16654h = i13;
    }

    public static /* synthetic */ g d(g gVar, int i10, okhttp3.internal.connection.c cVar, x xVar, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = gVar.f16649c;
        }
        if ((i14 & 2) != 0) {
            cVar = gVar.f16650d;
        }
        if ((i14 & 4) != 0) {
            xVar = gVar.f16651e;
        }
        if ((i14 & 8) != 0) {
            i11 = gVar.f16652f;
        }
        if ((i14 & 16) != 0) {
            i12 = gVar.f16653g;
        }
        if ((i14 & 32) != 0) {
            i13 = gVar.f16654h;
        }
        int i15 = i12;
        int i16 = i13;
        return gVar.c(i10, cVar, xVar, i11, i15, i16);
    }

    @Override // okhttp3.t.a
    public x a() {
        return this.f16651e;
    }

    @Override // okhttp3.t.a
    public z b(x request) {
        kotlin.jvm.internal.k.f(request, "request");
        if (this.f16649c >= this.f16648b.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.f16655i++;
        okhttp3.internal.connection.c cVar = this.f16650d;
        if (cVar != null) {
            if (!cVar.j().g(request.i())) {
                throw new IllegalStateException(("network interceptor " + this.f16648b.get(this.f16649c - 1) + " must retain the same host and port").toString());
            }
            if (this.f16655i != 1) {
                throw new IllegalStateException(("network interceptor " + this.f16648b.get(this.f16649c - 1) + " must call proceed() exactly once").toString());
            }
        }
        g gVarD = d(this, this.f16649c + 1, null, request, 0, 0, 0, 58, null);
        t tVar = (t) this.f16648b.get(this.f16649c);
        z zVarA = tVar.a(gVarD);
        if (zVarA == null) {
            throw new NullPointerException("interceptor " + tVar + " returned null");
        }
        if (this.f16650d != null && this.f16649c + 1 < this.f16648b.size() && gVarD.f16655i != 1) {
            throw new IllegalStateException(("network interceptor " + tVar + " must call proceed() exactly once").toString());
        }
        if (zVarA.a() != null) {
            return zVarA;
        }
        throw new IllegalStateException(("interceptor " + tVar + " returned a response with no body").toString());
    }

    public final g c(int i10, okhttp3.internal.connection.c cVar, x request, int i11, int i12, int i13) {
        kotlin.jvm.internal.k.f(request, "request");
        return new g(this.f16647a, this.f16648b, i10, cVar, request, i11, i12, i13);
    }

    @Override // okhttp3.t.a
    public okhttp3.e call() {
        return this.f16647a;
    }

    public final okhttp3.internal.connection.e e() {
        return this.f16647a;
    }

    public final int f() {
        return this.f16652f;
    }

    public final okhttp3.internal.connection.c g() {
        return this.f16650d;
    }

    public final int h() {
        return this.f16653g;
    }

    public final x i() {
        return this.f16651e;
    }

    public final int j() {
        return this.f16654h;
    }

    public int k() {
        return this.f16653g;
    }
}
