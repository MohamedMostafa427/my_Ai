package y2;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements y2.a.InterfaceC0273a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f18617b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        File a();
    }

    public d(a aVar, long j10) {
        this.f18616a = j10;
        this.f18617b = aVar;
    }

    @Override // y2.a.InterfaceC0273a
    public y2.a build() {
        File fileA = this.f18617b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.f18616a);
        }
        return null;
    }
}
