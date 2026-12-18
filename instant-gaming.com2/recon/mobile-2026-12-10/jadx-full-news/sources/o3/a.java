package o3;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements u2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f15931b = new a();

    private a() {
    }

    public static a c() {
        return f15931b;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
    }
}
