package d1;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.d;
import e8.c;
import kotlin.jvm.internal.j;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f13029a;

    public b(l produceNewData) {
        j.f(produceNewData, "produceNewData");
        this.f13029a = produceNewData;
    }

    @Override // androidx.datastore.core.d
    public Object a(CorruptionException corruptionException, c cVar) {
        return this.f13029a.invoke(corruptionException);
    }
}
