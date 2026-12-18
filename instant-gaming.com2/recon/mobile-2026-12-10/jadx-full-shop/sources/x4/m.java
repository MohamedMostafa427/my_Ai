package x4;

import com.google.firebase.encoders.proto.ProtobufEncoder;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ProtobufEncoder f18263a = ProtobufEncoder.builder().configureWith(a.f18187a).build();

    public static byte[] a(Object obj) {
        return f18263a.encode(obj);
    }
}
