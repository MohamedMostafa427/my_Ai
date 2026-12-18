package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class q implements e, com.bumptech.glide.load.data.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.a f6940a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f6941c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6942e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6943h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u2.b f6944i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f6945j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6946k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile a3.n.a f6947l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private File f6948m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r f6949n;

    q(f fVar, e.a aVar) {
        this.f6941c = fVar;
        this.f6940a = aVar;
    }

    private boolean a() {
        return this.f6946k < this.f6945j.size();
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean b() {
        q3.b.a("ResourceCacheGenerator.startNext");
        try {
            List listC = this.f6941c.c();
            boolean z10 = false;
            if (listC.isEmpty()) {
                q3.b.e();
                return false;
            }
            List listM = this.f6941c.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.f6941c.r())) {
                    q3.b.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f6941c.i() + " to " + this.f6941c.r());
            }
            while (true) {
                if (this.f6945j != null && a()) {
                    this.f6947l = null;
                    while (!z10 && a()) {
                        List list = this.f6945j;
                        int i10 = this.f6946k;
                        this.f6946k = i10 + 1;
                        this.f6947l = ((a3.n) list.get(i10)).b(this.f6948m, this.f6941c.t(), this.f6941c.f(), this.f6941c.k());
                        if (this.f6947l != null && this.f6941c.u(this.f6947l.f179c.a())) {
                            this.f6947l.f179c.e(this.f6941c.l(), this);
                            z10 = true;
                        }
                    }
                    q3.b.e();
                    return z10;
                }
                int i11 = this.f6943h + 1;
                this.f6943h = i11;
                if (i11 >= listM.size()) {
                    int i12 = this.f6942e + 1;
                    this.f6942e = i12;
                    if (i12 >= listC.size()) {
                        q3.b.e();
                        return false;
                    }
                    this.f6943h = 0;
                }
                u2.b bVar = (u2.b) listC.get(this.f6942e);
                Class cls = (Class) listM.get(this.f6943h);
                this.f6949n = new r(this.f6941c.b(), bVar, this.f6941c.p(), this.f6941c.t(), this.f6941c.f(), this.f6941c.s(cls), cls, this.f6941c.k());
                File fileB = this.f6941c.d().b(this.f6949n);
                this.f6948m = fileB;
                if (fileB != null) {
                    this.f6944i = bVar;
                    this.f6945j = this.f6941c.j(fileB);
                    this.f6946k = 0;
                }
            }
        } catch (Throwable th) {
            q3.b.e();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f6940a.a(this.f6949n, exc, this.f6947l.f179c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        a3.n.a aVar = this.f6947l;
        if (aVar != null) {
            aVar.f179c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f6940a.c(this.f6944i, obj, this.f6947l.f179c, DataSource.RESOURCE_DISK_CACHE, this.f6949n);
    }
}
