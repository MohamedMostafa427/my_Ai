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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0 f8187a = new n0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8188b = n0.class.getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static File f8189c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final UUID f8190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bitmap f8191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f8192c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f8193d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f8194e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f8195f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f8196g;

        public a(UUID callId, Bitmap bitmap, Uri uri) {
            kotlin.jvm.internal.k.f(callId, "callId");
            this.f8190a = callId;
            this.f8191b = bitmap;
            this.f8192c = uri;
            if (uri != null) {
                String scheme = uri.getScheme();
                if (kotlin.text.f.A(FirebaseAnalytics.Param.CONTENT, scheme, true)) {
                    this.f8195f = true;
                    String authority = uri.getAuthority();
                    this.f8196g = (authority == null || kotlin.text.f.L(authority, "media", false, 2, null)) ? false : true;
                } else if (kotlin.text.f.A("file", uri.getScheme(), true)) {
                    this.f8196g = true;
                } else if (!w0.g0(uri)) {
                    throw new FacebookException("Unsupported scheme for media Uri : " + scheme);
                }
            } else {
                if (bitmap == null) {
                    throw new FacebookException("Cannot share media without a bitmap or Uri set");
                }
                this.f8196g = true;
            }
            String string = this.f8196g ? UUID.randomUUID().toString() : null;
            this.f8194e = string;
            this.f8193d = !this.f8196g ? String.valueOf(uri) : FacebookContentProvider.f7217a.a(com.facebook.z.n(), callId, string);
        }

        public final String a() {
            return this.f8194e;
        }

        public final String b() {
            return this.f8193d;
        }

        public final Bitmap c() {
            return this.f8191b;
        }

        public final UUID d() {
            return this.f8190a;
        }

        public final Uri e() {
            return this.f8192c;
        }

        public final boolean f() {
            return this.f8196g;
        }

        public final boolean g() {
            return this.f8195f;
        }
    }

    private n0() {
    }

    public static final void a(Collection collection) {
        File fileG;
        if (collection == null || collection.isEmpty()) {
            return;
        }
        if (f8189c == null) {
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
                        f8187a.k(aVar.c(), fileG);
                    } else if (aVar.e() != null) {
                        f8187a.l(aVar.e(), aVar.g(), fileG);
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
        kotlin.jvm.internal.k.f(callId, "callId");
        File fileI = i(callId, false);
        if (fileI != null) {
            j8.e.c(fileI);
        }
    }

    public static final a d(UUID callId, Bitmap attachmentBitmap) {
        kotlin.jvm.internal.k.f(callId, "callId");
        kotlin.jvm.internal.k.f(attachmentBitmap, "attachmentBitmap");
        return new a(callId, attachmentBitmap, null);
    }

    public static final a e(UUID callId, Uri attachmentUri) {
        kotlin.jvm.internal.k.f(callId, "callId");
        kotlin.jvm.internal.k.f(attachmentUri, "attachmentUri");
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
        kotlin.jvm.internal.k.f(callId, "callId");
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
            if (f8189c == null) {
                f8189c = new File(com.facebook.z.m().getCacheDir(), "com.facebook.NativeAppCallAttachmentStore.files");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8189c;
    }

    public static final File i(UUID callId, boolean z10) {
        kotlin.jvm.internal.k.f(callId, "callId");
        if (f8189c == null) {
            return null;
        }
        File file = new File(f8189c, callId.toString());
        if (z10 && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static final File j(UUID uuid, String str) {
        if (w0.e0(str) || uuid == null) {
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
            w0.j(fileOutputStream);
        }
    }

    private final void l(Uri uri, boolean z10, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            w0.q(!z10 ? new FileInputStream(uri.getPath()) : com.facebook.z.m().getContentResolver().openInputStream(uri), fileOutputStream);
            w0.j(fileOutputStream);
        } catch (Throwable th) {
            w0.j(fileOutputStream);
            throw th;
        }
    }
}
