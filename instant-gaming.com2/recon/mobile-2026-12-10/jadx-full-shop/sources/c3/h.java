package c3;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.i0;
import com.bumptech.glide.load.resource.bitmap.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0 f6379a = i0.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DecodeFormat f6382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DownsampleStrategy f6383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f6384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final PreferredColorSpace f6385g;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements ImageDecoder$OnPartialImageListener {
        a() {
        }

        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public h(int i10, int i11, u2.d dVar) {
        this.f6380b = i10;
        this.f6381c = i11;
        this.f6382d = (DecodeFormat) dVar.c(k.f7036f);
        this.f6383e = (DownsampleStrategy) dVar.c(DownsampleStrategy.f6983h);
        u2.c cVar = k.f7040j;
        this.f6384f = dVar.c(cVar) != null && ((Boolean) dVar.c(cVar)).booleanValue();
        this.f6385g = (PreferredColorSpace) dVar.c(k.f7037g);
    }

    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f6379a.f(this.f6380b, this.f6381c, this.f6384f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f6382d == DecodeFormat.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f6380b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f6381c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.f6383e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(fB * size.getHeight());
        if (Log.isLoggable("ImageDecoder", 2)) {
            size.getWidth();
            size.getHeight();
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        PreferredColorSpace preferredColorSpace = this.f6385g;
        if (preferredColorSpace != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
