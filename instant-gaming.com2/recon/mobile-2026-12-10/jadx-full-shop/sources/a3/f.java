package a3;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f135b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements o, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f136a;

        a(Context context) {
            this.f136a = context;
        }

        @Override // a3.f.e
        public Class a() {
            return AssetFileDescriptor.class;
        }

        @Override // a3.o
        public n d(r rVar) {
            return new f(this.f136a, this);
        }

        @Override // a3.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // a3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor c(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResourceFd(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c implements o, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f138a;

        c(Context context) {
            this.f138a = context;
        }

        @Override // a3.f.e
        public Class a() {
            return InputStream.class;
        }

        @Override // a3.o
        public n d(r rVar) {
            return new f(this.f138a, this);
        }

        @Override // a3.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // a3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public InputStream c(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResource(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface e {
        Class a();

        void b(Object obj);

        Object c(Resources.Theme theme, Resources resources, int i10);
    }

    f(Context context, e eVar) {
        this.f134a = context.getApplicationContext();
        this.f135b = eVar;
    }

    public static o c(Context context) {
        return new a(context);
    }

    public static o e(Context context) {
        return new b(context);
    }

    public static o g(Context context) {
        return new c(context);
    }

    @Override // a3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public n.a b(Integer num, int i10, int i11, u2.d dVar) {
        Resources.Theme theme = (Resources.Theme) dVar.c(e3.l.f13094b);
        return new n.a(new o3.b(num), new d(theme, theme != null ? theme.getResources() : this.f134a.getResources(), this.f135b, num.intValue()));
    }

    @Override // a3.n
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(Integer num) {
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources.Theme f139a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Resources f140c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final e f141e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f142h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Object f143i;

        d(Resources.Theme theme, Resources resources, e eVar, int i10) {
            this.f139a = theme;
            this.f140c = resources;
            this.f141e = eVar;
            this.f142h = i10;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f141e.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            Object obj = this.f143i;
            if (obj != null) {
                try {
                    this.f141e.b(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, com.bumptech.glide.load.data.d.a aVar) {
            try {
                Object objC = this.f141e.c(this.f139a, this.f140c, this.f142h);
                this.f143i = objC;
                aVar.f(objC);
            } catch (Resources.NotFoundException e10) {
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements o, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f137a;

        b(Context context) {
            this.f137a = context;
        }

        @Override // a3.f.e
        public Class a() {
            return Drawable.class;
        }

        @Override // a3.o
        public n d(r rVar) {
            return new f(this.f137a, this);
        }

        @Override // a3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Drawable c(Resources.Theme theme, Resources resources, int i10) {
            return e3.i.a(this.f137a, i10, theme);
        }

        @Override // a3.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(Drawable drawable) {
        }
    }
}
