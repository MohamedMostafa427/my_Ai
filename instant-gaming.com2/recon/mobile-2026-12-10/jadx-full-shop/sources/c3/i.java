package c3;

import p3.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i implements w2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f6387a;

    public i(Object obj) {
        this.f6387a = k.e(obj);
    }

    @Override // w2.c
    public final int c() {
        return 1;
    }

    @Override // w2.c
    public Class d() {
        return this.f6387a.getClass();
    }

    @Override // w2.c
    public final Object get() {
        return this.f6387a;
    }

    @Override // w2.c
    public void a() {
    }
}
