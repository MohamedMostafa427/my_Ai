package p6;

import b7.t;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f16620a;

    private b(InputStream inputStream) {
        this.f16620a = inputStream;
    }

    public static i b(byte[] bArr) {
        return new b(new ByteArrayInputStream(bArr));
    }

    @Override // p6.i
    public t a() throws IOException {
        try {
            return t.V(this.f16620a, com.google.crypto.tink.shaded.protobuf.n.b());
        } finally {
            this.f16620a.close();
        }
    }

    @Override // p6.i
    public com.google.crypto.tink.proto.a read() throws IOException {
        try {
            return com.google.crypto.tink.proto.a.a0(this.f16620a, com.google.crypto.tink.shaded.protobuf.n.b());
        } finally {
            this.f16620a.close();
        }
    }
}
