package c3;

import p3.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i implements w2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f6374a;

    public i(Object obj) {
        this.f6374a = k.e(obj);
    }

    @Override // w2.c
    public final int c() {
        return 1;
    }

    @Override // w2.c
    public Class d() {
        return this.f6374a.getClass();
    }

    @Override // w2.c
    public final Object get() {
        return this.f6374a;
    }

    @Override // w2.c
    public void a() {
    }
}
