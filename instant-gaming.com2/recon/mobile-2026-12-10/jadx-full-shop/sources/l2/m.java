package l2;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f15470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f15471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f15472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f15473e;

    public m(Context context, o2.b taskExecutor, g batteryChargingTracker, c batteryNotLowTracker, g networkStateTracker, g storageNotLowTracker) {
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(taskExecutor, "taskExecutor");
        kotlin.jvm.internal.j.f(batteryChargingTracker, "batteryChargingTracker");
        kotlin.jvm.internal.j.f(batteryNotLowTracker, "batteryNotLowTracker");
        kotlin.jvm.internal.j.f(networkStateTracker, "networkStateTracker");
        kotlin.jvm.internal.j.f(storageNotLowTracker, "storageNotLowTracker");
        this.f15469a = context;
        this.f15470b = batteryChargingTracker;
        this.f15471c = batteryNotLowTracker;
        this.f15472d = networkStateTracker;
        this.f15473e = storageNotLowTracker;
    }

    public final g a() {
        return this.f15470b;
    }

    public final c b() {
        return this.f15471c;
    }

    public final Context c() {
        return this.f15469a;
    }

    public final g d() {
        return this.f15472d;
    }

    public final g e() {
        return this.f15473e;
    }

    public /* synthetic */ m(Context context, o2.b bVar, g gVar, c cVar, g gVar2, g gVar3, int i10, kotlin.jvm.internal.f fVar) {
        g aVar;
        c cVar2;
        g gVarA;
        g kVar;
        if ((i10 & 4) != 0) {
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.j.e(applicationContext, "getApplicationContext(...)");
            aVar = new a(applicationContext, bVar);
        } else {
            aVar = gVar;
        }
        if ((i10 & 8) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            kotlin.jvm.internal.j.e(applicationContext2, "getApplicationContext(...)");
            cVar2 = new c(applicationContext2, bVar);
        } else {
            cVar2 = cVar;
        }
        if ((i10 & 16) != 0) {
            Context applicationContext3 = context.getApplicationContext();
            kotlin.jvm.internal.j.e(applicationContext3, "getApplicationContext(...)");
            gVarA = j.a(applicationContext3, bVar);
        } else {
            gVarA = gVar2;
        }
        if ((i10 & 32) != 0) {
            Context applicationContext4 = context.getApplicationContext();
            kotlin.jvm.internal.j.e(applicationContext4, "getApplicationContext(...)");
            kVar = new k(applicationContext4, bVar);
        } else {
            kVar = gVar3;
        }
        this(context, bVar, aVar, cVar2, gVarA, kVar);
    }
}
