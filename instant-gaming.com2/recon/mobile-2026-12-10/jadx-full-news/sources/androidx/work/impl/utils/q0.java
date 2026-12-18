package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.ListenableFutureKt;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import n2.s1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class q0 implements androidx.work.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5853d = androidx.work.t.i("WMFgUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2.b f5854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final m2.a f5855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n2.n0 f5856c;

    public q0(WorkDatabase workDatabase, m2.a aVar, o2.b bVar) {
        this.f5855b = aVar;
        this.f5854a = bVar;
        this.f5856c = workDatabase.X();
    }

    public static /* synthetic */ Void b(q0 q0Var, UUID uuid, androidx.work.i iVar, Context context) {
        q0Var.getClass();
        String string = uuid.toString();
        n2.m0 m0VarT = q0Var.f5856c.t(string);
        if (m0VarT == null || m0VarT.f15708b.b()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        q0Var.f5855b.a(string, iVar);
        context.startService(androidx.work.impl.foreground.a.e(context, s1.a(m0VarT), iVar));
        return null;
    }

    @Override // androidx.work.j
    public ListenableFuture a(final Context context, final UUID uuid, final androidx.work.i iVar) {
        return ListenableFutureKt.f(this.f5854a.c(), "setForegroundAsync", new m8.a() { // from class: androidx.work.impl.utils.p0
            @Override // m8.a
            public final Object invoke() {
                return q0.b(this.f5846a, uuid, iVar, context);
            }
        });
    }
}
