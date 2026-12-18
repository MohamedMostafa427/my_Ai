package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final boolean f6757a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f6758c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentResolver f6759e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f6760h;

    l(ContentResolver contentResolver, Uri uri, boolean z10) {
        this.f6759e = contentResolver;
        this.f6758c = uri;
        this.f6757a = z10;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        Object obj = this.f6760h;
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
            Object objF = f(this.f6758c, this.f6759e);
            this.f6760h = objF;
            aVar.f(objF);
        } catch (FileNotFoundException e10) {
            aVar.c(e10);
        }
    }

    protected abstract Object f(Uri uri, ContentResolver contentResolver);

    protected AssetFileDescriptor g(Uri uri) {
        return (this.f6757a && v2.c.d(uri) && v2.c.c()) ? v2.c.h(uri, this.f6759e) : this.f6759e.openAssetFileDescriptor(uri, "r");
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
