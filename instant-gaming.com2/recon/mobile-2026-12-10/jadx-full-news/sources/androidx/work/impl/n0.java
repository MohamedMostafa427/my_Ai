package androidx.work.impl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends v1.b {
    public n0() {
        super(18, 19);
    }

    @Override // v1.b
    public void b(z1.b connection) throws Exception {
        kotlin.jvm.internal.k.f(connection, "connection");
        z1.a.a(connection, "ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
