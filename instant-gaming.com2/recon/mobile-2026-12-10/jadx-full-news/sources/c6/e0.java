package c6;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final f0 f6388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IntentFilter f6389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f6390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Set f6391d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c0 f6392e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f6393f = false;

    protected e0(f0 f0Var, IntentFilter intentFilter, Context context) {
        this.f6388a = f0Var;
        this.f6389b = intentFilter;
        this.f6390c = e.a(context);
    }

    private final void a() {
        c0 c0Var;
        if ((this.f6393f || !this.f6391d.isEmpty()) && this.f6392e == null) {
            c0 c0Var2 = new c0(this, null);
            this.f6392e = c0Var2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.f6390c.registerReceiver(c0Var2, this.f6389b, 2);
            } else {
                this.f6390c.registerReceiver(c0Var2, this.f6389b);
            }
        }
        if (this.f6393f || !this.f6391d.isEmpty() || (c0Var = this.f6392e) == null) {
            return;
        }
        this.f6390c.unregisterReceiver(c0Var);
        this.f6392e = null;
    }

    protected abstract void b(Context context, Intent intent);

    public final synchronized void c(boolean z10) {
        this.f6393f = z10;
        a();
    }

    public final synchronized void d(Object obj) {
        Iterator it = new HashSet(this.f6391d).iterator();
        while (it.hasNext()) {
            ((h6.a) it.next()).a(obj);
        }
    }

    public final synchronized boolean e() {
        return this.f6392e != null;
    }
}
