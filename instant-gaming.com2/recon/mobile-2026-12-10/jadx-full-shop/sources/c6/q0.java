package c6;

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
import com.google.android.play.core.assetpacks.internal.aa;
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
public final class q0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f6429n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0 f6431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6432c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f6437h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f6441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f6442m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f6433d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f6434e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f6435f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f6439j = new IBinder.DeathRecipient() { // from class: c6.h0
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            q0.j(this.f6410a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f6440k = new AtomicInteger(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f6438i = new WeakReference(null);

    public q0(Context context, f0 f0Var, String str, Intent intent, com.google.android.play.core.assetpacks.d dVar, l0 l0Var) {
        this.f6430a = context;
        this.f6431b = f0Var;
        this.f6432c = str;
        this.f6437h = intent;
    }

    public static /* synthetic */ void j(q0 q0Var) {
        q0Var.f6431b.d("reportBinderDeath", new Object[0]);
        android.support.v4.media.a.a(q0Var.f6438i.get());
        q0Var.f6431b.d("%s : Binder has died.", q0Var.f6432c);
        Iterator it = q0Var.f6433d.iterator();
        while (it.hasNext()) {
            ((g0) it.next()).c(q0Var.v());
        }
        q0Var.f6433d.clear();
        synchronized (q0Var.f6435f) {
            q0Var.w();
        }
    }

    public static /* synthetic */ void k(q0 q0Var, TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (q0Var.f6435f) {
            q0Var.f6434e.remove(taskCompletionSource);
        }
    }

    static /* bridge */ /* synthetic */ void o(final q0 q0Var, final TaskCompletionSource taskCompletionSource) {
        q0Var.f6434e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: c6.i0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                q0.k(this.f6411a, taskCompletionSource, task);
            }
        });
    }

    static /* bridge */ /* synthetic */ void q(q0 q0Var, g0 g0Var) {
        if (q0Var.f6442m != null || q0Var.f6436g) {
            if (!q0Var.f6436g) {
                g0Var.run();
                return;
            } else {
                q0Var.f6431b.d("Waiting to bind to the service.", new Object[0]);
                q0Var.f6433d.add(g0Var);
                return;
            }
        }
        q0Var.f6431b.d("Initiate binding to the service.", new Object[0]);
        q0Var.f6433d.add(g0Var);
        o0 o0Var = new o0(q0Var, null);
        q0Var.f6441l = o0Var;
        q0Var.f6436g = true;
        if (q0Var.f6430a.bindService(q0Var.f6437h, o0Var, 1)) {
            return;
        }
        q0Var.f6431b.d("Failed to bind to the service.", new Object[0]);
        q0Var.f6436g = false;
        Iterator it = q0Var.f6433d.iterator();
        while (it.hasNext()) {
            ((g0) it.next()).c(new aa());
        }
        q0Var.f6433d.clear();
    }

    static /* bridge */ /* synthetic */ void r(q0 q0Var) {
        q0Var.f6431b.d("linkToDeath", new Object[0]);
        try {
            q0Var.f6442m.asBinder().linkToDeath(q0Var.f6439j, 0);
        } catch (RemoteException e10) {
            q0Var.f6431b.c(e10, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void s(q0 q0Var) {
        q0Var.f6431b.d("unlinkToDeath", new Object[0]);
        q0Var.f6442m.asBinder().unlinkToDeath(q0Var.f6439j, 0);
    }

    private final RemoteException v() {
        return new RemoteException(String.valueOf(this.f6432c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        Iterator it = this.f6434e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(v());
        }
        this.f6434e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f6429n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f6432c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f6432c, 10);
                    handlerThread.start();
                    map.put(this.f6432c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f6432c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f6442m;
    }

    public final void t(g0 g0Var, TaskCompletionSource taskCompletionSource) {
        c().post(new j0(this, g0Var.b(), taskCompletionSource, g0Var));
    }

    public final void u(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f6435f) {
            this.f6434e.remove(taskCompletionSource);
        }
        c().post(new k0(this));
    }
}
