package c6;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class m0 extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ IBinder f6424c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ o0 f6425e;

    m0(o0 o0Var, IBinder iBinder) {
        this.f6424c = iBinder;
        this.f6425e = o0Var;
    }

    @Override // c6.g0
    public final void a() {
        this.f6425e.f6427a.f6442m = v.r0(this.f6424c);
        q0.r(this.f6425e.f6427a);
        this.f6425e.f6427a.f6436g = false;
        Iterator it = this.f6425e.f6427a.f6433d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f6425e.f6427a.f6433d.clear();
    }
}
