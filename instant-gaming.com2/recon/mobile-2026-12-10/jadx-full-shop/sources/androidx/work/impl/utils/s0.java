package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.ListenableFutureKt;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class s0 implements androidx.work.b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f5856c = androidx.work.t.i("WorkProgressUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WorkDatabase f5857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o2.b f5858b;

    public s0(WorkDatabase workDatabase, o2.b bVar) {
        this.f5857a = workDatabase;
        this.f5858b = bVar;
    }

    public static /* synthetic */ Void a(s0 s0Var, UUID uuid, androidx.work.f fVar) {
        s0Var.getClass();
        String string = uuid.toString();
        androidx.work.t tVarE = androidx.work.t.e();
        String str = f5856c;
        tVarE.a(str, "Updating progress for " + uuid + " (" + fVar + ")");
        s0Var.f5857a.h();
        try {
            n2.m0 m0VarT = s0Var.f5857a.X().t(string);
            if (m0VarT == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (m0VarT.f15724b == WorkInfo.State.RUNNING) {
                s0Var.f5857a.W().b(new n2.f0(string, fVar));
            } else {
                androidx.work.t.e().k(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
            }
            s0Var.f5857a.P();
            s0Var.f5857a.p();
            return null;
        } catch (Throwable th) {
            try {
                androidx.work.t.e().d(f5856c, "Error updating Worker progress", th);
                throw th;
            } catch (Throwable th2) {
                s0Var.f5857a.p();
                throw th2;
            }
        }
    }

    public ListenableFuture b(Context context, final UUID uuid, final androidx.work.f fVar) {
        return ListenableFutureKt.f(this.f5858b.c(), "updateProgress", new m8.a() { // from class: androidx.work.impl.utils.r0
            @Override // m8.a
            public final Object invoke() {
                return s0.a(this.f5853a, uuid, fVar);
            }
        });
    }
}
