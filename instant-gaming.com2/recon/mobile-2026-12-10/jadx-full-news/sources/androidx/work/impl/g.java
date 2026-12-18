package androidx.work.impl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends v1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f5706c = new g();

    private g() {
        super(12, 13);
    }

    @Override // v1.b
    public void a(a2.c db) {
        kotlin.jvm.internal.k.f(db, "db");
        db.v("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db.v("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
