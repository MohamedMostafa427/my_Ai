package i6;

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
import com.google.android.play.core.review.internal.zzu;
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
public final class t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f13790n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f13792b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f13798h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f13802l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f13803m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f13794d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f13795e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f13796f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f13800j = new IBinder.DeathRecipient() { // from class: i6.k
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            t.j(this.f13779a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f13801k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f13793c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f13799i = new WeakReference(null);

    public t(Context context, i iVar, String str, Intent intent, com.google.android.play.core.review.e eVar, o oVar) {
        this.f13791a = context;
        this.f13792b = iVar;
        this.f13798h = intent;
    }

    public static /* synthetic */ void j(t tVar) {
        tVar.f13792b.c("reportBinderDeath", new Object[0]);
        android.support.v4.media.a.a(tVar.f13799i.get());
        tVar.f13792b.c("%s : Binder has died.", tVar.f13793c);
        Iterator it = tVar.f13794d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(tVar.v());
        }
        tVar.f13794d.clear();
        synchronized (tVar.f13796f) {
            tVar.w();
        }
    }

    static /* bridge */ /* synthetic */ void n(final t tVar, final TaskCompletionSource taskCompletionSource) {
        tVar.f13795e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: i6.l
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f13780a.t(taskCompletionSource, task);
            }
        });
    }

    static /* bridge */ /* synthetic */ void p(t tVar, j jVar) {
        if (tVar.f13803m != null || tVar.f13797g) {
            if (!tVar.f13797g) {
                jVar.run();
                return;
            } else {
                tVar.f13792b.c("Waiting to bind to the service.", new Object[0]);
                tVar.f13794d.add(jVar);
                return;
            }
        }
        tVar.f13792b.c("Initiate binding to the service.", new Object[0]);
        tVar.f13794d.add(jVar);
        r rVar = new r(tVar, null);
        tVar.f13802l = rVar;
        tVar.f13797g = true;
        if (tVar.f13791a.bindService(tVar.f13798h, rVar, 1)) {
            return;
        }
        tVar.f13792b.c("Failed to bind to the service.", new Object[0]);
        tVar.f13797g = false;
        Iterator it = tVar.f13794d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(new zzu());
        }
        tVar.f13794d.clear();
    }

    static /* bridge */ /* synthetic */ void q(t tVar) {
        tVar.f13792b.c("linkToDeath", new Object[0]);
        try {
            tVar.f13803m.asBinder().linkToDeath(tVar.f13800j, 0);
        } catch (RemoteException e10) {
            tVar.f13792b.b(e10, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void r(t tVar) {
        tVar.f13792b.c("unlinkToDeath", new Object[0]);
        tVar.f13803m.asBinder().unlinkToDeath(tVar.f13800j, 0);
    }

    private final RemoteException v() {
        return new RemoteException(String.valueOf(this.f13793c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        Iterator it = this.f13795e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(v());
        }
        this.f13795e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f13790n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f13793c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f13793c, 10);
                    handlerThread.start();
                    map.put(this.f13793c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f13793c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f13803m;
    }

    public final void s(j jVar, TaskCompletionSource taskCompletionSource) {
        c().post(new m(this, jVar.b(), taskCompletionSource, jVar));
    }

    final /* synthetic */ void t(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f13796f) {
            this.f13795e.remove(taskCompletionSource);
        }
    }

    public final void u(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f13796f) {
            this.f13795e.remove(taskCompletionSource);
        }
        c().post(new n(this));
    }
}
