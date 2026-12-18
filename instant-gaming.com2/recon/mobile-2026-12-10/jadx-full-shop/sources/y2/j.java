package y2;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p3.k;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p3.h f18640a = new p3.h(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.d f18641b = q3.a.d(10, new a());

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements q3.a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f18643a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final q3.c f18644c = q3.c.a();

        b(MessageDigest messageDigest) {
            this.f18643a = messageDigest;
        }

        @Override // q3.a.f
        public q3.c b() {
            return this.f18644c;
        }
    }

    private String a(u2.b bVar) {
        b bVar2 = (b) k.e((b) this.f18641b.b());
        try {
            bVar.a(bVar2.f18643a);
            return l.y(bVar2.f18643a.digest());
        } finally {
            this.f18641b.a(bVar2);
        }
    }

    public String b(u2.b bVar) {
        String strA;
        synchronized (this.f18640a) {
            strA = (String) this.f18640a.g(bVar);
        }
        if (strA == null) {
            strA = a(bVar);
        }
        synchronized (this.f18640a) {
            this.f18640a.k(bVar, strA);
        }
        return strA;
    }
}
