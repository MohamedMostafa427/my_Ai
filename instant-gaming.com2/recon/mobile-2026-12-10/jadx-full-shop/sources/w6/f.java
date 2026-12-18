package w6;

import com.google.crypto.tink.proto.KeyStatusType;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z6.b.a f17960a = new b(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17961a;

        static {
            int[] iArr = new int[KeyStatusType.values().length];
            f17961a = iArr;
            try {
                iArr[KeyStatusType.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17961a[KeyStatusType.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17961a[KeyStatusType.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        int i10 = a.f17961a[keyStatusType.ordinal()];
        if (i10 == 1) {
            return p6.h.f16623b;
        }
        if (i10 == 2) {
            return p6.h.f16624c;
        }
        if (i10 == 3) {
            return p6.h.f16625d;
        }
        throw new IllegalStateException("Unknown key status");
    }
}
