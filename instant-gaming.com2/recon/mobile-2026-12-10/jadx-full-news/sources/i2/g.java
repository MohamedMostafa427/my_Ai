package i2;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f13651c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13653b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a extends g {
        a(String str, String str2) {
            super(str, str2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b extends g {
        b(String str, String str2) {
            super(str, str2);
        }
    }

    g(String str, String str2) {
        this.f13652a = str;
        this.f13653b = str2;
        f13651c.add(this);
    }
}
