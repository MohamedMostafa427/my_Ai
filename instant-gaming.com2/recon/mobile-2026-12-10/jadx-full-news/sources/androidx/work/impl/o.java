package androidx.work.impl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends v1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f5737c = new o();

    private o() {
        super(8, 9);
    }

    @Override // v1.b
    public void a(a2.c db) {
        kotlin.jvm.internal.k.f(db, "db");
        db.v("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
