package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f4027a = versionedParcel.p(audioAttributesImplBase.f4027a, 1);
        audioAttributesImplBase.f4028b = versionedParcel.p(audioAttributesImplBase.f4028b, 2);
        audioAttributesImplBase.f4029c = versionedParcel.p(audioAttributesImplBase.f4029c, 3);
        audioAttributesImplBase.f4030d = versionedParcel.p(audioAttributesImplBase.f4030d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.F(audioAttributesImplBase.f4027a, 1);
        versionedParcel.F(audioAttributesImplBase.f4028b, 2);
        versionedParcel.F(audioAttributesImplBase.f4029c, 3);
        versionedParcel.F(audioAttributesImplBase.f4030d, 4);
    }
}
