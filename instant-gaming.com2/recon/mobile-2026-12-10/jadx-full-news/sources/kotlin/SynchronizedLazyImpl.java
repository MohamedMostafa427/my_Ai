package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.k;
import z7.f;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class SynchronizedLazyImpl<T> implements f, Serializable {
    private volatile Object _value;
    private m8.a initializer;
    private final Object lock;

    public SynchronizedLazyImpl(m8.a initializer, Object obj) {
        k.f(initializer, "initializer");
        this.initializer = initializer;
        this._value = z7.k.f18827a;
        this.lock = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // z7.f
    public Object getValue() {
        Object objInvoke;
        Object obj = this._value;
        z7.k kVar = z7.k.f18827a;
        if (obj != kVar) {
            return obj;
        }
        synchronized (this.lock) {
            objInvoke = this._value;
            if (objInvoke == kVar) {
                m8.a aVar = this.initializer;
                k.c(aVar);
                objInvoke = aVar.invoke();
                this._value = objInvoke;
                this.initializer = null;
            }
        }
        return objInvoke;
    }

    @Override // z7.f
    public boolean isInitialized() {
        return this._value != z7.k.f18827a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ SynchronizedLazyImpl(m8.a aVar, Object obj, int i10, kotlin.jvm.internal.f fVar) {
        this(aVar, (i10 & 2) != 0 ? null : obj);
    }
}
