package androidx.room;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f4717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f4718b;

    public j(RoomDatabase database) {
        kotlin.jvm.internal.k.f(database, "database");
        this.f4717a = database;
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        kotlin.jvm.internal.k.e(setNewSetFromMap, "newSetFromMap(...)");
        this.f4718b = setNewSetFromMap;
    }
}
