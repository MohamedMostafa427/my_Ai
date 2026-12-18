package p6;

import b7.t;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f16604a;

    private b(InputStream inputStream) {
        this.f16604a = inputStream;
    }

    public static i b(byte[] bArr) {
        return new b(new ByteArrayInputStream(bArr));
    }

    @Override // p6.i
    public t a() throws IOException {
        try {
            return t.V(this.f16604a, com.google.crypto.tink.shaded.protobuf.n.b());
        } finally {
            this.f16604a.close();
        }
    }

    @Override // p6.i
    public com.google.crypto.tink.proto.a read() throws IOException {
        try {
            return com.google.crypto.tink.proto.a.a0(this.f16604a, com.google.crypto.tink.shaded.protobuf.n.b());
        } finally {
            this.f16604a.close();
        }
    }
}
