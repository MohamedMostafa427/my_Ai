package w2;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17924a = new C0263a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f17925b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17926c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f17927d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f17928e = new e();

    /* JADX INFO: renamed from: w2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class C0263a extends a {
        C0263a() {
        }

        @Override // w2.a
        public boolean a() {
            return true;
        }

        @Override // w2.a
        public boolean b() {
            return true;
        }

        @Override // w2.a
        public boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // w2.a
        public boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends a {
        b() {
        }

        @Override // w2.a
        public boolean a() {
            return false;
        }

        @Override // w2.a
        public boolean b() {
            return false;
        }

        @Override // w2.a
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // w2.a
        public boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c extends a {
        c() {
        }

        @Override // w2.a
        public boolean a() {
            return true;
        }

        @Override // w2.a
        public boolean b() {
            return false;
        }

        @Override // w2.a
        public boolean c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // w2.a
        public boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class d extends a {
        d() {
        }

        @Override // w2.a
        public boolean a() {
            return false;
        }

        @Override // w2.a
        public boolean b() {
            return true;
        }

        @Override // w2.a
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // w2.a
        public boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class e extends a {
        e() {
        }

        @Override // w2.a
        public boolean a() {
            return true;
        }

        @Override // w2.a
        public boolean b() {
            return true;
        }

        @Override // w2.a
        public boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // w2.a
        public boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z10 && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource dataSource);

    public abstract boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy);
}
