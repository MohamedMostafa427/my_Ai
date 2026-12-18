package b6;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class z extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ IBinder f6180c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ c0 f6181e;

    z(c0 c0Var, IBinder iBinder) {
        this.f6181e = c0Var;
        this.f6180c = iBinder;
    }

    @Override // b6.t
    public final void a() {
        this.f6181e.f6140a.f6154m = k.r0(this.f6180c);
        d0.q(this.f6181e.f6140a);
        this.f6181e.f6140a.f6148g = false;
        Iterator it = this.f6181e.f6140a.f6145d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f6181e.f6140a.f6145d.clear();
    }
}
