package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final boolean f6744a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f6745c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentResolver f6746e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f6747h;

    l(ContentResolver contentResolver, Uri uri, boolean z10) {
        this.f6746e = contentResolver;
        this.f6745c = uri;
        this.f6744a = z10;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        Object obj = this.f6747h;
        if (obj != null) {
            try {
                c(obj);
            } catch (IOException unused) {
            }
        }
    }

    protected abstract void c(Object obj);

    @Override // com.bumptech.glide.load.data.d
    public DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, d.a aVar) {
        try {
            Object objF = f(this.f6745c, this.f6746e);
            this.f6747h = objF;
            aVar.f(objF);
        } catch (FileNotFoundException e10) {
            aVar.c(e10);
        }
    }

    protected abstract Object f(Uri uri, ContentResolver contentResolver);

    protected AssetFileDescriptor g(Uri uri) {
        return (this.f6744a && v2.c.d(uri) && v2.c.c()) ? v2.c.h(uri, this.f6746e) : this.f6746e.openAssetFileDescriptor(uri, "r");
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
