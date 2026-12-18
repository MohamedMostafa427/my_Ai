package androidx.room.driver;

import java.io.IOException;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements z1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2.c f4685a;

    public a(a2.c db) {
        j.f(db, "db");
        this.f4685a = db;
    }

    public final a2.c a() {
        return this.f4685a;
    }

    @Override // z1.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d E0(String sql) {
        j.f(sql, "sql");
        return d.f4688h.a(this.f4685a, sql);
    }

    @Override // z1.b, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f4685a.close();
    }
}
