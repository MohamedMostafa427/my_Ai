package androidx.media;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f4027a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4028b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f4029c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f4030d = -1;

    AudioAttributesImplBase() {
    }

    public int a() {
        return this.f4028b;
    }

    public int b() {
        int i10 = this.f4029c;
        int iC = c();
        if (iC == 6) {
            i10 |= 4;
        } else if (iC == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    public int c() {
        int i10 = this.f4030d;
        return i10 != -1 ? i10 : AudioAttributesCompat.a(false, this.f4029c, this.f4027a);
    }

    public int d() {
        return this.f4027a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f4028b == audioAttributesImplBase.a() && this.f4029c == audioAttributesImplBase.b() && this.f4027a == audioAttributesImplBase.d() && this.f4030d == audioAttributesImplBase.f4030d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4028b), Integer.valueOf(this.f4029c), Integer.valueOf(this.f4027a), Integer.valueOf(this.f4030d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f4030d != -1) {
            sb.append(" stream=");
            sb.append(this.f4030d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.f4027a));
        sb.append(" content=");
        sb.append(this.f4028b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f4029c).toUpperCase());
        return sb.toString();
    }
}
