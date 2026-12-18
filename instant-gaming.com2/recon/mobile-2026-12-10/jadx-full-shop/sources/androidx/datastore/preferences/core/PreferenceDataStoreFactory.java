package androidx.datastore.preferences.core;

import androidx.datastore.core.FileStorage;
import androidx.datastore.core.g;
import androidx.datastore.core.h;
import androidx.datastore.core.w;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceDataStoreFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PreferenceDataStoreFactory f3060a = new PreferenceDataStoreFactory();

    private PreferenceDataStoreFactory() {
    }

    public final g a(w storage, d1.b bVar, List migrations, l0 scope) {
        j.f(storage, "storage");
        j.f(migrations, "migrations");
        j.f(scope, "scope");
        return new PreferenceDataStore(h.f3010a.b(storage, bVar, migrations, scope));
    }

    public final g b(d1.b bVar, List migrations, l0 scope, final m8.a produceFile) {
        j.f(migrations, "migrations");
        j.f(scope, "scope");
        j.f(produceFile, "produceFile");
        return new PreferenceDataStore(a(new FileStorage(e.f3063a, null, new m8.a() { // from class: androidx.datastore.preferences.core.PreferenceDataStoreFactory$create$delegate$1
            {
                super(0);
            }

            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final File invoke() {
                File file = (File) produceFile.invoke();
                if (j.a(j8.e.d(file), "preferences_pb")) {
                    File absoluteFile = file.getAbsoluteFile();
                    j.e(absoluteFile, "file.absoluteFile");
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
            }
        }, 2, null), bVar, migrations, scope));
    }
}
