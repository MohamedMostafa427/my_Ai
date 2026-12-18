package b2;

import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends h implements a2.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SQLiteStatement f6101c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(SQLiteStatement delegate) {
        super(delegate);
        k.f(delegate, "delegate");
        this.f6101c = delegate;
    }

    @Override // a2.g
    public int A() {
        return this.f6101c.executeUpdateDelete();
    }

    @Override // a2.g
    public void c() {
        this.f6101c.execute();
    }
}
