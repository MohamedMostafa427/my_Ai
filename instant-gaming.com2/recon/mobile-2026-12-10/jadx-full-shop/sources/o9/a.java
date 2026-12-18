package o9;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f15953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f15954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f15955d;

    public a(String name, boolean z10) {
        j.f(name, "name");
        this.f15952a = name;
        this.f15953b = z10;
        this.f15955d = -1L;
    }

    public final boolean a() {
        return this.f15953b;
    }

    public final String b() {
        return this.f15952a;
    }

    public final long c() {
        return this.f15955d;
    }

    public final d d() {
        return this.f15954c;
    }

    public final void e(d queue) {
        j.f(queue, "queue");
        d dVar = this.f15954c;
        if (dVar == queue) {
            return;
        }
        if (dVar != null) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.f15954c = queue;
    }

    public abstract long f();

    public final void g(long j10) {
        this.f15955d = j10;
    }

    public String toString() {
        return this.f15952a;
    }

    public /* synthetic */ a(String str, boolean z10, int i10, f fVar) {
        this(str, (i10 & 2) != 0 ? true : z10);
    }
}
