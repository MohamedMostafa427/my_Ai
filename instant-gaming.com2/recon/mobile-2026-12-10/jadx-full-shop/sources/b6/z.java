package b6;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class z extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ IBinder f6175c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ c0 f6176e;

    z(c0 c0Var, IBinder iBinder) {
        this.f6176e = c0Var;
        this.f6175c = iBinder;
    }

    @Override // b6.t
    public final void a() {
        this.f6176e.f6135a.f6149m = k.r0(this.f6175c);
        d0.q(this.f6176e.f6135a);
        this.f6176e.f6135a.f6143g = false;
        Iterator it = this.f6176e.f6135a.f6140d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f6176e.f6135a.f6140d.clear();
    }
}
