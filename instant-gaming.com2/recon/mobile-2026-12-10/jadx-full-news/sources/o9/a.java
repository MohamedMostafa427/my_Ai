package o9;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f15937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f15938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f15939d;

    public a(String name, boolean z10) {
        k.f(name, "name");
        this.f15936a = name;
        this.f15937b = z10;
        this.f15939d = -1L;
    }

    public final boolean a() {
        return this.f15937b;
    }

    public final String b() {
        return this.f15936a;
    }

    public final long c() {
        return this.f15939d;
    }

    public final d d() {
        return this.f15938c;
    }

    public final void e(d queue) {
        k.f(queue, "queue");
        d dVar = this.f15938c;
        if (dVar == queue) {
            return;
        }
        if (dVar != null) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.f15938c = queue;
    }

    public abstract long f();

    public final void g(long j10) {
        this.f15939d = j10;
    }

    public String toString() {
        return this.f15936a;
    }

    public /* synthetic */ a(String str, boolean z10, int i10, f fVar) {
        this(str, (i10 & 2) != 0 ? true : z10);
    }
}
