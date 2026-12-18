package androidx.media;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f4022a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4023b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f4024c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f4025d = -1;

    AudioAttributesImplBase() {
    }

    public int a() {
        return this.f4023b;
    }

    public int b() {
        int i10 = this.f4024c;
        int iC = c();
        if (iC == 6) {
            i10 |= 4;
        } else if (iC == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    public int c() {
        int i10 = this.f4025d;
        return i10 != -1 ? i10 : AudioAttributesCompat.a(false, this.f4024c, this.f4022a);
    }

    public int d() {
        return this.f4022a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f4023b == audioAttributesImplBase.a() && this.f4024c == audioAttributesImplBase.b() && this.f4022a == audioAttributesImplBase.d() && this.f4025d == audioAttributesImplBase.f4025d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4023b), Integer.valueOf(this.f4024c), Integer.valueOf(this.f4022a), Integer.valueOf(this.f4025d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f4025d != -1) {
            sb.append(" stream=");
            sb.append(this.f4025d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.f4022a));
        sb.append(" content=");
        sb.append(this.f4023b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f4024c).toUpperCase());
        return sb.toString();
    }
}
