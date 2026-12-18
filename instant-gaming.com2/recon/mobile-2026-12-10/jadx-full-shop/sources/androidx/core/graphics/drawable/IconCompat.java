package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f2835k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f2837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f2838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f2839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f2843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2845j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {
        static int a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return 0;
            }
        }

        static String b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        static int c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException unused) {
                Objects.toString(obj);
                return -1;
            } catch (NoSuchMethodException unused2) {
                Objects.toString(obj);
                return -1;
            } catch (InvocationTargetException unused3) {
                Objects.toString(obj);
                return -1;
            }
        }

        static Uri d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        static Icon e(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f2836a) {
                case -1:
                    return (Icon) iconCompat.f2837b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f2837b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.f(), iconCompat.f2840e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f2837b, iconCompat.f2840e, iconCompat.f2841f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f2837b);
                    break;
                case 5:
                    iconCreateWithBitmap = b.a((Bitmap) iconCompat.f2837b);
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = d.a(iconCompat.h());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.h());
                        }
                        InputStream inputStreamI = iconCompat.i(context);
                        if (inputStreamI == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.h());
                        }
                        iconCreateWithBitmap = b.a(BitmapFactory.decodeStream(inputStreamI));
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f2842g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f2843h;
            if (mode != IconCompat.f2835k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b {
        static Icon a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class c {
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class d {
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f2836a = -1;
        this.f2838c = null;
        this.f2839d = null;
        this.f2840e = 0;
        this.f2841f = 0;
        this.f2842g = null;
        this.f2843h = f2835k;
        this.f2844i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z10) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f10 = iMin;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat b(Bitmap bitmap) {
        p0.b.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f2837b = bitmap;
        return iconCompat;
    }

    public static IconCompat c(Resources resources, String str, int i10) {
        p0.b.c(str);
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f2840e = i10;
        if (resources != null) {
            try {
                iconCompat.f2837b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f2837b = str;
        }
        iconCompat.f2845j = str;
        return iconCompat;
    }

    private static String n(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public Bitmap d() {
        int i10 = this.f2836a;
        if (i10 == -1) {
            Object obj = this.f2837b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i10 == 1) {
            return (Bitmap) this.f2837b;
        }
        if (i10 == 5) {
            return a((Bitmap) this.f2837b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int e() {
        int i10 = this.f2836a;
        if (i10 == -1) {
            return a.a(this.f2837b);
        }
        if (i10 == 2) {
            return this.f2840e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String f() {
        int i10 = this.f2836a;
        if (i10 == -1) {
            return a.b(this.f2837b);
        }
        if (i10 == 2) {
            String str = this.f2845j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f2837b).split(":", -1)[0] : this.f2845j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int g() {
        int i10 = this.f2836a;
        return i10 == -1 ? a.c(this.f2837b) : i10;
    }

    public Uri h() {
        int i10 = this.f2836a;
        if (i10 == -1) {
            return a.d(this.f2837b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f2837b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public InputStream i(Context context) {
        Uri uriH = h();
        String scheme = uriH.getScheme();
        if (FirebaseAnalytics.Param.CONTENT.equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriH);
            } catch (Exception unused) {
                uriH.toString();
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f2837b));
        } catch (FileNotFoundException unused2) {
            uriH.toString();
            return null;
        }
    }

    public void j() {
        this.f2843h = PorterDuff.Mode.valueOf(this.f2844i);
        switch (this.f2836a) {
            case -1:
                Parcelable parcelable = this.f2839d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f2837b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f2839d;
                if (parcelable2 != null) {
                    this.f2837b = parcelable2;
                    return;
                }
                byte[] bArr = this.f2838c;
                this.f2837b = bArr;
                this.f2836a = 3;
                this.f2840e = 0;
                this.f2841f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f2838c, Charset.forName("UTF-16"));
                this.f2837b = str;
                if (this.f2836a == 2 && this.f2845j == null) {
                    this.f2845j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f2837b = this.f2838c;
                return;
        }
    }

    public void k(boolean z10) {
        this.f2844i = this.f2843h.name();
        switch (this.f2836a) {
            case -1:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f2839d = (Parcelable) this.f2837b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z10) {
                    this.f2839d = (Parcelable) this.f2837b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f2837b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f2838c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f2838c = ((String) this.f2837b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f2838c = (byte[]) this.f2837b;
                return;
            case 4:
            case 6:
                this.f2838c = this.f2837b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Icon l() {
        return m(null);
    }

    public Icon m(Context context) {
        return a.e(this, context);
    }

    public String toString() {
        if (this.f2836a == -1) {
            return String.valueOf(this.f2837b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(n(this.f2836a));
        switch (this.f2836a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f2837b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f2837b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f2845j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(e())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f2840e);
                if (this.f2841f != 0) {
                    sb.append(" off=");
                    sb.append(this.f2841f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f2837b);
                break;
        }
        if (this.f2842g != null) {
            sb.append(" tint=");
            sb.append(this.f2842g);
        }
        if (this.f2843h != f2835k) {
            sb.append(" mode=");
            sb.append(this.f2843h);
        }
        sb.append(")");
        return sb.toString();
    }

    IconCompat(int i10) {
        this.f2838c = null;
        this.f2839d = null;
        this.f2840e = 0;
        this.f2841f = 0;
        this.f2842g = null;
        this.f2843h = f2835k;
        this.f2844i = null;
        this.f2836a = i10;
    }
}
