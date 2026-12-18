package x4;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v4.c f18260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f18261b;

    public h(v4.c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f18260a = cVar;
        this.f18261b = bArr;
    }

    public byte[] a() {
        return this.f18261b;
    }

    public v4.c b() {
        return this.f18260a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f18260a.equals(hVar.f18260a)) {
            return Arrays.equals(this.f18261b, hVar.f18261b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f18260a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f18261b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f18260a + ", bytes=[...]}";
    }
}
