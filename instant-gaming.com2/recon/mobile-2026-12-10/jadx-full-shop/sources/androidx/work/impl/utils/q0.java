package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.ListenableFutureKt;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import n2.s1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class q0 implements androidx.work.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5848d = androidx.work.t.i("WMFgUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2.b f5849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final m2.a f5850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n2.n0 f5851c;

    public q0(WorkDatabase workDatabase, m2.a aVar, o2.b bVar) {
        this.f5850b = aVar;
        this.f5849a = bVar;
        this.f5851c = workDatabase.X();
    }

    public static /* synthetic */ Void b(q0 q0Var, UUID uuid, androidx.work.i iVar, Context context) {
        q0Var.getClass();
        String string = uuid.toString();
        n2.m0 m0VarT = q0Var.f5851c.t(string);
        if (m0VarT == null || m0VarT.f15724b.b()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        q0Var.f5850b.a(string, iVar);
        context.startService(androidx.work.impl.foreground.a.e(context, s1.a(m0VarT), iVar));
        return null;
    }

    @Override // androidx.work.j
    public ListenableFuture a(final Context context, final UUID uuid, final androidx.work.i iVar) {
        return ListenableFutureKt.f(this.f5849a.c(), "setForegroundAsync", new m8.a() { // from class: androidx.work.impl.utils.p0
            @Override // m8.a
            public final Object invoke() {
                return q0.b(this.f5841a, uuid, iVar, context);
            }
        });
    }
}
