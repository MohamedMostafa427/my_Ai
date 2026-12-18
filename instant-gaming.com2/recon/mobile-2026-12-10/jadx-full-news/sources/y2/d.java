package y2;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements y2.a.InterfaceC0272a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f18601b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        File a();
    }

    public d(a aVar, long j10) {
        this.f18600a = j10;
        this.f18601b = aVar;
    }

    @Override // y2.a.InterfaceC0272a
    public y2.a build() {
        File fileA = this.f18601b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.f18600a);
        }
        return null;
    }
}
