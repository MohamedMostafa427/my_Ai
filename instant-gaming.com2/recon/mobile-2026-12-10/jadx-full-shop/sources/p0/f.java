package p0;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class f extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f16568c;

    public f(int i10) {
        super(i10);
        this.f16568c = new Object();
    }

    @Override // p0.e, p0.d
    public boolean a(Object instance) {
        boolean zA;
        j.f(instance, "instance");
        synchronized (this.f16568c) {
            zA = super.a(instance);
        }
        return zA;
    }

    @Override // p0.e, p0.d
    public Object b() {
        Object objB;
        synchronized (this.f16568c) {
            objB = super.b();
        }
        return objB;
    }
}
