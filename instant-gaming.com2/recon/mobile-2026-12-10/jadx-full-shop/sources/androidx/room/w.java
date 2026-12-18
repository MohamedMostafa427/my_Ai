package androidx.room;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class w {
    public static final void a(RoomDatabase roomDatabase, d configuration) {
        kotlin.jvm.internal.j.f(roomDatabase, "<this>");
        kotlin.jvm.internal.j.f(configuration, "configuration");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set setX = roomDatabase.x();
        int size = setX.size();
        boolean[] zArr = new boolean[size];
        Iterator it = setX.iterator();
        while (true) {
            int i10 = -1;
            if (!it.hasNext()) {
                int size2 = configuration.f4664r.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i11 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i11 < 0) {
                            break;
                        } else {
                            size2 = i11;
                        }
                    }
                }
                for (v1.b bVar : roomDatabase.j(linkedHashMap)) {
                    if (!configuration.f4650d.c(bVar.f17695a, bVar.f17696b)) {
                        configuration.f4650d.a(bVar);
                    }
                }
                return;
            }
            s8.c cVar = (s8.c) it.next();
            int size3 = configuration.f4664r.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i12 = size3 - 1;
                    if (cVar.c(configuration.f4664r.get(size3))) {
                        zArr[size3] = true;
                        i10 = size3;
                        break;
                    } else if (i12 < 0) {
                        break;
                    } else {
                        size3 = i12;
                    }
                }
            }
            if (i10 < 0) {
                throw new IllegalArgumentException(("A required auto migration spec (" + cVar.a() + ") is missing in the database configuration.").toString());
            }
            linkedHashMap.put(cVar, configuration.f4664r.get(i10));
        }
    }

    public static final void b(Set migrationStartAndEndVersions, Set migrationsNotRequiredFrom) {
        kotlin.jvm.internal.j.f(migrationStartAndEndVersions, "migrationStartAndEndVersions");
        kotlin.jvm.internal.j.f(migrationsNotRequiredFrom, "migrationsNotRequiredFrom");
        if (migrationStartAndEndVersions.isEmpty()) {
            return;
        }
        Iterator it = migrationStartAndEndVersions.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (migrationsNotRequiredFrom.contains(Integer.valueOf(iIntValue))) {
                throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: " + iIntValue).toString());
            }
        }
    }

    public static final void c(RoomDatabase roomDatabase, d configuration) {
        kotlin.jvm.internal.j.f(roomDatabase, "<this>");
        kotlin.jvm.internal.j.f(configuration, "configuration");
        Map mapA = roomDatabase.A();
        boolean[] zArr = new boolean[mapA.size()];
        for (Map.Entry entry : mapA.entrySet()) {
            s8.c cVar = (s8.c) entry.getKey();
            for (s8.c cVar2 : (List) entry.getValue()) {
                int size = configuration.f4663q.size() - 1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                while (true) {
                    int i10 = size - 1;
                    if (cVar2.c(configuration.f4663q.get(size))) {
                        zArr[size] = true;
                        break;
                    } else {
                        if (i10 < 0) {
                            size = -1;
                            break;
                        }
                        size = i10;
                    }
                }
                if (size < 0) {
                    throw new IllegalArgumentException(("A required type converter (" + cVar2.a() + ") for " + cVar.a() + " is missing in the database configuration.").toString());
                }
                roomDatabase.e(cVar2, configuration.f4663q.get(size));
            }
        }
        int size2 = configuration.f4663q.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i11 = size2 - 1;
            if (!zArr[size2]) {
                throw new IllegalArgumentException("Unexpected type converter " + configuration.f4663q.get(size2) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
            if (i11 < 0) {
                return;
            } else {
                size2 = i11;
            }
        }
    }
}
