package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c implements u2.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u2.c f7009b = u2.c.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u2.c f7010c = u2.c.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x2.b f7011a;

    public c(x2.b bVar) {
        this.f7011a = bVar;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, u2.d dVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) dVar.c(f7010c);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // u2.f
    public EncodeStrategy b(u2.d dVar) {
        return EncodeStrategy.TRANSFORMED;
    }

    @Override // u2.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(w2.c cVar, File file, u2.d dVar) {
        boolean z10;
        Bitmap bitmap = (Bitmap) cVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, dVar);
        q3.b.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = p3.g.b();
            int iIntValue = ((Integer) dVar.c(f7009b)).intValue();
            OutputStream cVar2 = null;
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    cVar2 = this.f7011a != null ? new com.bumptech.glide.load.data.c(fileOutputStream, this.f7011a) : fileOutputStream;
                    bitmap.compress(compressFormatD, iIntValue, cVar2);
                    cVar2.close();
                    try {
                        cVar2.close();
                    } catch (IOException unused) {
                    }
                    z10 = true;
                } catch (IOException unused2) {
                    cVar2 = fileOutputStream;
                    if (cVar2 != null) {
                        try {
                            cVar2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    z10 = false;
                } catch (Throwable th) {
                    th = th;
                    cVar2 = fileOutputStream;
                    if (cVar2 != null) {
                        try {
                            cVar2.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Objects.toString(compressFormatD);
                p3.l.i(bitmap);
                p3.g.a(jB);
                Objects.toString(dVar.c(f7010c));
                bitmap.hasAlpha();
            }
            q3.b.e();
            return z10;
        } catch (Throwable th3) {
            q3.b.e();
            throw th3;
        }
    }
}
