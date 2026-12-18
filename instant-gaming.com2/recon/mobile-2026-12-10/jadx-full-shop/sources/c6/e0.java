package c6;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final f0 f6401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IntentFilter f6402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f6403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Set f6404d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c0 f6405e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f6406f = false;

    protected e0(f0 f0Var, IntentFilter intentFilter, Context context) {
        this.f6401a = f0Var;
        this.f6402b = intentFilter;
        this.f6403c = e.a(context);
    }

    private final void a() {
        c0 c0Var;
        if ((this.f6406f || !this.f6404d.isEmpty()) && this.f6405e == null) {
            c0 c0Var2 = new c0(this, null);
            this.f6405e = c0Var2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.f6403c.registerReceiver(c0Var2, this.f6402b, 2);
            } else {
                this.f6403c.registerReceiver(c0Var2, this.f6402b);
            }
        }
        if (this.f6406f || !this.f6404d.isEmpty() || (c0Var = this.f6405e) == null) {
            return;
        }
        this.f6403c.unregisterReceiver(c0Var);
        this.f6405e = null;
    }

    protected abstract void b(Context context, Intent intent);

    public final synchronized void c(boolean z10) {
        this.f6406f = z10;
        a();
    }

    public final synchronized void d(Object obj) {
        Iterator it = new HashSet(this.f6404d).iterator();
        while (it.hasNext()) {
            ((h6.a) it.next()).a(obj);
        }
    }

    public final synchronized boolean e() {
        return this.f6405e != null;
    }
}
