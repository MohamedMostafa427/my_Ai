package com.facebook;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Pair;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class FacebookContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7230a = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7231c = FacebookContentProvider.class.getName();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a(String str, UUID callId, String str2) {
            kotlin.jvm.internal.j.f(callId, "callId");
            kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
            String str3 = String.format("%s%s/%s/%s", Arrays.copyOf(new Object[]{"content://com.facebook.app.FacebookContentProvider", str, callId.toString(), str2}, 4));
            kotlin.jvm.internal.j.e(str3, "format(format, *args)");
            return str3;
        }

        private a() {
        }
    }

    private final Pair a(Uri uri) {
        try {
            String path = uri.getPath();
            if (path == null) {
                throw new IllegalStateException("Required value was null.");
            }
            kotlin.jvm.internal.j.e(path, "checkNotNull(uri.path)");
            String strSubstring = path.substring(1);
            kotlin.jvm.internal.j.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            String[] strArr = (String[]) kotlin.text.f.B0(strSubstring, new String[]{"/"}, false, 0, 6, null).toArray(new String[0]);
            String str = strArr[0];
            String str2 = strArr[1];
            if ("..".contentEquals(str) || "..".contentEquals(str2)) {
                throw new Exception();
            }
            return new Pair(UUID.fromString(str), str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        kotlin.jvm.internal.j.f(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        kotlin.jvm.internal.j.f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        kotlin.jvm.internal.j.f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        kotlin.jvm.internal.j.f(uri, "uri");
        kotlin.jvm.internal.j.f(mode, "mode");
        Pair pairA = a(uri);
        if (pairA == null) {
            throw new FileNotFoundException();
        }
        try {
            File fileJ = com.facebook.internal.o0.j((UUID) pairA.first, (String) pairA.second);
            if (fileJ != null) {
                return ParcelFileDescriptor.open(fileJ, 268435456);
            }
            throw new FileNotFoundException();
        } catch (FileNotFoundException e10) {
            e10.toString();
            throw e10;
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        kotlin.jvm.internal.j.f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        kotlin.jvm.internal.j.f(uri, "uri");
        return 0;
    }
}
