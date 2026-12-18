package androidx.window.core;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class Version implements Comparable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f5282j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Version f5283k = new Version(0, 0, 0, "");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Version f5284l = new Version(0, 1, 0, "");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Version f5285m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Version f5286n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5287a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5288c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5289e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f5290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final z7.f f5291i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Version a() {
            return Version.f5284l;
        }

        public final Version b(String str) {
            if (str == null || kotlin.text.f.d0(str)) {
                return null;
            }
            Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            String strGroup = matcher.group(1);
            Integer numValueOf = strGroup == null ? null : Integer.valueOf(Integer.parseInt(strGroup));
            if (numValueOf == null) {
                return null;
            }
            int iIntValue = numValueOf.intValue();
            String strGroup2 = matcher.group(2);
            Integer numValueOf2 = strGroup2 == null ? null : Integer.valueOf(Integer.parseInt(strGroup2));
            if (numValueOf2 == null) {
                return null;
            }
            int iIntValue2 = numValueOf2.intValue();
            String strGroup3 = matcher.group(3);
            Integer numValueOf3 = strGroup3 == null ? null : Integer.valueOf(Integer.parseInt(strGroup3));
            if (numValueOf3 == null) {
                return null;
            }
            int iIntValue3 = numValueOf3.intValue();
            String description = matcher.group(4) != null ? matcher.group(4) : "";
            k.e(description, "description");
            return new Version(iIntValue, iIntValue2, iIntValue3, description, null);
        }

        private a() {
        }
    }

    static {
        Version version = new Version(1, 0, 0, "");
        f5285m = version;
        f5286n = version;
    }

    public /* synthetic */ Version(int i10, int i11, int i12, String str, kotlin.jvm.internal.f fVar) {
        this(i10, i11, i12, str);
    }

    private final BigInteger c() {
        Object value = this.f5291i.getValue();
        k.e(value, "<get-bigInteger>(...)");
        return (BigInteger) value;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(Version other) {
        k.f(other, "other");
        return c().compareTo(other.c());
    }

    public final int d() {
        return this.f5287a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Version)) {
            return false;
        }
        Version version = (Version) obj;
        return this.f5287a == version.f5287a && this.f5288c == version.f5288c && this.f5289e == version.f5289e;
    }

    public final int g() {
        return this.f5288c;
    }

    public final int h() {
        return this.f5289e;
    }

    public int hashCode() {
        return ((((527 + this.f5287a) * 31) + this.f5288c) * 31) + this.f5289e;
    }

    public String toString() {
        return this.f5287a + '.' + this.f5288c + '.' + this.f5289e + (!kotlin.text.f.d0(this.f5290h) ? k.n("-", this.f5290h) : "");
    }

    private Version(int i10, int i11, int i12, String str) {
        this.f5287a = i10;
        this.f5288c = i11;
        this.f5289e = i12;
        this.f5290h = str;
        this.f5291i = kotlin.a.b(new m8.a() { // from class: androidx.window.core.Version$bigInteger$2
            {
                super(0);
            }

            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BigInteger invoke() {
                return BigInteger.valueOf(this.this$0.d()).shiftLeft(32).or(BigInteger.valueOf(this.this$0.g())).shiftLeft(32).or(BigInteger.valueOf(this.this$0.h()));
            }
        });
    }
}
