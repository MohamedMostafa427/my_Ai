package kotlin;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.j;
import z7.f;
import z7.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class SafePublicationLazyImpl<T> implements f, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f14945a = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f14946c = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "_value");
    private volatile Object _value;

    /* JADX INFO: renamed from: final, reason: not valid java name */
    private final Object f0final;
    private volatile m8.a initializer;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public SafePublicationLazyImpl(m8.a initializer) {
        j.f(initializer, "initializer");
        this.initializer = initializer;
        k kVar = k.f18843a;
        this._value = kVar;
        this.f0final = kVar;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // z7.f
    public Object getValue() {
        Object obj = this._value;
        k kVar = k.f18843a;
        if (obj != kVar) {
            return obj;
        }
        m8.a aVar = this.initializer;
        if (aVar != null) {
            Object objInvoke = aVar.invoke();
            if (androidx.concurrent.futures.a.a(f14946c, this, kVar, objInvoke)) {
                this.initializer = null;
                return objInvoke;
            }
        }
        return this._value;
    }

    @Override // z7.f
    public boolean isInitialized() {
        return this._value != k.f18843a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
