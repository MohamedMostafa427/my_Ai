package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class b implements e, com.bumptech.glide.load.data.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f6808a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f6809c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e.a f6810e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u2.b f6812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f6813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile a3.n.a f6815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private File f6816m;

    b(f fVar, e.a aVar) {
        this(fVar.c(), fVar, aVar);
    }

    private boolean a() {
        return this.f6814k < this.f6813j.size();
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean b() {
        q3.b.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z10 = false;
                if (this.f6813j != null && a()) {
                    this.f6815l = null;
                    while (!z10 && a()) {
                        List list = this.f6813j;
                        int i10 = this.f6814k;
                        this.f6814k = i10 + 1;
                        this.f6815l = ((a3.n) list.get(i10)).b(this.f6816m, this.f6809c.t(), this.f6809c.f(), this.f6809c.k());
                        if (this.f6815l != null && this.f6809c.u(this.f6815l.f183c.a())) {
                            this.f6815l.f183c.e(this.f6809c.l(), this);
                            z10 = true;
                        }
                    }
                    q3.b.e();
                    return z10;
                }
                int i11 = this.f6811h + 1;
                this.f6811h = i11;
                if (i11 >= this.f6808a.size()) {
                    q3.b.e();
                    return false;
                }
                u2.b bVar = (u2.b) this.f6808a.get(this.f6811h);
                File fileB = this.f6809c.d().b(new c(bVar, this.f6809c.p()));
                this.f6816m = fileB;
                if (fileB != null) {
                    this.f6812i = bVar;
                    this.f6813j = this.f6809c.j(fileB);
                    this.f6814k = 0;
                }
            } catch (Throwable th) {
                q3.b.e();
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f6810e.a(this.f6812i, exc, this.f6815l.f183c, DataSource.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        a3.n.a aVar = this.f6815l;
        if (aVar != null) {
            aVar.f183c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f6810e.c(this.f6812i, obj, this.f6815l.f183c, DataSource.DATA_DISK_CACHE, this.f6812i);
    }

    b(List list, f fVar, e.a aVar) {
        this.f6811h = -1;
        this.f6808a = list;
        this.f6809c = fVar;
        this.f6810e = aVar;
    }
}
