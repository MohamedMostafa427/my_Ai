package d5;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13041a;

    public g(y7.a aVar) {
        this.f13041a = aVar;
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
        return a((h5.a) this.f13041a.get());
    }
}
