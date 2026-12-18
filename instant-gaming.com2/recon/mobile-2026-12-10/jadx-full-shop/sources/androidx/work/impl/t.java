package androidx.work.impl;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends v1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f5762c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context mContext, int i10, int i11) {
        super(i10, i11);
        kotlin.jvm.internal.j.f(mContext, "mContext");
        this.f5762c = mContext;
    }

    @Override // v1.b
    public void a(a2.c db) {
        kotlin.jvm.internal.j.f(db, "db");
        if (this.f17696b >= 10) {
            db.O("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
        } else {
            this.f5762c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }
}
