package i3;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import com.bumptech.glide.load.resource.bitmap.i0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class o implements Handler.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f13728f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile com.bumptech.glide.h f13729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f13730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.collection.a f13731c = new androidx.collection.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f13732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f13733e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements b {
        a() {
        }

        @Override // i3.o.b
        public com.bumptech.glide.h a(com.bumptech.glide.b bVar, j jVar, p pVar, Context context) {
            return new com.bumptech.glide.h(bVar, jVar, pVar, context);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        com.bumptech.glide.h a(com.bumptech.glide.b bVar, j jVar, p pVar, Context context);
    }

    public o(b bVar) {
        bVar = bVar == null ? f13728f : bVar;
        this.f13730b = bVar;
        this.f13733e = new m(bVar);
        this.f13732d = b();
    }

    private static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static i b() {
        return (i0.f7006f && i0.f7005e) ? new h() : new f();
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
        if (this.f13729a == null) {
            synchronized (this) {
                try {
                    if (this.f13729a == null) {
                        this.f13729a = this.f13730b.a(com.bumptech.glide.b.c(context.getApplicationContext()), new i3.a(), new g(), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f13729a;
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
        this.f13732d.a(pVar);
        boolean zG = g(pVar);
        return this.f13733e.b(pVar, com.bumptech.glide.b.c(pVar.getApplicationContext()), pVar.getLifecycle(), pVar.getSupportFragmentManager(), zG);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }
}
