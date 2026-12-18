package g;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f13436a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Context f13437b;

    public final void a(b listener) {
        j.f(listener, "listener");
        Context context = this.f13437b;
        if (context != null) {
            listener.a(context);
        }
        this.f13436a.add(listener);
    }

    public final void b() {
        this.f13437b = null;
    }

    public final void c(Context context) {
        j.f(context, "context");
        this.f13437b = context;
        Iterator it = this.f13436a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(context);
        }
    }

    public final Context d() {
        return this.f13437b;
    }

    public final void e(b listener) {
        j.f(listener, "listener");
        this.f13436a.remove(listener);
    }
}
