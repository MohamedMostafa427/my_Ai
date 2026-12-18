package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference1 extends PropertyReference implements s8.h {
    public PropertyReference1(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected s8.b computeReflected() {
        return m.e(this);
    }

    @Override // s8.h
    public Object getDelegate(Object obj) {
        return ((s8.h) getReflected()).getDelegate(obj);
    }

    public /* bridge */ /* synthetic */ s8.f.a getGetter() {
        mo27getGetter();
        return null;
    }

    @Override // m8.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // s8.h
    /* JADX INFO: renamed from: getGetter, reason: collision with other method in class */
    public s8.h.a mo27getGetter() {
        ((s8.h) getReflected()).mo27getGetter();
        return null;
    }
}
