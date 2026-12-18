package a3;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0010b f122a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a implements o {

        /* JADX INFO: renamed from: a3.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class C0009a implements InterfaceC0010b {
            C0009a() {
            }

            @Override // a3.b.InterfaceC0010b
            public Class a() {
                return ByteBuffer.class;
            }

            @Override // a3.b.InterfaceC0010b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // a3.o
        public n d(r rVar) {
            return new b(new C0009a());
        }
    }

    /* JADX INFO: renamed from: a3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface InterfaceC0010b {
        Class a();

        Object b(byte[] bArr);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class d implements o {

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a implements InterfaceC0010b {
            a() {
            }

            @Override // a3.b.InterfaceC0010b
            public Class a() {
                return InputStream.class;
            }

            @Override // a3.b.InterfaceC0010b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // a3.o
        public n d(r rVar) {
            return new b(new a());
        }
    }

    public b(InterfaceC0010b interfaceC0010b) {
        this.f122a = interfaceC0010b;
    }

    @Override // a3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(byte[] bArr, int i10, int i11, u2.d dVar) {
        return new n.a(new o3.b(bArr), new c(bArr, this.f122a));
    }

    @Override // a3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(byte[] bArr) {
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f124a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final InterfaceC0010b f125c;

        c(byte[] bArr, InterfaceC0010b interfaceC0010b) {
            this.f124a = bArr;
            this.f125c = interfaceC0010b;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f125c.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, com.bumptech.glide.load.data.d.a aVar) {
            aVar.f(this.f125c.b(this.f124a));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
