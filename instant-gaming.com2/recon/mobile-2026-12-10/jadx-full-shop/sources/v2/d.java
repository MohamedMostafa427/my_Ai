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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d implements com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f17697a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f17698c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InputStream f17699e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f17700b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f17701a;

        a(ContentResolver contentResolver) {
            this.f17701a = contentResolver;
        }

        @Override // v2.e
        public Cursor a(Uri uri) {
            return this.f17701a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f17700b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f17702b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f17703a;

        b(ContentResolver contentResolver) {
            this.f17703a = contentResolver;
        }

        @Override // v2.e
        public Cursor a(Uri uri) {
            return this.f17703a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f17702b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    d(Uri uri, f fVar) {
        this.f17697a = uri;
        this.f17698c = fVar;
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
        InputStream inputStreamD = this.f17698c.d(this.f17697a);
        int iA = inputStreamD != null ? this.f17698c.a(this.f17697a) : -1;
        return iA != -1 ? new g(inputStreamD, iA) : inputStreamD;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.f17699e;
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
            this.f17699e = inputStreamH;
            aVar.f(inputStreamH);
        } catch (FileNotFoundException e10) {
            aVar.c(e10);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
