package androidx.datastore.core;

import java.util.List;
import kotlinx.coroutines.l0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f3010a = new h();

    private h() {
    }

    public final g a(t serializer, d1.b bVar, List migrations, l0 scope, m8.a produceFile) {
        kotlin.jvm.internal.j.f(serializer, "serializer");
        kotlin.jvm.internal.j.f(migrations, "migrations");
        kotlin.jvm.internal.j.f(scope, "scope");
        kotlin.jvm.internal.j.f(produceFile, "produceFile");
        return b(new FileStorage(serializer, null, produceFile, 2, null), bVar, migrations, scope);
    }

    public final g b(w storage, d1.b bVar, List migrations, l0 scope) {
        kotlin.jvm.internal.j.f(storage, "storage");
        kotlin.jvm.internal.j.f(migrations, "migrations");
        kotlin.jvm.internal.j.f(scope, "scope");
        d aVar = bVar;
        if (bVar == null) {
            aVar = new d1.a();
        }
        return new DataStoreImpl(storage, kotlin.collections.k.e(DataMigrationInitializer.f2932a.b(migrations)), aVar, scope);
    }
}
