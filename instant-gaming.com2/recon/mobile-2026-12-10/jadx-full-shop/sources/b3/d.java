package b3;

import a3.n;
import a3.o;
import a3.r;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f6105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f6106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f6107d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static abstract class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f6108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f6109b;

        a(Context context, Class cls) {
            this.f6108a = context;
            this.f6109b = cls;
        }

        @Override // a3.o
        public final n d(r rVar) {
            return new d(this.f6108a, rVar.d(File.class, this.f6109b), rVar.d(Uri.class, this.f6109b), this.f6109b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b extends a {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c extends a {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: b3.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0090d implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String[] f6110o = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f6111a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n f6112c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final n f6113e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Uri f6114h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f6115i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f6116j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final u2.d f6117k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Class f6118l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private volatile boolean f6119m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private volatile com.bumptech.glide.load.data.d f6120n;

        C0090d(Context context, n nVar, n nVar2, Uri uri, int i10, int i11, u2.d dVar, Class cls) {
            this.f6111a = context.getApplicationContext();
            this.f6112c = nVar;
            this.f6113e = nVar2;
            this.f6114h = uri;
            this.f6115i = i10;
            this.f6116j = i11;
            this.f6117k = dVar;
            this.f6118l = cls;
        }

        private n.a c() {
            if (Environment.isExternalStorageLegacy()) {
                return this.f6112c.b(h(this.f6114h), this.f6115i, this.f6116j, this.f6117k);
            }
            if (v2.c.a(this.f6114h)) {
                return this.f6113e.b(this.f6114h, this.f6115i, this.f6116j, this.f6117k);
            }
            return this.f6113e.b(g() ? MediaStore.setRequireOriginal(this.f6114h) : this.f6114h, this.f6115i, this.f6116j, this.f6117k);
        }

        private com.bumptech.glide.load.data.d f() {
            n.a aVarC = c();
            if (aVarC != null) {
                return aVarC.f179c;
            }
            return null;
        }

        private boolean g() {
            return this.f6111a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        private File h(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f6111a.getContentResolver().query(uri, f6110o, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 == 0) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f6118l;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d dVar = this.f6120n;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f6119m = true;
            com.bumptech.glide.load.data.d dVar = this.f6120n;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, com.bumptech.glide.load.data.d.a aVar) {
            try {
                com.bumptech.glide.load.data.d dVarF = f();
                if (dVarF == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f6114h));
                    return;
                }
                this.f6120n = dVarF;
                if (this.f6119m) {
                    cancel();
                } else {
                    dVarF.e(priority, aVar);
                }
            } catch (FileNotFoundException e10) {
                aVar.c(e10);
            }
        }
    }

    d(Context context, n nVar, n nVar2, Class cls) {
        this.f6104a = context.getApplicationContext();
        this.f6105b = nVar;
        this.f6106c = nVar2;
        this.f6107d = cls;
    }

    @Override // a3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, u2.d dVar) {
        return new n.a(new o3.b(uri), new C0090d(this.f6104a, this.f6105b, this.f6106c, uri, i10, i11, dVar, this.f6107d));
    }

    @Override // a3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && v2.c.d(uri);
    }
}
