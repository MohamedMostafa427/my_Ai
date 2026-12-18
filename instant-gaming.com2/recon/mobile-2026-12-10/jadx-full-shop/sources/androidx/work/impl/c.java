package androidx.work.impl;

import androidx.room.RoomDatabase;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends RoomDatabase.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.work.a f5597a;

    public c(androidx.work.a clock) {
        kotlin.jvm.internal.j.f(clock, "clock");
        this.f5597a = clock;
    }

    private final long g() {
        return this.f5597a.currentTimeMillis() - g0.f5702a;
    }

    private final String h() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + g() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @Override // androidx.room.RoomDatabase.b
    public void e(a2.c db) {
        kotlin.jvm.internal.j.f(db, "db");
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
