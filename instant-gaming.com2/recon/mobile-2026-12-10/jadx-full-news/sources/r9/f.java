package r9;

import java.util.List;
import kotlin.jvm.internal.k;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17205a = a.f17207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f17206b = new a.C0239a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f17207a = new a();

        /* JADX INFO: renamed from: r9.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static final class C0239a implements f {
            @Override // r9.f
            public boolean a(int i10, w9.e source, int i11, boolean z10) {
                k.f(source, "source");
                source.skip(i11);
                return true;
            }

            @Override // r9.f
            public boolean b(int i10, List requestHeaders) {
                k.f(requestHeaders, "requestHeaders");
                return true;
            }

            @Override // r9.f
            public boolean c(int i10, List responseHeaders, boolean z10) {
                k.f(responseHeaders, "responseHeaders");
                return true;
            }

            @Override // r9.f
            public void d(int i10, ErrorCode errorCode) {
                k.f(errorCode, "errorCode");
            }
        }

        private a() {
        }
    }

    boolean a(int i10, w9.e eVar, int i11, boolean z10);

    boolean b(int i10, List list);

    boolean c(int i10, List list, boolean z10);

    void d(int i10, ErrorCode errorCode);
}
