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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f2840k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f2842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f2843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f2844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f2848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2850j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
            switch (iconCompat.f2841a) {
                case -1:
                    return (Icon) iconCompat.f2842b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f2842b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.f(), iconCompat.f2845e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f2842b, iconCompat.f2845e, iconCompat.f2846f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f2842b);
                    break;
                case 5:
                    iconCreateWithBitmap = b.a((Bitmap) iconCompat.f2842b);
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
            ColorStateList colorStateList = iconCompat.f2847g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f2848h;
            if (mode != IconCompat.f2840k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b {
        static Icon a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class d {
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f2841a = -1;
        this.f2843c = null;
        this.f2844d = null;
        this.f2845e = 0;
        this.f2846f = 0;
        this.f2847g = null;
        this.f2848h = f2840k;
        this.f2849i = null;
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
        iconCompat.f2842b = bitmap;
        return iconCompat;
    }

    public static IconCompat c(Resources resources, String str, int i10) {
        p0.b.c(str);
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f2845e = i10;
        if (resources != null) {
            try {
                iconCompat.f2842b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f2842b = str;
        }
        iconCompat.f2850j = str;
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
        int i10 = this.f2841a;
        if (i10 == -1) {
            Object obj = this.f2842b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i10 == 1) {
            return (Bitmap) this.f2842b;
        }
        if (i10 == 5) {
            return a((Bitmap) this.f2842b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int e() {
        int i10 = this.f2841a;
        if (i10 == -1) {
            return a.a(this.f2842b);
        }
        if (i10 == 2) {
            return this.f2845e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String f() {
        int i10 = this.f2841a;
        if (i10 == -1) {
            return a.b(this.f2842b);
        }
        if (i10 == 2) {
            String str = this.f2850j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f2842b).split(":", -1)[0] : this.f2850j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int g() {
        int i10 = this.f2841a;
        return i10 == -1 ? a.c(this.f2842b) : i10;
    }

    public Uri h() {
        int i10 = this.f2841a;
        if (i10 == -1) {
            return a.d(this.f2842b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f2842b);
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
            return new FileInputStream(new File((String) this.f2842b));
        } catch (FileNotFoundException unused2) {
            uriH.toString();
            return null;
        }
    }

    public void j() {
        this.f2848h = PorterDuff.Mode.valueOf(this.f2849i);
        switch (this.f2841a) {
            case -1:
                Parcelable parcelable = this.f2844d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f2842b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f2844d;
                if (parcelable2 != null) {
                    this.f2842b = parcelable2;
                    return;
                }
                byte[] bArr = this.f2843c;
                this.f2842b = bArr;
                this.f2841a = 3;
                this.f2845e = 0;
                this.f2846f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f2843c, Charset.forName("UTF-16"));
                this.f2842b = str;
                if (this.f2841a == 2 && this.f2850j == null) {
                    this.f2850j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f2842b = this.f2843c;
                return;
        }
    }

    public void k(boolean z10) {
        this.f2849i = this.f2848h.name();
        switch (this.f2841a) {
            case -1:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f2844d = (Parcelable) this.f2842b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z10) {
                    this.f2844d = (Parcelable) this.f2842b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f2842b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f2843c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f2843c = ((String) this.f2842b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f2843c = (byte[]) this.f2842b;
                return;
            case 4:
            case 6:
                this.f2843c = this.f2842b.toString().getBytes(Charset.forName("UTF-16"));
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
        if (this.f2841a == -1) {
            return String.valueOf(this.f2842b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(n(this.f2841a));
        switch (this.f2841a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f2842b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f2842b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f2850j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(e())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f2845e);
                if (this.f2846f != 0) {
                    sb.append(" off=");
                    sb.append(this.f2846f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f2842b);
                break;
        }
        if (this.f2847g != null) {
            sb.append(" tint=");
            sb.append(this.f2847g);
        }
        if (this.f2848h != f2840k) {
            sb.append(" mode=");
            sb.append(this.f2848h);
        }
        sb.append(")");
        return sb.toString();
    }

    IconCompat(int i10) {
        this.f2843c = null;
        this.f2844d = null;
        this.f2845e = 0;
        this.f2846f = 0;
        this.f2847g = null;
        this.f2848h = f2840k;
        this.f2849i = null;
        this.f2841a = i10;
    }
}
