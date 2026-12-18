package t8;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f17540a;

    public a(f sequence) {
        kotlin.jvm.internal.j.f(sequence, "sequence");
        this.f17540a = new AtomicReference(sequence);
    }

    @Override // t8.f
    public Iterator iterator() {
        f fVar = (f) this.f17540a.getAndSet(null);
        if (fVar != null) {
            return fVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
