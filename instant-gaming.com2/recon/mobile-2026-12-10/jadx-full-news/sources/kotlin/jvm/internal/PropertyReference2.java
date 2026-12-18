package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference2 extends PropertyReference implements s8.i {
    public PropertyReference2(Class cls, String str, String str2, int i10) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected s8.b computeReflected() {
        return m.f(this);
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
