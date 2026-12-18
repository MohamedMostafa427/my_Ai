package d5;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import e5.u;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f13043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f13044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y7.a f13045d;

    public i(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4) {
        this.f13042a = aVar;
        this.f13043b = aVar2;
        this.f13044c = aVar3;
        this.f13045d = aVar4;
    }

    public static i a(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static u c(Context context, f5.d dVar, SchedulerConfig schedulerConfig, h5.a aVar) {
        return (u) z4.d.d(h.a(context, dVar, schedulerConfig, aVar));
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((Context) this.f13042a.get(), (f5.d) this.f13043b.get(), (SchedulerConfig) this.f13044c.get(), (h5.a) this.f13045d.get());
    }
}
