package okhttp3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.internal.connection.f f16347a;

    public j(okhttp3.internal.connection.f delegate) {
        kotlin.jvm.internal.j.f(delegate, "delegate");
        this.f16347a = delegate;
    }

    public final okhttp3.internal.connection.f a() {
        return this.f16347a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(int i10, long j10, TimeUnit timeUnit) {
        this(new okhttp3.internal.connection.f(o9.e.f15964i, i10, j10, timeUnit));
        kotlin.jvm.internal.j.f(timeUnit, "timeUnit");
    }

    public j() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
