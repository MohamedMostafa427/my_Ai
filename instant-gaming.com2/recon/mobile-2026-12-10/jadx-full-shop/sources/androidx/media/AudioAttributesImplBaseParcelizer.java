package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f4022a = versionedParcel.p(audioAttributesImplBase.f4022a, 1);
        audioAttributesImplBase.f4023b = versionedParcel.p(audioAttributesImplBase.f4023b, 2);
        audioAttributesImplBase.f4024c = versionedParcel.p(audioAttributesImplBase.f4024c, 3);
        audioAttributesImplBase.f4025d = versionedParcel.p(audioAttributesImplBase.f4025d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.F(audioAttributesImplBase.f4022a, 1);
        versionedParcel.F(audioAttributesImplBase.f4023b, 2);
        versionedParcel.F(audioAttributesImplBase.f4024c, 3);
        versionedParcel.F(audioAttributesImplBase.f4025d, 4);
    }
}
