package androidx.work.impl;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends v1.b {
    public n0() {
        super(18, 19);
    }

    @Override // v1.b
    public void b(z1.b connection) throws Exception {
        kotlin.jvm.internal.j.f(connection, "connection");
        z1.a.a(connection, "ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
