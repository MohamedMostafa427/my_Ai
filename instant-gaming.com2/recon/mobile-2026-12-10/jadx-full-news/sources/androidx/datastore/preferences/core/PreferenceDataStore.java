package androidx.datastore.preferences.core;

import androidx.datastore.core.g;
import kotlin.jvm.internal.k;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceDataStore implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f3064a;

    public PreferenceDataStore(g delegate) {
        k.f(delegate, "delegate");
        this.f3064a = delegate;
    }

    @Override // androidx.datastore.core.g
    public Object a(p pVar, e8.c cVar) {
        return this.f3064a.a(new PreferenceDataStore$updateData$2(pVar, null), cVar);
    }

    @Override // androidx.datastore.core.g
    public kotlinx.coroutines.flow.b getData() {
        return this.f3064a.getData();
    }
}
