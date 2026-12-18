package l2;

import android.content.Context;
import androidx.work.t;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2.b f15440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f15441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f15442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet f15443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f15444e;

    protected g(Context context, o2.b taskExecutor) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(taskExecutor, "taskExecutor");
        this.f15440a = taskExecutor;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.k.e(applicationContext, "getApplicationContext(...)");
        this.f15441b = applicationContext;
        this.f15442c = new Object();
        this.f15443d = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(List list, g gVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((androidx.work.impl.constraints.a) it.next()).a(gVar.f15444e);
        }
    }

    public final void c(androidx.work.impl.constraints.a listener) {
        kotlin.jvm.internal.k.f(listener, "listener");
        synchronized (this.f15442c) {
            try {
                if (this.f15443d.add(listener)) {
                    if (this.f15443d.size() == 1) {
                        this.f15444e = f();
                        t.e().a(h.f15445a, getClass().getSimpleName() + ": initial state = " + this.f15444e);
                        i();
                    }
                    listener.a(this.f15444e);
                }
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final Context d() {
        return this.f15441b;
    }

    public final Object e() {
        Object obj = this.f15444e;
        return obj == null ? f() : obj;
    }

    public abstract Object f();

    public final void g(androidx.work.impl.constraints.a listener) {
        kotlin.jvm.internal.k.f(listener, "listener");
        synchronized (this.f15442c) {
            try {
                if (this.f15443d.remove(listener) && this.f15443d.isEmpty()) {
                    j();
                }
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(Object obj) {
        synchronized (this.f15442c) {
            Object obj2 = this.f15444e;
            if (obj2 == null || !kotlin.jvm.internal.k.a(obj2, obj)) {
                this.f15444e = obj;
                final List listK0 = kotlin.collections.k.k0(this.f15443d);
                this.f15440a.b().execute(new Runnable() { // from class: l2.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.b(listK0, this);
                    }
                });
                z7.m mVar = z7.m.f18828a;
            }
        }
    }

    public abstract void i();

    public abstract void j();
}
