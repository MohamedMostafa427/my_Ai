package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class b implements e, com.bumptech.glide.load.data.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f6821a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f6822c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e.a f6823e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u2.b f6825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f6826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6827k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile a3.n.a f6828l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private File f6829m;

    b(f fVar, e.a aVar) {
        this(fVar.c(), fVar, aVar);
    }

    private boolean a() {
        return this.f6827k < this.f6826j.size();
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean b() {
        q3.b.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z10 = false;
                if (this.f6826j != null && a()) {
                    this.f6828l = null;
                    while (!z10 && a()) {
                        List list = this.f6826j;
                        int i10 = this.f6827k;
                        this.f6827k = i10 + 1;
                        this.f6828l = ((a3.n) list.get(i10)).b(this.f6829m, this.f6822c.t(), this.f6822c.f(), this.f6822c.k());
                        if (this.f6828l != null && this.f6822c.u(this.f6828l.f179c.a())) {
                            this.f6828l.f179c.e(this.f6822c.l(), this);
                            z10 = true;
                        }
                    }
                    q3.b.e();
                    return z10;
                }
                int i11 = this.f6824h + 1;
                this.f6824h = i11;
                if (i11 >= this.f6821a.size()) {
                    q3.b.e();
                    return false;
                }
                u2.b bVar = (u2.b) this.f6821a.get(this.f6824h);
                File fileB = this.f6822c.d().b(new c(bVar, this.f6822c.p()));
                this.f6829m = fileB;
                if (fileB != null) {
                    this.f6825i = bVar;
                    this.f6826j = this.f6822c.j(fileB);
                    this.f6827k = 0;
                }
            } catch (Throwable th) {
                q3.b.e();
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f6823e.a(this.f6825i, exc, this.f6828l.f179c, DataSource.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        a3.n.a aVar = this.f6828l;
        if (aVar != null) {
            aVar.f179c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f6823e.c(this.f6825i, obj, this.f6828l.f179c, DataSource.DATA_DISK_CACHE, this.f6825i);
    }

    b(List list, f fVar, e.a aVar) {
        this.f6824h = -1;
        this.f6821a = list;
        this.f6822c = fVar;
        this.f6823e = aVar;
    }
}
