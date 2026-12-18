package g3;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class j implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f13529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u2.e f13530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x2.b f13531c;

    public j(List list, u2.e eVar, x2.b bVar) {
        this.f13529a = list;
        this.f13530b = eVar;
        this.f13531c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // u2.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w2.c b(InputStream inputStream, int i10, int i11, u2.d dVar) {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f13530b.b(ByteBuffer.wrap(bArrE), i10, i11, dVar);
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, u2.d dVar) {
        return !((Boolean) dVar.c(i.f13528b)).booleanValue() && com.bumptech.glide.load.a.f(this.f13529a, inputStream, this.f13531c) == ImageHeaderParser.ImageType.GIF;
    }
}
