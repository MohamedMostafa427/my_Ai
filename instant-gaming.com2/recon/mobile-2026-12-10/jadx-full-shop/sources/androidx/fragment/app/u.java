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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f3848a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f3849c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f3850e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f3851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final FragmentManager f3852i;

    u(p pVar) {
        this(pVar, pVar, new Handler(), 0);
    }

    Activity e() {
        return this.f3848a;
    }

    Context f() {
        return this.f3849c;
    }

    public Handler g() {
        return this.f3850e;
    }

    public abstract void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object i();

    public abstract LayoutInflater j();

    public abstract boolean l(String str);

    public void m(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (i10 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        d0.a.p(this.f3849c, intent, bundle);
    }

    public void n(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        androidx.core.app.b.B(this.f3848a, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    public abstract void o();

    u(Activity activity, Context context, Handler handler, int i10) {
        this.f3852i = new c0();
        this.f3848a = activity;
        this.f3849c = (Context) p0.g.h(context, "context == null");
        this.f3850e = (Handler) p0.g.h(handler, "handler == null");
        this.f3851h = i10;
    }

    public void k(Fragment fragment, String[] strArr, int i10) {
    }
}
