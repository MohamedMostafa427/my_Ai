package androidx.work.impl;

import android.content.Context;
import com.karumi.dexter.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkManagerImplExtKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(Context context, androidx.work.b bVar, o2.b bVar2, WorkDatabase workDatabase, l2.m mVar, s sVar) {
        u uVarC = x.c(context, workDatabase, bVar);
        kotlin.jvm.internal.k.e(uVarC, "createBestAvailableBackgroundScheduler(...)");
        return kotlin.collections.k.o(uVarC, new j2.b(context, bVar, mVar, sVar, new c1(sVar, bVar2), bVar2));
    }

    public static final e1 c(Context context, androidx.work.b configuration) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(configuration, "configuration");
        return e(context, configuration, null, null, null, null, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
    }

    public static final e1 d(Context context, androidx.work.b configuration, o2.b workTaskExecutor, WorkDatabase workDatabase, l2.m trackers, s processor, m8.t schedulersCreator) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(configuration, "configuration");
        kotlin.jvm.internal.k.f(workTaskExecutor, "workTaskExecutor");
        kotlin.jvm.internal.k.f(workDatabase, "workDatabase");
        kotlin.jvm.internal.k.f(trackers, "trackers");
        kotlin.jvm.internal.k.f(processor, "processor");
        kotlin.jvm.internal.k.f(schedulersCreator, "schedulersCreator");
        return new e1(context.getApplicationContext(), configuration, workTaskExecutor, workDatabase, (List) schedulersCreator.f(context, configuration, workTaskExecutor, workDatabase, trackers, processor), processor, trackers);
    }

    public static /* synthetic */ e1 e(Context context, androidx.work.b bVar, o2.b bVar2, WorkDatabase workDatabase, l2.m mVar, s sVar, m8.t tVar, int i10, Object obj) {
        l2.m mVar2;
        if ((i10 & 4) != 0) {
            bVar2 = new o2.c(bVar.n());
        }
        o2.b bVar3 = bVar2;
        if ((i10 & 8) != 0) {
            WorkDatabase.a aVar = WorkDatabase.f5552n;
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.k.e(applicationContext, "getApplicationContext(...)");
            o2.a aVarC = bVar3.c();
            kotlin.jvm.internal.k.e(aVarC, "getSerialTaskExecutor(...)");
            workDatabase = aVar.b(applicationContext, aVarC, bVar.a(), context.getResources().getBoolean(androidx.work.c0.f5507a));
        }
        if ((i10 & 16) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            kotlin.jvm.internal.k.e(applicationContext2, "getApplicationContext(...)");
            mVar2 = new l2.m(applicationContext2, bVar3, null, null, null, null, 60, null);
        } else {
            mVar2 = mVar;
        }
        return d(context, bVar, bVar3, workDatabase, mVar2, (i10 & 32) != 0 ? new s(context.getApplicationContext(), bVar, bVar3, workDatabase) : sVar, (i10 & 64) != 0 ? WorkManagerImplExtKt$WorkManagerImpl$1.f5562a : tVar);
    }

    public static final kotlinx.coroutines.l0 f(o2.b taskExecutor) {
        kotlin.jvm.internal.k.f(taskExecutor, "taskExecutor");
        kotlinx.coroutines.h0 h0VarA = taskExecutor.a();
        kotlin.jvm.internal.k.e(h0VarA, "getTaskCoroutineDispatcher(...)");
        return kotlinx.coroutines.m0.a(h0VarA);
    }
}
