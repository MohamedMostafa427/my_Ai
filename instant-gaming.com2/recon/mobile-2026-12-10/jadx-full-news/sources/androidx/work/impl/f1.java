package androidx.work.impl;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f1 extends v1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f5687c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Context context) {
        super(9, 10);
        kotlin.jvm.internal.k.f(context, "context");
        this.f5687c = context;
    }

    @Override // v1.b
    public void a(a2.c db) {
        kotlin.jvm.internal.k.f(db, "db");
        db.v("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        androidx.work.impl.utils.f0.c(this.f5687c, db);
        androidx.work.impl.utils.s.c(this.f5687c, db);
    }
}
