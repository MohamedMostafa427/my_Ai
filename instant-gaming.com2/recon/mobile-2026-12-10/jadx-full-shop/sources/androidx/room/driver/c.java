package androidx.room.driver;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements z1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2.d f4687a;

    public c(a2.d openHelper) {
        j.f(openHelper, "openHelper");
        this.f4687a = openHelper;
    }

    public final a2.d b() {
        return this.f4687a;
    }

    @Override // z1.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a a(String fileName) {
        j.f(fileName, "fileName");
        return new a(this.f4687a.T());
    }
}
