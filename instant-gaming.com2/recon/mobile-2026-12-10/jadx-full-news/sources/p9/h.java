package p9;

import okhttp3.a0;
import okhttp3.u;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16656c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f16657e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w9.e f16658h;

    public h(String str, long j10, w9.e source) {
        kotlin.jvm.internal.k.f(source, "source");
        this.f16656c = str;
        this.f16657e = j10;
        this.f16658h = source;
    }

    @Override // okhttp3.a0
    public long d() {
        return this.f16657e;
    }

    @Override // okhttp3.a0
    public u e() {
        String str = this.f16656c;
        if (str != null) {
            return u.f16401e.b(str);
        }
        return null;
    }

    @Override // okhttp3.a0
    public w9.e f() {
        return this.f16658h;
    }
}
