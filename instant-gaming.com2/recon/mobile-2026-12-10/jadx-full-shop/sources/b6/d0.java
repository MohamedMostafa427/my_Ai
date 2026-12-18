package b6;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.appupdate.internal.zzy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f6136o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f6138b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f6144h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f6148l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f6149m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.play.core.appupdate.q f6150n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f6140d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f6141e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f6142f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f6146j = new IBinder.DeathRecipient() { // from class: b6.v
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            d0.j(this.f6170a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f6147k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6139c = "AppUpdateService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f6145i = new WeakReference(null);

    public d0(Context context, s sVar, String str, Intent intent, com.google.android.play.core.appupdate.q qVar, y yVar) {
        this.f6137a = context;
        this.f6138b = sVar;
        this.f6144h = intent;
        this.f6150n = qVar;
    }

    public static /* synthetic */ void j(d0 d0Var) {
        d0Var.f6138b.d("reportBinderDeath", new Object[0]);
        android.support.v4.media.a.a(d0Var.f6145i.get());
        d0Var.f6138b.d("%s : Binder has died.", d0Var.f6139c);
        Iterator it = d0Var.f6140d.iterator();
        while (it.hasNext()) {
            ((t) it.next()).c(d0Var.v());
        }
        d0Var.f6140d.clear();
        synchronized (d0Var.f6142f) {
            d0Var.w();
        }
    }

    static /* bridge */ /* synthetic */ void n(final d0 d0Var, final TaskCompletionSource taskCompletionSource) {
        d0Var.f6141e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: b6.u
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f6168a.t(taskCompletionSource, task);
            }
        });
    }

    static /* bridge */ /* synthetic */ void p(d0 d0Var, t tVar) {
        if (d0Var.f6149m != null || d0Var.f6143g) {
            if (!d0Var.f6143g) {
                tVar.run();
                return;
            } else {
                d0Var.f6138b.d("Waiting to bind to the service.", new Object[0]);
                d0Var.f6140d.add(tVar);
                return;
            }
        }
        d0Var.f6138b.d("Initiate binding to the service.", new Object[0]);
        d0Var.f6140d.add(tVar);
        c0 c0Var = new c0(d0Var, null);
        d0Var.f6148l = c0Var;
        d0Var.f6143g = true;
        if (d0Var.f6137a.bindService(d0Var.f6144h, c0Var, 1)) {
            return;
        }
        d0Var.f6138b.d("Failed to bind to the service.", new Object[0]);
        d0Var.f6143g = false;
        Iterator it = d0Var.f6140d.iterator();
        while (it.hasNext()) {
            ((t) it.next()).c(new zzy());
        }
        d0Var.f6140d.clear();
    }

    static /* bridge */ /* synthetic */ void q(d0 d0Var) {
        d0Var.f6138b.d("linkToDeath", new Object[0]);
        try {
            d0Var.f6149m.asBinder().linkToDeath(d0Var.f6146j, 0);
        } catch (RemoteException e10) {
            d0Var.f6138b.c(e10, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void r(d0 d0Var) {
        d0Var.f6138b.d("unlinkToDeath", new Object[0]);
        d0Var.f6149m.asBinder().unlinkToDeath(d0Var.f6146j, 0);
    }

    private final RemoteException v() {
        return new RemoteException(String.valueOf(this.f6139c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        Iterator it = this.f6141e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(v());
        }
        this.f6141e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f6136o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f6139c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f6139c, 10);
                    handlerThread.start();
                    map.put(this.f6139c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f6139c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f6149m;
    }

    public final void s(t tVar, TaskCompletionSource taskCompletionSource) {
        c().post(new w(this, tVar.b(), taskCompletionSource, tVar));
    }

    final /* synthetic */ void t(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f6142f) {
            this.f6141e.remove(taskCompletionSource);
        }
    }

    public final void u(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f6142f) {
            this.f6141e.remove(taskCompletionSource);
        }
        c().post(new x(this));
    }
}
