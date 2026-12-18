package u8;

import java.nio.charset.Charset;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17661a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f17662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f17663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f17664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f17665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f17666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f17667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile Charset f17668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile Charset f17669i;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        k.e(charsetForName, "forName(...)");
        f17662b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        k.e(charsetForName2, "forName(...)");
        f17663c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        k.e(charsetForName3, "forName(...)");
        f17664d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        k.e(charsetForName4, "forName(...)");
        f17665e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        k.e(charsetForName5, "forName(...)");
        f17666f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        k.e(charsetForName6, "forName(...)");
        f17667g = charsetForName6;
    }

    private a() {
    }

    public final Charset a() {
        Charset charset = f17669i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        k.e(charsetForName, "forName(...)");
        f17669i = charsetForName;
        return charsetForName;
    }

    public final Charset b() {
        Charset charset = f17668h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        k.e(charsetForName, "forName(...)");
        f17668h = charsetForName;
        return charsetForName;
    }
}
