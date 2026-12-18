package h3;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f13579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13580b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // h3.e
    public w2.c a(w2.c cVar, u2.d dVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) cVar.get()).compress(this.f13579a, this.f13580b, byteArrayOutputStream);
        cVar.a();
        return new d3.b(byteArrayOutputStream.toByteArray());
    }

    public a(Bitmap.CompressFormat compressFormat, int i10) {
        this.f13579a = compressFormat;
        this.f13580b = i10;
    }
}
