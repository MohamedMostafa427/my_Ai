package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class q implements e, com.bumptech.glide.load.data.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.a f6927a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f6928c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6929e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6930h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u2.b f6931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f6932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile a3.n.a f6934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private File f6935m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r f6936n;

    q(f fVar, e.a aVar) {
        this.f6928c = fVar;
        this.f6927a = aVar;
    }

    private boolean a() {
        return this.f6933k < this.f6932j.size();
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean b() {
        q3.b.a("ResourceCacheGenerator.startNext");
        try {
            List listC = this.f6928c.c();
            boolean z10 = false;
            if (listC.isEmpty()) {
                q3.b.e();
                return false;
            }
            List listM = this.f6928c.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.f6928c.r())) {
                    q3.b.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f6928c.i() + " to " + this.f6928c.r());
            }
            while (true) {
                if (this.f6932j != null && a()) {
                    this.f6934l = null;
                    while (!z10 && a()) {
                        List list = this.f6932j;
                        int i10 = this.f6933k;
                        this.f6933k = i10 + 1;
                        this.f6934l = ((a3.n) list.get(i10)).b(this.f6935m, this.f6928c.t(), this.f6928c.f(), this.f6928c.k());
                        if (this.f6934l != null && this.f6928c.u(this.f6934l.f183c.a())) {
                            this.f6934l.f183c.e(this.f6928c.l(), this);
                            z10 = true;
                        }
                    }
                    q3.b.e();
                    return z10;
                }
                int i11 = this.f6930h + 1;
                this.f6930h = i11;
                if (i11 >= listM.size()) {
                    int i12 = this.f6929e + 1;
                    this.f6929e = i12;
                    if (i12 >= listC.size()) {
                        q3.b.e();
                        return false;
                    }
                    this.f6930h = 0;
                }
                u2.b bVar = (u2.b) listC.get(this.f6929e);
                Class cls = (Class) listM.get(this.f6930h);
                this.f6936n = new r(this.f6928c.b(), bVar, this.f6928c.p(), this.f6928c.t(), this.f6928c.f(), this.f6928c.s(cls), cls, this.f6928c.k());
                File fileB = this.f6928c.d().b(this.f6936n);
                this.f6935m = fileB;
                if (fileB != null) {
                    this.f6931i = bVar;
                    this.f6932j = this.f6928c.j(fileB);
                    this.f6933k = 0;
                }
            }
        } catch (Throwable th) {
            q3.b.e();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f6927a.a(this.f6936n, exc, this.f6934l.f183c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        a3.n.a aVar = this.f6934l;
        if (aVar != null) {
            aVar.f183c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f6927a.c(this.f6931i, obj, this.f6934l.f183c, DataSource.RESOURCE_DISK_CACHE, this.f6936n);
    }
}
