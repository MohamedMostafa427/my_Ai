package com.facebook.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.FacebookContentProvider;
import com.facebook.FacebookException;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f8204a = new o0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8205b = o0.class.getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static File f8206c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final UUID f8207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bitmap f8208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f8209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f8210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f8211e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f8212f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f8213g;

        public a(UUID callId, Bitmap bitmap, Uri uri) {
            kotlin.jvm.internal.j.f(callId, "callId");
            this.f8207a = callId;
            this.f8208b = bitmap;
            this.f8209c = uri;
            if (uri != null) {
                String scheme = uri.getScheme();
                if (kotlin.text.f.A(FirebaseAnalytics.Param.CONTENT, scheme, true)) {
                    this.f8212f = true;
                    String authority = uri.getAuthority();
                    this.f8213g = (authority == null || kotlin.text.f.L(authority, "media", false, 2, null)) ? false : true;
                } else if (kotlin.text.f.A("file", uri.getScheme(), true)) {
                    this.f8213g = true;
                } else if (!y0.g0(uri)) {
                    throw new FacebookException("Unsupported scheme for media Uri : " + scheme);
                }
            } else {
                if (bitmap == null) {
                    throw new FacebookException("Cannot share media without a bitmap or Uri set");
                }
                this.f8213g = true;
            }
            String string = this.f8213g ? UUID.randomUUID().toString() : null;
            this.f8211e = string;
            this.f8210d = !this.f8213g ? String.valueOf(uri) : FacebookContentProvider.f7230a.a(com.facebook.z.n(), callId, string);
        }

        public final String a() {
            return this.f8211e;
        }

        public final String b() {
            return this.f8210d;
        }

        public final Bitmap c() {
            return this.f8208b;
        }

        public final UUID d() {
            return this.f8207a;
        }

        public final Uri e() {
            return this.f8209c;
        }

        public final boolean f() {
            return this.f8213g;
        }

        public final boolean g() {
            return this.f8212f;
        }
    }

    private o0() {
    }

    public static final void a(Collection collection) {
        File fileG;
        if (collection == null || collection.isEmpty()) {
            return;
        }
        if (f8206c == null) {
            b();
        }
        f();
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (aVar.f() && (fileG = g(aVar.d(), aVar.a(), true)) != null) {
                    arrayList.add(fileG);
                    if (aVar.c() != null) {
                        f8204a.k(aVar.c(), fileG);
                    } else if (aVar.e() != null) {
                        f8204a.l(aVar.e(), aVar.g(), fileG);
                    }
                }
            }
        } catch (IOException e10) {
            e10.toString();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                File file = (File) obj;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
            }
            throw new FacebookException(e10);
        }
    }

    public static final void b() {
        File fileH = h();
        if (fileH != null) {
            j8.e.c(fileH);
        }
    }

    public static final void c(UUID callId) {
        kotlin.jvm.internal.j.f(callId, "callId");
        File fileI = i(callId, false);
        if (fileI != null) {
            j8.e.c(fileI);
        }
    }

    public static final a d(UUID callId, Bitmap attachmentBitmap) {
        kotlin.jvm.internal.j.f(callId, "callId");
        kotlin.jvm.internal.j.f(attachmentBitmap, "attachmentBitmap");
        return new a(callId, attachmentBitmap, null);
    }

    public static final a e(UUID callId, Uri attachmentUri) {
        kotlin.jvm.internal.j.f(callId, "callId");
        kotlin.jvm.internal.j.f(attachmentUri, "attachmentUri");
        return new a(callId, null, attachmentUri);
    }

    public static final File f() {
        File fileH = h();
        if (fileH != null) {
            fileH.mkdirs();
        }
        return fileH;
    }

    public static final File g(UUID callId, String str, boolean z10) {
        kotlin.jvm.internal.j.f(callId, "callId");
        File fileI = i(callId, z10);
        if (fileI == null) {
            return null;
        }
        try {
            return new File(fileI, URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static final synchronized File h() {
        try {
            if (f8206c == null) {
                f8206c = new File(com.facebook.z.m().getCacheDir(), "com.facebook.NativeAppCallAttachmentStore.files");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8206c;
    }

    public static final File i(UUID callId, boolean z10) {
        kotlin.jvm.internal.j.f(callId, "callId");
        if (f8206c == null) {
            return null;
        }
        File file = new File(f8206c, callId.toString());
        if (z10 && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static final File j(UUID uuid, String str) {
        if (y0.e0(str) || uuid == null) {
            throw new FileNotFoundException();
        }
        try {
            return g(uuid, str, false);
        } catch (IOException unused) {
            throw new FileNotFoundException();
        }
    }

    private final void k(Bitmap bitmap, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        } finally {
            y0.j(fileOutputStream);
        }
    }

    private final void l(Uri uri, boolean z10, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            y0.q(!z10 ? new FileInputStream(uri.getPath()) : com.facebook.z.m().getContentResolver().openInputStream(uri), fileOutputStream);
            y0.j(fileOutputStream);
        } catch (Throwable th) {
            y0.j(fileOutputStream);
            throw th;
        }
    }
}
