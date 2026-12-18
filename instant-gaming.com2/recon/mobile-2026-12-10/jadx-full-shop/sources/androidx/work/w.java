package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.c f6010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b.C0085b f6011b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class b {

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f6012a;

            public a(Throwable th) {
                this.f6012a = th;
            }

            public String toString() {
                return "FAILURE (" + this.f6012a.getMessage() + ")";
            }
        }

        /* JADX INFO: renamed from: androidx.work.w$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0085b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0085b() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }

    static {
        f6010a = new b.c();
        f6011b = new b.C0085b();
    }

    ListenableFuture getResult();
}
