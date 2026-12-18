package u1;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.j;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m8.a f17597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f17598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f17599c;

    public a(m8.a closeAction) {
        j.f(closeAction, "closeAction");
        this.f17597a = closeAction;
        this.f17598b = new AtomicInteger(0);
        this.f17599c = new AtomicBoolean(false);
    }

    private final boolean b() {
        return this.f17599c.get();
    }

    public final boolean a() {
        synchronized (this) {
            if (b()) {
                return false;
            }
            this.f17598b.incrementAndGet();
            return true;
        }
    }

    public final void c() {
        synchronized (this) {
            this.f17598b.decrementAndGet();
            if (this.f17598b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
            m mVar = m.f18844a;
        }
    }
}
