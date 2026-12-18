package t8;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f17525a;

    public a(f sequence) {
        kotlin.jvm.internal.k.f(sequence, "sequence");
        this.f17525a = new AtomicReference(sequence);
    }

    @Override // t8.f
    public Iterator iterator() {
        f fVar = (f) this.f17525a.getAndSet(null);
        if (fVar != null) {
            return fVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
