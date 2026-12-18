package e5;

import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f13163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f5.d f13164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f13165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g5.a f13166d;

    s(Executor executor, f5.d dVar, u uVar, g5.a aVar) {
        this.f13163a = executor;
        this.f13164b = dVar;
        this.f13165c = uVar;
        this.f13166d = aVar;
    }

    public static /* synthetic */ Object a(s sVar) {
        Iterator it = sVar.f13164b.K().iterator();
        while (it.hasNext()) {
            sVar.f13165c.a((x4.p) it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f13163a.execute(new Runnable() { // from class: e5.q
            @Override // java.lang.Runnable
            public final void run() {
                s sVar = this.f13161a;
                sVar.f13166d.e(new g5.a.InterfaceC0171a() { // from class: e5.r
                    @Override // g5.a.InterfaceC0171a
                    public final Object c() {
                        return s.a(sVar);
                    }
                });
            }
        });
    }
}
