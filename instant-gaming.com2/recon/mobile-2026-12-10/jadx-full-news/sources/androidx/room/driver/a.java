package androidx.room.driver;

import java.io.IOException;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements z1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2.c f4690a;

    public a(a2.c db) {
        k.f(db, "db");
        this.f4690a = db;
    }

    public final a2.c a() {
        return this.f4690a;
    }

    @Override // z1.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d E0(String sql) {
        k.f(sql, "sql");
        return d.f4693h.a(this.f4690a, sql);
    }

    @Override // z1.b, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f4690a.close();
    }
}
