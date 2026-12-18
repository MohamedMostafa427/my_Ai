package androidx.work.impl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends v1.b {
    public q0() {
        super(22, 23);
    }

    @Override // v1.b
    public void b(z1.b connection) throws Exception {
        kotlin.jvm.internal.k.f(connection, "connection");
        z1.a.a(connection, "ALTER TABLE `WorkSpec` ADD COLUMN `trace_tag` TEXT DEFAULT NULL");
    }
}
