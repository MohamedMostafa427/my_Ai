package w2;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17909a = new C0262a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f17910b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17911c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f17912d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f17913e = new e();

    /* JADX INFO: renamed from: w2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0262a extends a {
        C0262a() {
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
