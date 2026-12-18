package w6;

import com.google.crypto.tink.proto.KeyStatusType;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z6.b.a f17945a = new b(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17946a;

        static {
            int[] iArr = new int[KeyStatusType.values().length];
            f17946a = iArr;
            try {
                iArr[KeyStatusType.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17946a[KeyStatusType.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17946a[KeyStatusType.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b implements z6.b.a {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // z6.b.a
        public void a() {
        }

        @Override // z6.b.a
        public void b(int i10, long j10) {
        }
    }

    public static z6.c a(com.google.crypto.tink.g gVar) {
        z6.c.b bVarA = z6.c.a();
        bVarA.d(gVar.d());
        Iterator it = gVar.c().iterator();
        while (it.hasNext()) {
            for (com.google.crypto.tink.g.c cVar : (List) it.next()) {
                bVarA.a(c(cVar.h()), cVar.d(), b(cVar.e()), cVar.f().name());
            }
        }
        if (gVar.e() != null) {
            bVarA.e(gVar.e().d());
        }
        try {
            return bVarA.b();
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    private static String b(String str) {
        return !str.startsWith("type.googleapis.com/google.crypto.") ? str : str.substring(34);
    }

    private static p6.h c(KeyStatusType keyStatusType) {
        int i10 = a.f17946a[keyStatusType.ordinal()];
        if (i10 == 1) {
            return p6.h.f16607b;
        }
        if (i10 == 2) {
            return p6.h.f16608c;
        }
        if (i10 == 3) {
            return p6.h.f16609d;
        }
        throw new IllegalStateException("Unknown key status");
    }
}
