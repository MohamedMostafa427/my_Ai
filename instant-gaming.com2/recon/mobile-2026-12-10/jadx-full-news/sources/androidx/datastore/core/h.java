package androidx.datastore.core;

import java.util.List;
import kotlinx.coroutines.l0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f3015a = new h();

    private h() {
    }

    public final g a(t serializer, d1.b bVar, List migrations, l0 scope, m8.a produceFile) {
        kotlin.jvm.internal.k.f(serializer, "serializer");
        kotlin.jvm.internal.k.f(migrations, "migrations");
        kotlin.jvm.internal.k.f(scope, "scope");
        kotlin.jvm.internal.k.f(produceFile, "produceFile");
        return b(new FileStorage(serializer, null, produceFile, 2, null), bVar, migrations, scope);
    }

    public final g b(w storage, d1.b bVar, List migrations, l0 scope) {
        kotlin.jvm.internal.k.f(storage, "storage");
        kotlin.jvm.internal.k.f(migrations, "migrations");
        kotlin.jvm.internal.k.f(scope, "scope");
        d aVar = bVar;
        if (bVar == null) {
            aVar = new d1.a();
        }
        return new DataStoreImpl(storage, kotlin.collections.k.e(DataMigrationInitializer.f2937a.b(migrations)), aVar, scope);
    }
}
