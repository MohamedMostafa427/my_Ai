package b6;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final s f6165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IntentFilter f6166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f6167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Set f6168d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q f6169e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f6170f = false;

    protected r(s sVar, IntentFilter intentFilter, Context context) {
        this.f6165a = sVar;
        this.f6166b = intentFilter;
        this.f6167c = e0.a(context);
    }

    private final void e() {
        q qVar;
        if (!this.f6168d.isEmpty() && this.f6169e == null) {
            q qVar2 = new q(this, null);
            this.f6169e = qVar2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.f6167c.registerReceiver(qVar2, this.f6166b, 2);
            } else {
                this.f6167c.registerReceiver(qVar2, this.f6166b);
            }
        }
        if (!this.f6168d.isEmpty() || (qVar = this.f6169e) == null) {
            return;
        }
        this.f6167c.unregisterReceiver(qVar);
        this.f6169e = null;
    }

    protected abstract void a(Context context, Intent intent);

    public final synchronized void b(h6.a aVar) {
        this.f6165a.d("registerListener", new Object[0]);
        d.a(aVar, "Registered Play Core listener should not be null.");
        this.f6168d.add(aVar);
        e();
    }

    public final synchronized void c(h6.a aVar) {
        this.f6165a.d("unregisterListener", new Object[0]);
        d.a(aVar, "Unregistered Play Core listener should not be null.");
        this.f6168d.remove(aVar);
        e();
    }

    public final synchronized void d(Object obj) {
        Iterator it = new HashSet(this.f6168d).iterator();
        while (it.hasNext()) {
            ((h6.a) it.next()).a(obj);
        }
    }
}
