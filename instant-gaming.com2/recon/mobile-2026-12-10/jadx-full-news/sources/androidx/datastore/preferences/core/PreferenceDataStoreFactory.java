package androidx.datastore.preferences.core;

import androidx.datastore.core.FileStorage;
import androidx.datastore.core.g;
import androidx.datastore.core.h;
import androidx.datastore.core.w;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.l0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceDataStoreFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PreferenceDataStoreFactory f3065a = new PreferenceDataStoreFactory();

    private PreferenceDataStoreFactory() {
    }

    public final g a(w storage, d1.b bVar, List migrations, l0 scope) {
        k.f(storage, "storage");
        k.f(migrations, "migrations");
        k.f(scope, "scope");
        return new PreferenceDataStore(h.f3015a.b(storage, bVar, migrations, scope));
    }

    public final g b(d1.b bVar, List migrations, l0 scope, final m8.a produceFile) {
        k.f(migrations, "migrations");
        k.f(scope, "scope");
        k.f(produceFile, "produceFile");
        return new PreferenceDataStore(a(new FileStorage(e.f3068a, null, new m8.a() { // from class: androidx.datastore.preferences.core.PreferenceDataStoreFactory$create$delegate$1
            {
                super(0);
            }

            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final File invoke() {
                File file = (File) produceFile.invoke();
                if (k.a(j8.e.d(file), "preferences_pb")) {
                    File absoluteFile = file.getAbsoluteFile();
                    k.e(absoluteFile, "file.absoluteFile");
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
            }
        }, 2, null), bVar, migrations, scope));
    }
}
