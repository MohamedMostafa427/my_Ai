package j2;

import androidx.work.d0;
import androidx.work.impl.a1;
import androidx.work.impl.y;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f14141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a1 f14142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f14143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f14144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f14145e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(d0 runnableScheduler, a1 launcher) {
        this(runnableScheduler, launcher, 0L, 4, null);
        j.f(runnableScheduler, "runnableScheduler");
        j.f(launcher, "launcher");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(d dVar, y yVar) {
        dVar.f14142b.c(yVar, 3);
    }

    public final void b(y token) {
        Runnable runnable;
        j.f(token, "token");
        synchronized (this.f14144d) {
            runnable = (Runnable) this.f14145e.remove(token);
        }
        if (runnable != null) {
            this.f14141a.b(runnable);
        }
    }

    public final void c(final y token) {
        j.f(token, "token");
        Runnable runnable = new Runnable() { // from class: j2.c
            @Override // java.lang.Runnable
            public final void run() {
                d.d(this.f14139a, token);
            }
        };
        synchronized (this.f14144d) {
        }
        this.f14141a.a(this.f14143c, runnable);
    }

    public d(d0 runnableScheduler, a1 launcher, long j10) {
        j.f(runnableScheduler, "runnableScheduler");
        j.f(launcher, "launcher");
        this.f14141a = runnableScheduler;
        this.f14142b = launcher;
        this.f14143c = j10;
        this.f14144d = new Object();
        this.f14145e = new LinkedHashMap();
    }

    public /* synthetic */ d(d0 d0Var, a1 a1Var, long j10, int i10, f fVar) {
        this(d0Var, a1Var, (i10 & 4) != 0 ? TimeUnit.MINUTES.toMillis(90L) : j10);
    }
}
