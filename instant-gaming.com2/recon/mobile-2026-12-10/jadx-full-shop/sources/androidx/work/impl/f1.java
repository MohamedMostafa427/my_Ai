package androidx.work.impl;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 extends v1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f5682c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Context context) {
        super(9, 10);
        kotlin.jvm.internal.j.f(context, "context");
        this.f5682c = context;
    }

    @Override // v1.b
    public void a(a2.c db) {
        kotlin.jvm.internal.j.f(db, "db");
        db.v("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        androidx.work.impl.utils.f0.c(this.f5682c, db);
        androidx.work.impl.utils.s.c(this.f5682c, db);
    }
}
