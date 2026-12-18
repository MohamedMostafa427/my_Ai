package androidx.work.impl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends v1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f5730c = new m();

    private m() {
        super(6, 7);
    }

    @Override // v1.b
    public void a(a2.c db) {
        kotlin.jvm.internal.k.f(db, "db");
        db.v("\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
    }
}
