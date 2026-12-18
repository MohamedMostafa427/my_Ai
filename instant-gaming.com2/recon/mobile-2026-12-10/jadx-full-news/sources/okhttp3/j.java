package okhttp3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.internal.connection.f f16331a;

    public j(okhttp3.internal.connection.f delegate) {
        kotlin.jvm.internal.k.f(delegate, "delegate");
        this.f16331a = delegate;
    }

    public final okhttp3.internal.connection.f a() {
        return this.f16331a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(int i10, long j10, TimeUnit timeUnit) {
        this(new okhttp3.internal.connection.f(o9.e.f15948i, i10, j10, timeUnit));
        kotlin.jvm.internal.k.f(timeUnit, "timeUnit");
    }

    public j() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
