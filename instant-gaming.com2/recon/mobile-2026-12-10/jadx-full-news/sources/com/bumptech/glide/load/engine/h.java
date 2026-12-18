package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h implements j, y2.h.a, m.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f6845i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f6846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f6847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y2.h f6848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f6849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f6850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f6851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f6852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.a f6853h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DecodeJob.e f6854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p0.d f6855b = q3.a.d(150, new C0106a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6856c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class C0106a implements q3.a.d {
            C0106a() {
            }

            @Override // q3.a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public DecodeJob a() {
                a aVar = a.this;
                return new DecodeJob(aVar.f6854a, aVar.f6855b);
            }
        }

        a(DecodeJob.e eVar) {
            this.f6854a = eVar;
        }

        DecodeJob a(com.bumptech.glide.d dVar, Object obj, k kVar, u2.b bVar, int i10, int i11, Class cls, Class cls2, Priority priority, w2.a aVar, Map map, boolean z10, boolean z11, boolean z12, u2.d dVar2, DecodeJob.b bVar2) {
            DecodeJob decodeJob = (DecodeJob) p3.k.e((DecodeJob) this.f6855b.b());
            int i12 = this.f6856c;
            this.f6856c = i12 + 1;
            return decodeJob.q(dVar, obj, kVar, bVar, i10, i11, cls, cls2, priority, aVar, map, z10, z11, z12, dVar2, bVar2, i12);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final z2.a f6858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final z2.a f6859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final z2.a f6860c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final z2.a f6861d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final j f6862e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final m.a f6863f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final p0.d f6864g = q3.a.d(150, new a());

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a implements q3.a.d {
            a() {
            }

            @Override // q3.a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i a() {
                b bVar = b.this;
                return new i(bVar.f6858a, bVar.f6859b, bVar.f6860c, bVar.f6861d, bVar.f6862e, bVar.f6863f, bVar.f6864g);
            }
        }

        b(z2.a aVar, z2.a aVar2, z2.a aVar3, z2.a aVar4, j jVar, m.a aVar5) {
            this.f6858a = aVar;
            this.f6859b = aVar2;
            this.f6860c = aVar3;
            this.f6861d = aVar4;
            this.f6862e = jVar;
            this.f6863f = aVar5;
        }

        i a(u2.b bVar, boolean z10, boolean z11, boolean z12, boolean z13) {
            return ((i) p3.k.e((i) this.f6864g.b())).l(bVar, z10, z11, z12, z13);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c implements DecodeJob.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y2.a.InterfaceC0272a f6866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile y2.a f6867b;

        c(y2.a.InterfaceC0272a interfaceC0272a) {
            this.f6866a = interfaceC0272a;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.e
        public y2.a a() {
            if (this.f6867b == null) {
                synchronized (this) {
                    try {
                        if (this.f6867b == null) {
                            this.f6867b = this.f6866a.build();
                        }
                        if (this.f6867b == null) {
                            this.f6867b = new y2.b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f6867b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f6868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l3.f f6869b;

        d(l3.f fVar, i iVar) {
            this.f6869b = fVar;
            this.f6868a = iVar;
        }

        public void a() {
            synchronized (h.this) {
                this.f6868a.r(this.f6869b);
            }
        }
    }

    public h(y2.h hVar, y2.a.InterfaceC0272a interfaceC0272a, z2.a aVar, z2.a aVar2, z2.a aVar3, z2.a aVar4, boolean z10) {
        this(hVar, interfaceC0272a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z10);
    }

    private m e(u2.b bVar) {
        w2.c cVarC = this.f6848c.c(bVar);
        if (cVarC == null) {
            return null;
        }
        return cVarC instanceof m ? (m) cVarC : new m(cVarC, true, true, bVar, this);
    }

    private m g(u2.b bVar) {
        m mVarE = this.f6853h.e(bVar);
        if (mVarE != null) {
            mVarE.b();
        }
        return mVarE;
    }

    private m h(u2.b bVar) {
        m mVarE = e(bVar);
        if (mVarE != null) {
            mVarE.b();
            this.f6853h.a(bVar, mVarE);
        }
        return mVarE;
    }

    private m i(k kVar, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        m mVarG = g(kVar);
        if (mVarG != null) {
            if (f6845i) {
                j("Loaded resource from active resources", j10, kVar);
            }
            return mVarG;
        }
        m mVarH = h(kVar);
        if (mVarH == null) {
            return null;
        }
        if (f6845i) {
            j("Loaded resource from cache", j10, kVar);
        }
        return mVarH;
    }

    private static void j(String str, long j10, u2.b bVar) {
        p3.g.a(j10);
        Objects.toString(bVar);
    }

    private d l(com.bumptech.glide.d dVar, Object obj, u2.b bVar, int i10, int i11, Class cls, Class cls2, Priority priority, w2.a aVar, Map map, boolean z10, boolean z11, u2.d dVar2, boolean z12, boolean z13, boolean z14, boolean z15, l3.f fVar, Executor executor, k kVar, long j10) {
        i iVarA = this.f6846a.a(kVar, z15);
        if (iVarA != null) {
            iVarA.e(fVar, executor);
            if (f6845i) {
                j("Added to existing load", j10, kVar);
            }
            return new d(fVar, iVarA);
        }
        i iVarA2 = this.f6849d.a(kVar, z12, z13, z14, z15);
        DecodeJob decodeJobA = this.f6852g.a(dVar, obj, kVar, bVar, i10, i11, cls, cls2, priority, aVar, map, z10, z11, z15, dVar2, iVarA2);
        this.f6846a.c(kVar, iVarA2);
        iVarA2.e(fVar, executor);
        iVarA2.s(decodeJobA);
        if (f6845i) {
            j("Started new load", j10, kVar);
        }
        return new d(fVar, iVarA2);
    }

    @Override // com.bumptech.glide.load.engine.m.a
    public void a(u2.b bVar, m mVar) {
        this.f6853h.d(bVar);
        if (mVar.f()) {
            this.f6848c.d(bVar, mVar);
        } else {
            this.f6850e.a(mVar, false);
        }
    }

    @Override // com.bumptech.glide.load.engine.j
    public synchronized void b(i iVar, u2.b bVar, m mVar) {
        if (mVar != null) {
            try {
                if (mVar.f()) {
                    this.f6853h.a(bVar, mVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6846a.d(bVar, iVar);
    }

    @Override // y2.h.a
    public void c(w2.c cVar) {
        this.f6850e.a(cVar, true);
    }

    @Override // com.bumptech.glide.load.engine.j
    public synchronized void d(i iVar, u2.b bVar) {
        this.f6846a.d(bVar, iVar);
    }

    public d f(com.bumptech.glide.d dVar, Object obj, u2.b bVar, int i10, int i11, Class cls, Class cls2, Priority priority, w2.a aVar, Map map, boolean z10, boolean z11, u2.d dVar2, boolean z12, boolean z13, boolean z14, boolean z15, l3.f fVar, Executor executor) {
        long jB = f6845i ? p3.g.b() : 0L;
        k kVarA = this.f6847b.a(obj, bVar, i10, i11, map, cls, cls2, dVar2);
        synchronized (this) {
            try {
                m mVarI = i(kVarA, z12, jB);
                if (mVarI == null) {
                    return l(dVar, obj, bVar, i10, i11, cls, cls2, priority, aVar, map, z10, z11, dVar2, z12, z13, z14, z15, fVar, executor, kVarA, jB);
                }
                fVar.c(mVarI, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(w2.c cVar) {
        if (!(cVar instanceof m)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((m) cVar).g();
    }

    h(y2.h hVar, y2.a.InterfaceC0272a interfaceC0272a, z2.a aVar, z2.a aVar2, z2.a aVar3, z2.a aVar4, n nVar, l lVar, com.bumptech.glide.load.engine.a aVar5, b bVar, a aVar6, s sVar, boolean z10) {
        this.f6848c = hVar;
        c cVar = new c(interfaceC0272a);
        this.f6851f = cVar;
        com.bumptech.glide.load.engine.a aVar7 = aVar5 == null ? new com.bumptech.glide.load.engine.a(z10) : aVar5;
        this.f6853h = aVar7;
        aVar7.f(this);
        this.f6847b = lVar == null ? new l() : lVar;
        this.f6846a = nVar == null ? new n() : nVar;
        this.f6849d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.f6852g = aVar6 == null ? new a(cVar) : aVar6;
        this.f6850e = sVar == null ? new s() : sVar;
        hVar.e(this);
    }
}
