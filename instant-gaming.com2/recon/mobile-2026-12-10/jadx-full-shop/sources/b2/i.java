package b2;

import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends h implements a2.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SQLiteStatement f6096c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(SQLiteStatement delegate) {
        super(delegate);
        j.f(delegate, "delegate");
        this.f6096c = delegate;
    }

    @Override // a2.g
    public int A() {
        return this.f6096c.executeUpdateDelete();
    }

    @Override // a2.g
    public void c() {
        this.f6096c.execute();
    }
}
