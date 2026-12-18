package androidx.work.impl;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class t extends v1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f5767c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context mContext, int i10, int i11) {
        super(i10, i11);
        kotlin.jvm.internal.k.f(mContext, "mContext");
        this.f5767c = mContext;
    }

    @Override // v1.b
    public void a(a2.c db) {
        kotlin.jvm.internal.k.f(db, "db");
        if (this.f17681b >= 10) {
            db.O("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
        } else {
            this.f5767c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }
}
