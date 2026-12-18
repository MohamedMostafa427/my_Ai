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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f6110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f6111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f6112d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static abstract class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f6113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f6114b;

        a(Context context, Class cls) {
            this.f6113a = context;
            this.f6114b = cls;
        }

        @Override // a3.o
        public final n d(r rVar) {
            return new d(this.f6113a, rVar.d(File.class, this.f6114b), rVar.d(Uri.class, this.f6114b), this.f6114b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b extends a {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c extends a {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: b3.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class C0090d implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String[] f6115o = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f6116a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n f6117c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final n f6118e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Uri f6119h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f6120i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f6121j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final u2.d f6122k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Class f6123l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private volatile boolean f6124m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private volatile com.bumptech.glide.load.data.d f6125n;

        C0090d(Context context, n nVar, n nVar2, Uri uri, int i10, int i11, u2.d dVar, Class cls) {
            this.f6116a = context.getApplicationContext();
            this.f6117c = nVar;
            this.f6118e = nVar2;
            this.f6119h = uri;
            this.f6120i = i10;
            this.f6121j = i11;
            this.f6122k = dVar;
            this.f6123l = cls;
        }

        private n.a c() {
            if (Environment.isExternalStorageLegacy()) {
                return this.f6117c.b(h(this.f6119h), this.f6120i, this.f6121j, this.f6122k);
            }
            if (v2.c.a(this.f6119h)) {
                return this.f6118e.b(this.f6119h, this.f6120i, this.f6121j, this.f6122k);
            }
            return this.f6118e.b(g() ? MediaStore.setRequireOriginal(this.f6119h) : this.f6119h, this.f6120i, this.f6121j, this.f6122k);
        }

        private com.bumptech.glide.load.data.d f() {
            n.a aVarC = c();
            if (aVarC != null) {
                return aVarC.f183c;
            }
            return null;
        }

        private boolean g() {
            return this.f6116a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        private File h(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f6116a.getContentResolver().query(uri, f6115o, null, null, null);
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
            return this.f6123l;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d dVar = this.f6125n;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f6124m = true;
            com.bumptech.glide.load.data.d dVar = this.f6125n;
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
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f6119h));
                    return;
                }
                this.f6125n = dVarF;
                if (this.f6124m) {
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
        this.f6109a = context.getApplicationContext();
        this.f6110b = nVar;
        this.f6111c = nVar2;
        this.f6112d = cls;
    }

    @Override // a3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, u2.d dVar) {
        return new n.a(new o3.b(uri), new C0090d(this.f6109a, this.f6110b, this.f6111c, uri, i10, i11, dVar, this.f6112d));
    }

    @Override // a3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && v2.c.d(uri);
    }
}
