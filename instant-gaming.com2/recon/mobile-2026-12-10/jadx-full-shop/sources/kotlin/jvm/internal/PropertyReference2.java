package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference2 extends PropertyReference implements s8.i {
    public PropertyReference2(Class cls, String str, String str2, int i10) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected s8.b computeReflected() {
        return l.f(this);
    }

    @Override // s8.i
    public s8.i.a getGetter() {
        ((s8.i) getReflected()).getGetter();
        return null;
    }

    @Override // m8.p
    public Object invoke(Object obj, Object obj2) {
        return j(obj, obj2);
    }
}
