package androidx.work.impl;

import androidx.room.RoomDatabase;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends RoomDatabase.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.work.a f5602a;

    public c(androidx.work.a clock) {
        kotlin.jvm.internal.k.f(clock, "clock");
        this.f5602a = clock;
    }

    private final long g() {
        return this.f5602a.currentTimeMillis() - g0.f5707a;
    }

    private final String h() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + g() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @Override // androidx.room.RoomDatabase.b
    public void e(a2.c db) {
        kotlin.jvm.internal.k.f(db, "db");
        super.e(db);
        db.q();
        try {
            db.v(h());
            db.N();
        } finally {
            db.Y();
        }
    }
}
