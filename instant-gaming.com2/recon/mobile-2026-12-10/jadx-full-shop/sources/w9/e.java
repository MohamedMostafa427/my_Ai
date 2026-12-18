package w9;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public interface e extends w, ReadableByteChannel {
    void B0(long j10);

    int C(o oVar);

    long D0();

    InputStream F0();

    boolean H();

    String M(long j10);

    String X(Charset charset);

    c h();

    String k0();

    byte[] o0(long j10);

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j10);

    ByteString u(long j10);
}
