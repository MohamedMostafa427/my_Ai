package androidx.datastore.preferences.core;

import androidx.datastore.core.g;
import kotlin.jvm.internal.j;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceDataStore implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f3059a;

    public PreferenceDataStore(g delegate) {
        j.f(delegate, "delegate");
        this.f3059a = delegate;
    }

    @Override // androidx.datastore.core.g
    public Object a(p pVar, e8.c cVar) {
        return this.f3059a.a(new PreferenceDataStore$updateData$2(pVar, null), cVar);
    }

    @Override // androidx.datastore.core.g
    public kotlinx.coroutines.flow.b getData() {
        return this.f3059a.getData();
    }
}
