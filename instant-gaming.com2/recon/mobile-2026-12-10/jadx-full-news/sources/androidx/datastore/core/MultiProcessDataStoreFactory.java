package androidx.datastore.core;

import java.io.File;
import java.util.List;
import kotlinx.coroutines.l0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class MultiProcessDataStoreFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MultiProcessDataStoreFactory f2990a = new MultiProcessDataStoreFactory();

    private MultiProcessDataStoreFactory() {
    }

    public final g a(t serializer, d1.b bVar, List migrations, final l0 scope, m8.a produceFile) {
        kotlin.jvm.internal.k.f(serializer, "serializer");
        kotlin.jvm.internal.k.f(migrations, "migrations");
        kotlin.jvm.internal.k.f(scope, "scope");
        kotlin.jvm.internal.k.f(produceFile, "produceFile");
        FileStorage fileStorage = new FileStorage(serializer, new m8.l() { // from class: androidx.datastore.core.MultiProcessDataStoreFactory$create$1
            {
                super(1);
            }

            @Override // m8.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final m invoke(File it) {
                kotlin.jvm.internal.k.f(it, "it");
                return new MultiProcessCoordinator(scope.q(), it);
            }
        }, produceFile);
        List listE = kotlin.collections.k.e(DataMigrationInitializer.f2937a.b(migrations));
        d aVar = bVar;
        if (bVar == null) {
            aVar = new d1.a();
        }
        return new DataStoreImpl(fileStorage, listE, aVar, scope);
    }
}
