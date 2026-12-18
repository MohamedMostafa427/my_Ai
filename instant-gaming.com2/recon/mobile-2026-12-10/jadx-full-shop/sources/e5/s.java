package e5;

import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f13180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f5.d f13181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f13182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g5.a f13183d;

    s(Executor executor, f5.d dVar, u uVar, g5.a aVar) {
        this.f13180a = executor;
        this.f13181b = dVar;
        this.f13182c = uVar;
        this.f13183d = aVar;
    }

    public static /* synthetic */ Object a(s sVar) {
        Iterator it = sVar.f13181b.K().iterator();
        while (it.hasNext()) {
            sVar.f13182c.a((x4.p) it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f13180a.execute(new Runnable() { // from class: e5.q
            @Override // java.lang.Runnable
            public final void run() {
                s sVar = this.f13178a;
                sVar.f13183d.e(new g5.a.InterfaceC0172a() { // from class: e5.r
                    @Override // g5.a.InterfaceC0172a
                    public final Object c() {
                        return s.a(sVar);
                    }
                });
            }
        });
    }
}
