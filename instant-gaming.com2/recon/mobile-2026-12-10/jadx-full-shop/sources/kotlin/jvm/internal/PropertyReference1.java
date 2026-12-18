package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference1 extends PropertyReference implements s8.h {
    public PropertyReference1(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected s8.b computeReflected() {
        return l.e(this);
    }

    @Override // s8.h
    public Object getDelegate(Object obj) {
        return ((s8.h) getReflected()).getDelegate(obj);
    }

    public /* bridge */ /* synthetic */ s8.f.a getGetter() {
        mo19getGetter();
        return null;
    }

    @Override // m8.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // s8.h
    /* JADX INFO: renamed from: getGetter, reason: collision with other method in class */
    public s8.h.a mo19getGetter() {
        ((s8.h) getReflected()).mo19getGetter();
        return null;
    }
}
