package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.e1;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f5765i = androidx.work.t.i("ForceStopRunnable");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f5766j = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5767a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e1 f5768c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f0 f5769e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5770h = 0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f5771a = androidx.work.t.i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            androidx.work.t.e().j(f5771a, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, e1 e1Var) {
        this.f5767a = context.getApplicationContext();
        this.f5768c = e1Var;
        this.f5769e = e1Var.p();
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, c(context), i10);
    }

    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentD = d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f5766j;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentD);
        }
    }

    public boolean a() {
        boolean zI = k2.k.i(this.f5767a, this.f5768c.t());
        WorkDatabase workDatabaseT = this.f5768c.t();
        n2.n0 n0VarX = workDatabaseT.X();
        n2.g0 g0VarW = workDatabaseT.W();
        workDatabaseT.h();
        try {
            List<n2.m0> listN = n0VarX.n();
            boolean z10 = (listN == null || listN.isEmpty()) ? false : true;
            if (z10) {
                for (n2.m0 m0Var : listN) {
                    n0VarX.i(WorkInfo.State.ENQUEUED, m0Var.f15723a);
                    n0VarX.h(m0Var.f15723a, -512);
                    n0VarX.c(m0Var.f15723a, -1L);
                }
            }
            g0VarW.c();
            workDatabaseT.P();
            workDatabaseT.p();
            return z10 || zI;
        } catch (Throwable th) {
            workDatabaseT.p();
            throw th;
        }
    }

    public void b() {
        boolean zA = a();
        if (h()) {
            androidx.work.t.e().a(f5765i, "Rescheduling Workers.");
            this.f5768c.x();
            this.f5768c.p().f(false);
        } else if (e()) {
            androidx.work.t.e().a(f5765i, "Application was force-stopped, rescheduling.");
            this.f5768c.x();
            this.f5769e.e(this.f5768c.m().a().currentTimeMillis());
        } else if (zA) {
            androidx.work.t.e().a(f5765i, "Found unfinished work, scheduling it.");
            androidx.work.impl.x.f(this.f5768c.m(), this.f5768c.t(), this.f5768c.r());
        }
    }

    public boolean e() {
        try {
            int i10 = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentD = d(this.f5767a, i10 >= 31 ? 570425344 : 536870912);
            if (i10 >= 30) {
                if (pendingIntentD != null) {
                    pendingIntentD.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.f5767a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jA = this.f5769e.a();
                    for (int i11 = 0; i11 < historicalProcessExitReasons.size(); i11++) {
                        ApplicationExitInfo applicationExitInfoA = n.a(historicalProcessExitReasons.get(i11));
                        if (applicationExitInfoA.getReason() == 10 && applicationExitInfoA.getTimestamp() >= jA) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentD == null) {
                g(this.f5767a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e10) {
            e = e10;
            androidx.work.t.e().l(f5765i, "Ignoring exception", e);
            return true;
        } catch (SecurityException e11) {
            e = e11;
            androidx.work.t.e().l(f5765i, "Ignoring exception", e);
            return true;
        }
    }

    public boolean f() {
        androidx.work.b bVarM = this.f5768c.m();
        if (TextUtils.isEmpty(bVarM.c())) {
            androidx.work.t.e().a(f5765i, "The default process name was not specified.");
            return true;
        }
        boolean zB = g0.b(this.f5767a, bVarM);
        androidx.work.t.e().a(f5765i, "Is default app process = " + zB);
        return zB;
    }

    public boolean h() {
        return this.f5768c.p().b();
    }

    public void i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        try {
            if (f()) {
                while (true) {
                    try {
                        androidx.work.impl.h0.c(this.f5767a);
                        androidx.work.t.e().a(f5765i, "Performing cleanup operations.");
                        try {
                            b();
                            break;
                        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e10) {
                            i10 = this.f5770h + 1;
                            this.f5770h = i10;
                            if (i10 >= 3) {
                                String str = l0.n.a(this.f5767a) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                                androidx.work.t tVarE = androidx.work.t.e();
                                String str2 = f5765i;
                                tVarE.d(str2, str, e10);
                                IllegalStateException illegalStateException = new IllegalStateException(str, e10);
                                p0.a aVarE = this.f5768c.m().e();
                                if (aVarE == null) {
                                    throw illegalStateException;
                                }
                                androidx.work.t.e().b(str2, "Routing exception to the specified exception handler", illegalStateException);
                                aVarE.accept(illegalStateException);
                                break;
                            }
                            androidx.work.t.e().b(f5765i, "Retrying after " + (((long) i10) * 300), e10);
                            i(((long) this.f5770h) * 300);
                        }
                        androidx.work.t.e().b(f5765i, "Retrying after " + (((long) i10) * 300), e10);
                        i(((long) this.f5770h) * 300);
                    } catch (SQLiteException e11) {
                        androidx.work.t.e().c(f5765i, "Unexpected SQLite exception during migrations");
                        IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                        p0.a aVarE2 = this.f5768c.m().e();
                        if (aVarE2 == null) {
                            throw illegalStateException2;
                        }
                        aVarE2.accept(illegalStateException2);
                    }
                }
            }
            this.f5768c.w();
        } catch (Throwable th) {
            this.f5768c.w();
            throw th;
        }
    }
}
