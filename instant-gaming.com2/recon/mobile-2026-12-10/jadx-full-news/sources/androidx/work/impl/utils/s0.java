package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.ListenableFutureKt;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class s0 implements androidx.work.b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f5861c = androidx.work.t.i("WorkProgressUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WorkDatabase f5862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o2.b f5863b;

    public s0(WorkDatabase workDatabase, o2.b bVar) {
        this.f5862a = workDatabase;
        this.f5863b = bVar;
    }

    public static /* synthetic */ Void a(s0 s0Var, UUID uuid, androidx.work.f fVar) {
        s0Var.getClass();
        String string = uuid.toString();
        androidx.work.t tVarE = androidx.work.t.e();
        String str = f5861c;
        tVarE.a(str, "Updating progress for " + uuid + " (" + fVar + ")");
        s0Var.f5862a.h();
        try {
            n2.m0 m0VarT = s0Var.f5862a.X().t(string);
            if (m0VarT == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (m0VarT.f15708b == WorkInfo.State.RUNNING) {
                s0Var.f5862a.W().b(new n2.f0(string, fVar));
            } else {
                androidx.work.t.e().k(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
            }
            s0Var.f5862a.P();
            s0Var.f5862a.p();
            return null;
        } catch (Throwable th) {
            try {
                androidx.work.t.e().d(f5861c, "Error updating Worker progress", th);
                throw th;
            } catch (Throwable th2) {
                s0Var.f5862a.p();
                throw th2;
            }
        }
    }

    public ListenableFuture b(Context context, final UUID uuid, final androidx.work.f fVar) {
        return ListenableFutureKt.f(this.f5863b.c(), "updateProgress", new m8.a() { // from class: androidx.work.impl.utils.r0
            @Override // m8.a
            public final Object invoke() {
                return s0.a(this.f5858a, uuid, fVar);
            }
        });
    }
}
