package l2;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f15454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f15455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f15456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f15457e;

    public m(Context context, o2.b taskExecutor, g batteryChargingTracker, c batteryNotLowTracker, g networkStateTracker, g storageNotLowTracker) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(taskExecutor, "taskExecutor");
        kotlin.jvm.internal.k.f(batteryChargingTracker, "batteryChargingTracker");
        kotlin.jvm.internal.k.f(batteryNotLowTracker, "batteryNotLowTracker");
        kotlin.jvm.internal.k.f(networkStateTracker, "networkStateTracker");
        kotlin.jvm.internal.k.f(storageNotLowTracker, "storageNotLowTracker");
        this.f15453a = context;
        this.f15454b = batteryChargingTracker;
        this.f15455c = batteryNotLowTracker;
        this.f15456d = networkStateTracker;
        this.f15457e = storageNotLowTracker;
    }

    public final g a() {
        return this.f15454b;
    }

    public final c b() {
        return this.f15455c;
    }

    public final Context c() {
        return this.f15453a;
    }

    public final g d() {
        return this.f15456d;
    }

    public final g e() {
        return this.f15457e;
    }

    public /* synthetic */ m(Context context, o2.b bVar, g gVar, c cVar, g gVar2, g gVar3, int i10, kotlin.jvm.internal.f fVar) {
        g aVar;
        c cVar2;
        g gVarA;
        g kVar;
        if ((i10 & 4) != 0) {
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.k.e(applicationContext, "getApplicationContext(...)");
            aVar = new a(applicationContext, bVar);
        } else {
            aVar = gVar;
        }
        if ((i10 & 8) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            kotlin.jvm.internal.k.e(applicationContext2, "getApplicationContext(...)");
            cVar2 = new c(applicationContext2, bVar);
        } else {
            cVar2 = cVar;
        }
        if ((i10 & 16) != 0) {
            Context applicationContext3 = context.getApplicationContext();
            kotlin.jvm.internal.k.e(applicationContext3, "getApplicationContext(...)");
            gVarA = j.a(applicationContext3, bVar);
        } else {
            gVarA = gVar2;
        }
        if ((i10 & 32) != 0) {
            Context applicationContext4 = context.getApplicationContext();
            kotlin.jvm.internal.k.e(applicationContext4, "getApplicationContext(...)");
            kVar = new k(applicationContext4, bVar);
        } else {
            kVar = gVar3;
        }
        this(context, bVar, aVar, cVar2, gVarA, kVar);
    }
}
