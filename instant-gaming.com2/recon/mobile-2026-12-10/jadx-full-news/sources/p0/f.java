package p0;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class f extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f16552c;

    public f(int i10) {
        super(i10);
        this.f16552c = new Object();
    }

    @Override // p0.e, p0.d
    public boolean a(Object instance) {
        boolean zA;
        k.f(instance, "instance");
        synchronized (this.f16552c) {
            zA = super.a(instance);
        }
        return zA;
    }

    @Override // p0.e, p0.d
    public Object b() {
        Object objB;
        synchronized (this.f16552c) {
            objB = super.b();
        }
        return objB;
    }
}
