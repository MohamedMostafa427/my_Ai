package g;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f13419a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Context f13420b;

    public final void a(b listener) {
        k.f(listener, "listener");
        Context context = this.f13420b;
        if (context != null) {
            listener.a(context);
        }
        this.f13419a.add(listener);
    }

    public final void b() {
        this.f13420b = null;
    }

    public final void c(Context context) {
        k.f(context, "context");
        this.f13420b = context;
        Iterator it = this.f13419a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(context);
        }
    }

    public final Context d() {
        return this.f13420b;
    }

    public final void e(b listener) {
        k.f(listener, "listener");
        this.f13419a.remove(listener);
    }
}
