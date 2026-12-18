package d1;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.d;
import e8.c;
import kotlin.jvm.internal.k;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f13012a;

    public b(l produceNewData) {
        k.f(produceNewData, "produceNewData");
        this.f13012a = produceNewData;
    }

    @Override // androidx.datastore.core.d
    public Object a(CorruptionException corruptionException, c cVar) {
        return this.f13012a.invoke(corruptionException);
    }
}
