package androidx.room.util;

import androidx.room.RoomDatabase;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(z1.b bVar) {
        b.a(bVar);
    }

    public static final Object b(RoomDatabase roomDatabase, boolean z10, e8.c cVar) {
        return DBUtil__DBUtil_androidKt.a(roomDatabase, z10, cVar);
    }

    public static final Object c(RoomDatabase roomDatabase, boolean z10, boolean z11, m8.l lVar) {
        return DBUtil__DBUtil_androidKt.b(roomDatabase, z10, z11, lVar);
    }

    public static final Object d(RoomDatabase roomDatabase, boolean z10, boolean z11, m8.l lVar, e8.c cVar) {
        return DBUtil__DBUtil_androidKt.c(roomDatabase, z10, z11, lVar, cVar);
    }

    public static final int e(File file) {
        return DBUtil__DBUtil_androidKt.d(file);
    }
}
