package i3;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import com.bumptech.glide.load.resource.bitmap.i0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class o implements Handler.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f13745f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile com.bumptech.glide.h f13746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f13747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.collection.a f13748c = new androidx.collection.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f13749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f13750e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements b {
        a() {
        }

        @Override // i3.o.b
        public com.bumptech.glide.h a(com.bumptech.glide.b bVar, j jVar, p pVar, Context context) {
            return new com.bumptech.glide.h(bVar, jVar, pVar, context);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        com.bumptech.glide.h a(com.bumptech.glide.b bVar, j jVar, p pVar, Context context);
    }

    public o(b bVar) {
        bVar = bVar == null ? f13745f : bVar;
        this.f13747b = bVar;
        this.f13750e = new m(bVar);
        this.f13749d = b();
    }

    private static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static i b() {
        return (i0.f7019f && i0.f7018e) ? new h() : new f();
    }

    private static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private com.bumptech.glide.h f(Context context) {
        if (this.f13746a == null) {
            synchronized (this) {
                try {
                    if (this.f13746a == null) {
                        this.f13746a = this.f13747b.a(com.bumptech.glide.b.c(context.getApplicationContext()), new i3.a(), new g(), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f13746a;
    }

    private static boolean g(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    public com.bumptech.glide.h d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (p3.l.s() && !(context instanceof Application)) {
            if (context instanceof androidx.fragment.app.p) {
                return e((androidx.fragment.app.p) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return d(contextWrapper.getBaseContext());
                }
            }
        }
        return f(context);
    }

    public com.bumptech.glide.h e(androidx.fragment.app.p pVar) {
        if (p3.l.r()) {
            return d(pVar.getApplicationContext());
        }
        a(pVar);
        this.f13749d.a(pVar);
        boolean zG = g(pVar);
        return this.f13750e.b(pVar, com.bumptech.glide.b.c(pVar.getApplicationContext()), pVar.getLifecycle(), pVar.getSupportFragmentManager(), zG);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }
}
