package d5;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13058a;

    public g(y7.a aVar) {
        this.f13058a = aVar;
    }

    public static SchedulerConfig a(h5.a aVar) {
        return (SchedulerConfig) z4.d.d(f.a(aVar));
    }

    public static g b(y7.a aVar) {
        return new g(aVar);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SchedulerConfig get() {
        return a((h5.a) this.f13058a.get());
    }
}
