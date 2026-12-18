package y2;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p3.k;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p3.h f18624a = new p3.h(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.d f18625b = q3.a.d(10, new a());

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements q3.a.d {
        a() {
        }

        @Override // q3.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b implements q3.a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f18627a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final q3.c f18628c = q3.c.a();

        b(MessageDigest messageDigest) {
            this.f18627a = messageDigest;
        }

        @Override // q3.a.f
        public q3.c b() {
            return this.f18628c;
        }
    }

    private String a(u2.b bVar) {
        b bVar2 = (b) k.e((b) this.f18625b.b());
        try {
            bVar.a(bVar2.f18627a);
            return l.y(bVar2.f18627a.digest());
        } finally {
            this.f18625b.a(bVar2);
        }
    }

    public String b(u2.b bVar) {
        String strA;
        synchronized (this.f18624a) {
            strA = (String) this.f18624a.g(bVar);
        }
        if (strA == null) {
            strA = a(bVar);
        }
        synchronized (this.f18624a) {
            this.f18624a.k(bVar, strA);
        }
        return strA;
    }
}
