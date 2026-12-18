package v2;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d implements com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f17682a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f17683c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InputStream f17684e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f17685b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f17686a;

        a(ContentResolver contentResolver) {
            this.f17686a = contentResolver;
        }

        @Override // v2.e
        public Cursor a(Uri uri) {
            return this.f17686a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f17685b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f17687b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f17688a;

        b(ContentResolver contentResolver) {
            this.f17688a = contentResolver;
        }

        @Override // v2.e
        public Cursor a(Uri uri) {
            return this.f17688a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f17687b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    d(Uri uri, f fVar) {
        this.f17682a = uri;
        this.f17683c = fVar;
    }

    private static d c(Context context, Uri uri, e eVar) {
        return new d(uri, new f(com.bumptech.glide.b.c(context).j().g(), eVar, com.bumptech.glide.b.c(context).e(), context.getContentResolver()));
    }

    public static d f(Context context, Uri uri) {
        return c(context, uri, new a(context.getContentResolver()));
    }

    public static d g(Context context, Uri uri) {
        return c(context, uri, new b(context.getContentResolver()));
    }

    private InputStream h() throws Throwable {
        InputStream inputStreamD = this.f17683c.d(this.f17682a);
        int iA = inputStreamD != null ? this.f17683c.a(this.f17682a) : -1;
        return iA != -1 ? new g(inputStreamD, iA) : inputStreamD;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.f17684e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(Priority priority, com.bumptech.glide.load.data.d.a aVar) throws Throwable {
        try {
            InputStream inputStreamH = h();
            this.f17684e = inputStreamH;
            aVar.f(inputStreamH);
        } catch (FileNotFoundException e10) {
            aVar.c(e10);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
