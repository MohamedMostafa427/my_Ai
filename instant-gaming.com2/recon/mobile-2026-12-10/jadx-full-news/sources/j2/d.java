package j2;

import androidx.work.d0;
import androidx.work.impl.a1;
import androidx.work.impl.y;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f14124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a1 f14125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f14126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f14127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f14128e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(d0 runnableScheduler, a1 launcher) {
        this(runnableScheduler, launcher, 0L, 4, null);
        k.f(runnableScheduler, "runnableScheduler");
        k.f(launcher, "launcher");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(d dVar, y yVar) {
        dVar.f14125b.c(yVar, 3);
    }

    public final void b(y token) {
        Runnable runnable;
        k.f(token, "token");
        synchronized (this.f14127d) {
            runnable = (Runnable) this.f14128e.remove(token);
        }
        if (runnable != null) {
            this.f14124a.b(runnable);
        }
    }

    public final void c(final y token) {
        k.f(token, "token");
        Runnable runnable = new Runnable() { // from class: j2.c
            @Override // java.lang.Runnable
            public final void run() {
                d.d(this.f14122a, token);
            }
        };
        synchronized (this.f14127d) {
        }
        this.f14124a.a(this.f14126c, runnable);
    }

    public d(d0 runnableScheduler, a1 launcher, long j10) {
        k.f(runnableScheduler, "runnableScheduler");
        k.f(launcher, "launcher");
        this.f14124a = runnableScheduler;
        this.f14125b = launcher;
        this.f14126c = j10;
        this.f14127d = new Object();
        this.f14128e = new LinkedHashMap();
    }

    public /* synthetic */ d(d0 d0Var, a1 a1Var, long j10, int i10, f fVar) {
        this(d0Var, a1Var, (i10 & 4) != 0 ? TimeUnit.MINUTES.toMillis(90L) : j10);
    }
}
