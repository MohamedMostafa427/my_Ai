package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.j;
import z7.f;
import z7.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class SynchronizedLazyImpl<T> implements f, Serializable {
    private volatile Object _value;
    private m8.a initializer;
    private final Object lock;

    public SynchronizedLazyImpl(m8.a initializer, Object obj) {
        j.f(initializer, "initializer");
        this.initializer = initializer;
        this._value = k.f18843a;
        this.lock = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // z7.f
    public Object getValue() {
        Object objInvoke;
        Object obj = this._value;
        k kVar = k.f18843a;
        if (obj != kVar) {
            return obj;
        }
        synchronized (this.lock) {
            objInvoke = this._value;
            if (objInvoke == kVar) {
                m8.a aVar = this.initializer;
                j.c(aVar);
                objInvoke = aVar.invoke();
                this._value = objInvoke;
                this.initializer = null;
            }
        }
        return objInvoke;
    }

    @Override // z7.f
    public boolean isInitialized() {
        return this._value != k.f18843a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ SynchronizedLazyImpl(m8.a aVar, Object obj, int i10, kotlin.jvm.internal.f fVar) {
        this(aVar, (i10 & 2) != 0 ? null : obj);
    }
}
