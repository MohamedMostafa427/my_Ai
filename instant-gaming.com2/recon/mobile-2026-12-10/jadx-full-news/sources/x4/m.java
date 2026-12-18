package x4;

import com.google.firebase.encoders.proto.ProtobufEncoder;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ProtobufEncoder f18247a = ProtobufEncoder.builder().configureWith(a.f18171a).build();

    public static byte[] a(Object obj) {
        return f18247a.encode(obj);
    }
}
