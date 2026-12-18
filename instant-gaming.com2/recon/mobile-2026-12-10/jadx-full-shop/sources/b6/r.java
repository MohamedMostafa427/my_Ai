package b6;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final s f6160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IntentFilter f6161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f6162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Set f6163d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q f6164e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f6165f = false;

    protected r(s sVar, IntentFilter intentFilter, Context context) {
        this.f6160a = sVar;
        this.f6161b = intentFilter;
        this.f6162c = e0.a(context);
    }

    private final void e() {
        q qVar;
        if (!this.f6163d.isEmpty() && this.f6164e == null) {
            q qVar2 = new q(this, null);
            this.f6164e = qVar2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.f6162c.registerReceiver(qVar2, this.f6161b, 2);
            } else {
                this.f6162c.registerReceiver(qVar2, this.f6161b);
            }
        }
        if (!this.f6163d.isEmpty() || (qVar = this.f6164e) == null) {
            return;
        }
        this.f6162c.unregisterReceiver(qVar);
        this.f6164e = null;
    }

    protected abstract void a(Context context, Intent intent);

    public final synchronized void b(h6.a aVar) {
        this.f6160a.d("registerListener", new Object[0]);
        d.a(aVar, "Registered Play Core listener should not be null.");
        this.f6163d.add(aVar);
        e();
    }

    public final synchronized void c(h6.a aVar) {
        this.f6160a.d("unregisterListener", new Object[0]);
        d.a(aVar, "Unregistered Play Core listener should not be null.");
        this.f6163d.remove(aVar);
        e();
    }

    public final synchronized void d(Object obj) {
        Iterator it = new HashSet(this.f6163d).iterator();
        while (it.hasNext()) {
            ((h6.a) it.next()).a(obj);
        }
    }
}
