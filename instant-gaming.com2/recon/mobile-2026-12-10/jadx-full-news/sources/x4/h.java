package x4;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v4.c f18244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f18245b;

    public h(v4.c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f18244a = cVar;
        this.f18245b = bArr;
    }

    public byte[] a() {
        return this.f18245b;
    }

    public v4.c b() {
        return this.f18244a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f18244a.equals(hVar.f18244a)) {
            return Arrays.equals(this.f18245b, hVar.f18245b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f18244a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f18245b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f18244a + ", bytes=[...]}";
    }
}
