package l2;

import android.content.Context;
import androidx.work.t;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2.b f15456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f15457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f15458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet f15459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f15460e;

    protected g(Context context, o2.b taskExecutor) {
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(taskExecutor, "taskExecutor");
        this.f15456a = taskExecutor;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.j.e(applicationContext, "getApplicationContext(...)");
        this.f15457b = applicationContext;
        this.f15458c = new Object();
        this.f15459d = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(List list, g gVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((androidx.work.impl.constraints.a) it.next()).a(gVar.f15460e);
        }
    }

    public final void c(androidx.work.impl.constraints.a listener) {
        kotlin.jvm.internal.j.f(listener, "listener");
        synchronized (this.f15458c) {
            try {
                if (this.f15459d.add(listener)) {
                    if (this.f15459d.size() == 1) {
                        this.f15460e = f();
                        t.e().a(h.f15461a, getClass().getSimpleName() + ": initial state = " + this.f15460e);
                        i();
                    }
                    listener.a(this.f15460e);
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final Context d() {
        return this.f15457b;
    }

    public final Object e() {
        Object obj = this.f15460e;
        return obj == null ? f() : obj;
    }

    public abstract Object f();

    public final void g(androidx.work.impl.constraints.a listener) {
        kotlin.jvm.internal.j.f(listener, "listener");
        synchronized (this.f15458c) {
            try {
                if (this.f15459d.remove(listener) && this.f15459d.isEmpty()) {
                    j();
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(Object obj) {
        synchronized (this.f15458c) {
            Object obj2 = this.f15460e;
            if (obj2 == null || !kotlin.jvm.internal.j.a(obj2, obj)) {
                this.f15460e = obj;
                final List listK0 = kotlin.collections.k.k0(this.f15459d);
                this.f15456a.b().execute(new Runnable() { // from class: l2.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.b(listK0, this);
                    }
                });
                z7.m mVar = z7.m.f18844a;
            }
        }
    }

    public abstract void i();

    public abstract void j();
}
