package w9;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
