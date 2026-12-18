package androidx.work.impl;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends v1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f5680c = new f();

    private f() {
        super(11, 12);
    }

    @Override // v1.b
    public void a(a2.c db) {
        kotlin.jvm.internal.j.f(db, "db");
        db.v("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
    }
}
