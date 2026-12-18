package androidx.room;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f4712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f4713b;

    public j(RoomDatabase database) {
        kotlin.jvm.internal.j.f(database, "database");
        this.f4712a = database;
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        kotlin.jvm.internal.j.e(setNewSetFromMap, "newSetFromMap(...)");
        this.f4713b = setNewSetFromMap;
    }
}
