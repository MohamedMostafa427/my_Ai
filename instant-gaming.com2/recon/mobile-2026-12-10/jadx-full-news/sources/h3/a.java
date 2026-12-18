package h3;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f13562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13563b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // h3.e
    public w2.c a(w2.c cVar, u2.d dVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) cVar.get()).compress(this.f13562a, this.f13563b, byteArrayOutputStream);
        cVar.a();
        return new d3.b(byteArrayOutputStream.toByteArray());
    }

    public a(Bitmap.CompressFormat compressFormat, int i10) {
        this.f13562a = compressFormat;
        this.f13563b = i10;
    }
}
