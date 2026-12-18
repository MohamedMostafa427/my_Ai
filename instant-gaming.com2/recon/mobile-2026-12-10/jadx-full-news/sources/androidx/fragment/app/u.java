package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class u extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f3853a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f3854c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f3855e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f3856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final FragmentManager f3857i;

    u(p pVar) {
        this(pVar, pVar, new Handler(), 0);
    }

    Activity e() {
        return this.f3853a;
    }

    Context f() {
        return this.f3854c;
    }

    public Handler g() {
        return this.f3855e;
    }

    public abstract void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object i();

    public abstract LayoutInflater j();

    public abstract boolean l(String str);

    public void m(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (i10 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        d0.a.p(this.f3854c, intent, bundle);
    }

    public void n(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        if (i10 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        androidx.core.app.b.B(this.f3853a, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    public abstract void o();

    u(Activity activity, Context context, Handler handler, int i10) {
        this.f3857i = new c0();
        this.f3853a = activity;
        this.f3854c = (Context) p0.g.h(context, "context == null");
        this.f3855e = (Handler) p0.g.h(handler, "handler == null");
        this.f3856h = i10;
    }

    public void k(Fragment fragment, String[] strArr, int i10) {
    }
}
