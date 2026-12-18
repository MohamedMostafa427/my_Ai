package c6;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class m0 extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ IBinder f6411c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ o0 f6412e;

    m0(o0 o0Var, IBinder iBinder) {
        this.f6411c = iBinder;
        this.f6412e = o0Var;
    }

    @Override // c6.g0
    public final void a() {
        this.f6412e.f6414a.f6429m = v.r0(this.f6411c);
        q0.r(this.f6412e.f6414a);
        this.f6412e.f6414a.f6423g = false;
        Iterator it = this.f6412e.f6414a.f6420d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f6412e.f6414a.f6420d.clear();
    }
}
