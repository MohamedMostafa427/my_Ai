package v2;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f17704f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f17705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f17706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x2.b f17707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ContentResolver f17708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f17709e;

    f(List list, e eVar, x2.b bVar, ContentResolver contentResolver) {
        this(list, f17704f, eVar, bVar, contentResolver);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0038  */
    private String b(Uri uri) throws Throwable {
        Cursor cursorA;
        Cursor cursor = null;
        try {
            cursorA = this.f17706b.a(uri);
            if (cursorA != null) {
                try {
                    try {
                        if (cursorA.moveToFirst()) {
                            String string = cursorA.getString(0);
                            cursorA.close();
                            return string;
                        }
                    } catch (SecurityException unused) {
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            Objects.toString(uri);
                        }
                        if (cursorA != null) {
                            cursorA.close();
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorA;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorA != null) {
                cursorA.close();
            }
            return null;
        } catch (SecurityException unused2) {
            cursorA = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    private boolean c(File file) {
        return this.f17705a.a(file) && 0 < this.f17705a.c(file);
    }

    int a(Uri uri) {
        InputStream inputStreamOpenInputStream = null;
        try {
            inputStreamOpenInputStream = this.f17708d.openInputStream(uri);
            return com.bumptech.glide.load.a.b(this.f17709e, inputStreamOpenInputStream, this.f17707c);
        } catch (IOException | NullPointerException unused) {
            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                Objects.toString(uri);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                return -1;
            } catch (IOException unused2) {
                return -1;
            }
        } finally {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused3) {
                }
            }
        }
    }

    public InputStream d(Uri uri) throws Throwable {
        String strB = b(uri);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        File fileB = this.f17705a.b(strB);
        if (!c(fileB)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileB);
        try {
            return this.f17708d.openInputStream(uriFromFile);
        } catch (NullPointerException e10) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e10));
        }
    }

    f(List list, a aVar, e eVar, x2.b bVar, ContentResolver contentResolver) {
        this.f17705a = aVar;
        this.f17706b = eVar;
        this.f17707c = bVar;
        this.f17708d = contentResolver;
        this.f17709e = list;
    }
}
