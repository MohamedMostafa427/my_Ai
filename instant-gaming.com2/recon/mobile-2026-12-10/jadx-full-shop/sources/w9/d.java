package w9;

import java.nio.channels.WritableByteChannel;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public interface d extends u, WritableByteChannel {
    d C0(long j10);

    d S(String str);

    d a0(long j10);

    @Override // w9.u, java.io.Flushable
    void flush();

    c h();

    d t0(ByteString byteString);

    d write(byte[] bArr);

    d write(byte[] bArr, int i10, int i11);

    d writeByte(int i10);

    d writeInt(int i10);

    d writeShort(int i10);
}
