package androidx.work.impl;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends v1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f5701c = new g();

    private g() {
        super(12, 13);
    }

    @Override // v1.b
    public void a(a2.c db) {
        kotlin.jvm.internal.j.f(db, "db");
        db.v("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db.v("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
