package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.e1;
import androidx.work.s;
import androidx.work.t;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;
import n2.b0;
import n2.n0;
import n2.u1;
import p2.a;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        j.f(context, "context");
        j.f(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public s.a n() {
        e1 e1VarO = e1.o(a());
        j.e(e1VarO, "getInstance(...)");
        WorkDatabase workDatabaseT = e1VarO.t();
        j.e(workDatabaseT, "getWorkDatabase(...)");
        n0 n0VarX = workDatabaseT.X();
        b0 b0VarV = workDatabaseT.V();
        u1 u1VarY = workDatabaseT.Y();
        n2.s sVarU = workDatabaseT.U();
        List listF = n0VarX.f(e1VarO.m().a().currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List listN = n0VarX.n();
        List listB = n0VarX.B(200);
        if (!listF.isEmpty()) {
            t.e().f(a.f16576a, "Recently completed work:\n\n");
            t.e().f(a.f16576a, a.d(b0VarV, u1VarY, sVarU, listF));
        }
        if (!listN.isEmpty()) {
            t.e().f(a.f16576a, "Running work:\n\n");
            t.e().f(a.f16576a, a.d(b0VarV, u1VarY, sVarU, listN));
        }
        if (!listB.isEmpty()) {
            t.e().f(a.f16576a, "Enqueued work:\n\n");
            t.e().f(a.f16576a, a.d(b0VarV, u1VarY, sVarU, listB));
        }
        s.a aVarE = s.a.e();
        j.e(aVarE, "success(...)");
        return aVarE;
    }
}
