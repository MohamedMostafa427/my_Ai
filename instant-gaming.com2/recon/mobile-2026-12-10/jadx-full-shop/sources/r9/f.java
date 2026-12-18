package r9;

import java.util.List;
import kotlin.jvm.internal.j;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public interface f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17221a = a.f17223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f17222b = new a.C0240a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f17223a = new a();

        /* JADX INFO: renamed from: r9.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private static final class C0240a implements f {
            @Override // r9.f
            public boolean a(int i10, w9.e source, int i11, boolean z10) {
                j.f(source, "source");
                source.skip(i11);
                return true;
            }

            @Override // r9.f
            public boolean b(int i10, List requestHeaders) {
                j.f(requestHeaders, "requestHeaders");
                return true;
            }

            @Override // r9.f
            public boolean c(int i10, List responseHeaders, boolean z10) {
                j.f(responseHeaders, "responseHeaders");
                return true;
            }

            @Override // r9.f
            public void d(int i10, ErrorCode errorCode) {
                j.f(errorCode, "errorCode");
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
