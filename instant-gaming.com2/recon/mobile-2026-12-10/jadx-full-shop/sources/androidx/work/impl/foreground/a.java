package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.i;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.constraints.WorkConstraintsTrackerKt;
import androidx.work.impl.constraints.h;
import androidx.work.impl.e;
import androidx.work.impl.e1;
import androidx.work.t;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlinx.coroutines.u1;
import n2.m0;
import n2.s1;
import n2.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a implements h, e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final String f5688o = t.i("SystemFgDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f5689a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e1 f5690c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o2.b f5691e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Object f5692h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    z f5693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Map f5694j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Map f5695k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Map f5696l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final WorkConstraintsTracker f5697m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f5698n;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class RunnableC0079a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f5699a;

        RunnableC0079a(String str) {
            this.f5699a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            m0 m0VarG = a.this.f5690c.q().g(this.f5699a);
            if (m0VarG == null || !m0VarG.m()) {
                return;
            }
            synchronized (a.this.f5692h) {
                a.this.f5695k.put(s1.a(m0VarG), m0VarG);
                a aVar = a.this;
                a.this.f5696l.put(s1.a(m0VarG), WorkConstraintsTrackerKt.c(aVar.f5697m, m0VarG, aVar.f5691e.a(), a.this));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface b {
        void a(int i10);

        void b(int i10, int i11, Notification notification);

        void c(int i10, Notification notification);

        void d(int i10);
    }

    a(Context context) {
        this.f5689a = context;
        e1 e1VarO = e1.o(context);
        this.f5690c = e1VarO;
        this.f5691e = e1VarO.v();
        this.f5693i = null;
        this.f5694j = new LinkedHashMap();
        this.f5696l = new HashMap();
        this.f5695k = new HashMap();
        this.f5697m = new WorkConstraintsTracker(this.f5690c.s());
        this.f5690c.q().e(this);
    }

    public static Intent e(Context context, z zVar, i iVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", iVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", iVar.a());
        intent.putExtra("KEY_NOTIFICATION", iVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", zVar.b());
        intent.putExtra("KEY_GENERATION", zVar.a());
        return intent;
    }

    public static Intent f(Context context, z zVar, i iVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", zVar.b());
        intent.putExtra("KEY_GENERATION", zVar.a());
        intent.putExtra("KEY_NOTIFICATION_ID", iVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", iVar.a());
        intent.putExtra("KEY_NOTIFICATION", iVar.b());
        return intent;
    }

    public static Intent g(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void h(Intent intent) {
        t.e().f(f5688o, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f5690c.k(UUID.fromString(stringExtra));
    }

    private void i(Intent intent) {
        if (this.f5698n == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int iA = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        z zVar = new z(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        t.e().a(f5688o, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        i iVar = new i(intExtra, notification, intExtra2);
        this.f5694j.put(zVar, iVar);
        i iVar2 = (i) this.f5694j.get(this.f5693i);
        if (iVar2 == null) {
            this.f5693i = zVar;
        } else {
            this.f5698n.c(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = this.f5694j.entrySet().iterator();
                while (it.hasNext()) {
                    iA |= ((i) ((Map.Entry) it.next()).getValue()).a();
                }
                iVar = new i(iVar2.c(), iVar2.b(), iA);
            } else {
                iVar = iVar2;
            }
        }
        this.f5698n.b(iVar.c(), iVar.a(), iVar.b());
    }

    private void j(Intent intent) {
        t.e().f(f5688o, "Started foreground service " + intent);
        this.f5691e.d(new RunnableC0079a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // androidx.work.impl.constraints.h
    public void a(m0 m0Var, androidx.work.impl.constraints.b bVar) {
        if (bVar instanceof androidx.work.impl.constraints.b.C0078b) {
            String str = m0Var.f15723a;
            t.e().a(f5688o, "Constraints unmet for WorkSpec " + str);
            this.f5690c.z(s1.a(m0Var), ((androidx.work.impl.constraints.b.C0078b) bVar).a());
        }
    }

    @Override // androidx.work.impl.e
    public void c(z zVar, boolean z10) {
        Map.Entry entry;
        synchronized (this.f5692h) {
            try {
                u1 u1Var = ((m0) this.f5695k.remove(zVar)) != null ? (u1) this.f5696l.remove(zVar) : null;
                if (u1Var != null) {
                    u1Var.d(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        i iVar = (i) this.f5694j.remove(zVar);
        if (zVar.equals(this.f5693i)) {
            if (this.f5694j.size() > 0) {
                Iterator it = this.f5694j.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f5693i = (z) entry.getKey();
                if (this.f5698n != null) {
                    i iVar2 = (i) entry.getValue();
                    this.f5698n.b(iVar2.c(), iVar2.a(), iVar2.b());
                    this.f5698n.d(iVar2.c());
                }
            } else {
                this.f5693i = null;
            }
        }
        b bVar = this.f5698n;
        if (iVar == null || bVar == null) {
            return;
        }
        t.e().a(f5688o, "Removing Notification (id: " + iVar.c() + ", workSpecId: " + zVar + ", notificationType: " + iVar.a());
        bVar.d(iVar.c());
    }

    void k(Intent intent, int i10) {
        t.e().f(f5688o, "Stopping foreground service");
        b bVar = this.f5698n;
        if (bVar != null) {
            bVar.a(i10);
        }
    }

    void l() {
        this.f5698n = null;
        synchronized (this.f5692h) {
            try {
                Iterator it = this.f5696l.values().iterator();
                while (it.hasNext()) {
                    ((u1) it.next()).d(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5690c.q().m(this);
    }

    void m(Intent intent, int i10) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            j(intent);
            i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            k(intent, i10);
        }
    }

    void n(int i10, int i11) {
        t.e().f(f5688o, "Foreground service timed out, FGS type: " + i11);
        for (Map.Entry entry : this.f5694j.entrySet()) {
            if (((i) entry.getValue()).a() == i11) {
                this.f5690c.z((z) entry.getKey(), -128);
            }
        }
        b bVar = this.f5698n;
        if (bVar != null) {
            bVar.a(i10);
        }
    }

    void o(b bVar) {
        if (this.f5698n != null) {
            t.e().c(f5688o, "A callback already exists.");
        } else {
            this.f5698n = bVar;
        }
    }
}
