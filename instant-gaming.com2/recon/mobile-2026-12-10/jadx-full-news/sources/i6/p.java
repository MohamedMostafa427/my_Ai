package i6;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class p extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ IBinder f13769c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ r f13770e;

    p(r rVar, IBinder iBinder) {
        this.f13769c = iBinder;
        this.f13770e = rVar;
    }

    @Override // i6.j
    public final void a() {
        this.f13770e.f13772a.f13786m = e.r0(this.f13769c);
        t.q(this.f13770e.f13772a);
        this.f13770e.f13772a.f13780g = false;
        Iterator it = this.f13770e.f13772a.f13777d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f13770e.f13772a.f13777d.clear();
    }
}
