package u1;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.k;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m8.a f17582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f17583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f17584c;

    public a(m8.a closeAction) {
        k.f(closeAction, "closeAction");
        this.f17582a = closeAction;
        this.f17583b = new AtomicInteger(0);
        this.f17584c = new AtomicBoolean(false);
    }

    private final boolean b() {
        return this.f17584c.get();
    }

    public final boolean a() {
        synchronized (this) {
            if (b()) {
                return false;
            }
            this.f17583b.incrementAndGet();
            return true;
        }
    }

    public final void c() {
        synchronized (this) {
            this.f17583b.decrementAndGet();
            if (this.f17583b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
            m mVar = m.f18828a;
        }
    }
}
