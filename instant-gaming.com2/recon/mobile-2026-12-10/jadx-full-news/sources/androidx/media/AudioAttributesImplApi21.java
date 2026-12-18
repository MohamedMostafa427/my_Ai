package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AudioAttributes f4025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4026b = -1;

    AudioAttributesImplApi21() {
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f4025a.equals(((AudioAttributesImplApi21) obj).f4025a);
        }
        return false;
    }

    public int hashCode() {
        return this.f4025a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f4025a;
    }
}
