package u8;

import java.nio.charset.Charset;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17676a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f17677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f17678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f17679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f17680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f17681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f17682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile Charset f17683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile Charset f17684i;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        j.e(charsetForName, "forName(...)");
        f17677b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        j.e(charsetForName2, "forName(...)");
        f17678c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        j.e(charsetForName3, "forName(...)");
        f17679d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        j.e(charsetForName4, "forName(...)");
        f17680e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        j.e(charsetForName5, "forName(...)");
        f17681f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        j.e(charsetForName6, "forName(...)");
        f17682g = charsetForName6;
    }

    private a() {
    }

    public final Charset a() {
        Charset charset = f17684i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        j.e(charsetForName, "forName(...)");
        f17684i = charsetForName;
        return charsetForName;
    }

    public final Charset b() {
        Charset charset = f17683h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        j.e(charsetForName, "forName(...)");
        f17683h = charsetForName;
        return charsetForName;
    }
}
