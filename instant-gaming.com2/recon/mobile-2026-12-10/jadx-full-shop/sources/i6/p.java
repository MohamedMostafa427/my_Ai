package i6;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class p extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ IBinder f13786c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ r f13787e;

    p(r rVar, IBinder iBinder) {
        this.f13786c = iBinder;
        this.f13787e = rVar;
    }

    @Override // i6.j
    public final void a() {
        this.f13787e.f13789a.f13803m = e.r0(this.f13786c);
        t.q(this.f13787e.f13789a);
        this.f13787e.f13789a.f13797g = false;
        Iterator it = this.f13787e.f13789a.f13794d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f13787e.f13789a.f13794d.clear();
    }
}
