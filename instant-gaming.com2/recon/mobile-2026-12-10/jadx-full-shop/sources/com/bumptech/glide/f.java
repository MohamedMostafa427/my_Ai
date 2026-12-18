package com.bumptech.glide;

import a3.o;
import a3.s;
import a3.t;
import a3.u;
import a3.v;
import a3.w;
import a3.x;
import a3.y;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bitmap.j;
import com.bumptech.glide.load.resource.bitmap.k;
import com.bumptech.glide.load.resource.bitmap.k0;
import com.bumptech.glide.load.resource.bitmap.m0;
import com.bumptech.glide.load.resource.bitmap.n;
import com.bumptech.glide.load.resource.bitmap.n0;
import com.bumptech.glide.load.resource.bitmap.o0;
import com.bumptech.glide.load.resource.bitmap.q0;
import e3.l;
import e3.m;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class f {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements p3.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f6673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f6674c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j3.a f6675d;

        a(b bVar, List list, j3.a aVar) {
            this.f6673b = bVar;
            this.f6674c = list;
            this.f6675d = aVar;
        }

        @Override // p3.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Registry get() {
            if (this.f6672a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            e2.a.c("Glide registry");
            this.f6672a = true;
            try {
                return f.a(this.f6673b, this.f6674c, this.f6675d);
            } finally {
                this.f6672a = false;
                e2.a.f();
            }
        }
    }

    static Registry a(b bVar, List list, j3.a aVar) {
        x2.d dVarF = bVar.f();
        x2.b bVarE = bVar.e();
        Context applicationContext = bVar.i().getApplicationContext();
        e eVarF = bVar.i().f();
        Registry registry = new Registry();
        b(applicationContext, registry, dVarF, bVarE, eVarF);
        c(applicationContext, bVar, registry, list, aVar);
        return registry;
    }

    private static void b(Context context, Registry registry, x2.d dVar, x2.b bVar, e eVar) {
        u2.e hVar;
        u2.e o0Var;
        Registry registry2;
        registry.o(new DefaultImageHeaderParser());
        int i10 = Build.VERSION.SDK_INT;
        registry.o(new n());
        Resources resources = context.getResources();
        List listG = registry.g();
        g3.a aVar = new g3.a(context, listG, dVar, bVar);
        u2.e eVarM = VideoDecoder.m(dVar);
        k kVar = new k(registry.g(), resources.getDisplayMetrics(), dVar, bVar);
        if (i10 < 28 || !eVar.a(c.b.class)) {
            hVar = new com.bumptech.glide.load.resource.bitmap.h(kVar);
            o0Var = new o0(kVar, bVar);
        } else {
            o0Var = new k0();
            hVar = new j();
        }
        if (i10 >= 28) {
            registry.e("Animation", InputStream.class, Drawable.class, e3.h.f(listG, bVar));
            registry.e("Animation", ByteBuffer.class, Drawable.class, e3.h.a(listG, bVar));
        }
        l lVar = new l(context);
        com.bumptech.glide.load.resource.bitmap.c cVar = new com.bumptech.glide.load.resource.bitmap.c(bVar);
        h3.a aVar2 = new h3.a();
        h3.d dVar2 = new h3.d();
        ContentResolver contentResolver = context.getContentResolver();
        registry.c(ByteBuffer.class, new a3.c()).c(InputStream.class, new u(bVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, hVar).e("Bitmap", InputStream.class, Bitmap.class, o0Var);
        if (ParcelFileDescriptorRewinder.c()) {
            registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new m0(kVar));
        }
        registry.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.c(dVar));
        registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, eVarM).a(Bitmap.class, Bitmap.class, w.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new q0()).d(Bitmap.class, cVar).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, hVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, o0Var)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, eVarM)).d(BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.b(dVar, cVar)).e("Animation", InputStream.class, g3.c.class, new g3.j(listG, aVar, bVar)).e("Animation", ByteBuffer.class, g3.c.class, aVar).d(g3.c.class, new g3.d()).a(t2.a.class, t2.a.class, w.a.a()).e("Bitmap", t2.a.class, Bitmap.class, new g3.h(dVar)).b(Uri.class, Drawable.class, lVar).b(Uri.class, Bitmap.class, new n0(lVar, dVar)).p(new d3.a.C0158a()).a(File.class, ByteBuffer.class, new a3.d.b()).a(File.class, InputStream.class, new a3.g.e()).b(File.class, File.class, new f3.a()).a(File.class, ParcelFileDescriptor.class, new a3.g.b()).a(File.class, File.class, w.a.a()).p(new com.bumptech.glide.load.data.k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            registry2 = registry;
            registry2.p(new ParcelFileDescriptorRewinder.a());
        } else {
            registry2 = registry;
        }
        o oVarG = a3.f.g(context);
        o oVarC = a3.f.c(context);
        o oVarE = a3.f.e(context);
        Class cls = Integer.TYPE;
        registry2.a(cls, InputStream.class, oVarG).a(Integer.class, InputStream.class, oVarG).a(cls, AssetFileDescriptor.class, oVarC).a(Integer.class, AssetFileDescriptor.class, oVarC).a(cls, Drawable.class, oVarE).a(Integer.class, Drawable.class, oVarE).a(Uri.class, InputStream.class, t.f(context)).a(Uri.class, AssetFileDescriptor.class, t.e(context));
        s.c cVar2 = new s.c(resources);
        s.a aVar3 = new s.a(resources);
        s.b bVar2 = new s.b(resources);
        registry2.a(Integer.class, Uri.class, cVar2).a(cls, Uri.class, cVar2).a(Integer.class, AssetFileDescriptor.class, aVar3).a(cls, AssetFileDescriptor.class, aVar3).a(Integer.class, InputStream.class, bVar2).a(cls, InputStream.class, bVar2);
        registry2.a(String.class, InputStream.class, new a3.e.c()).a(Uri.class, InputStream.class, new a3.e.c()).a(String.class, InputStream.class, new v.c()).a(String.class, ParcelFileDescriptor.class, new v.b()).a(String.class, AssetFileDescriptor.class, new v.a()).a(Uri.class, InputStream.class, new a3.a.c(context.getAssets())).a(Uri.class, AssetFileDescriptor.class, new a3.a.b(context.getAssets())).a(Uri.class, InputStream.class, new b3.b.a(context)).a(Uri.class, InputStream.class, new b3.c.a(context));
        if (i10 >= 29) {
            registry2.a(Uri.class, InputStream.class, new b3.d.c(context));
            registry2.a(Uri.class, ParcelFileDescriptor.class, new b3.d.b(context));
        }
        boolean zA = eVar.a(c.e.class);
        registry2.a(Uri.class, InputStream.class, new x.d(contentResolver, zA)).a(Uri.class, ParcelFileDescriptor.class, new x.b(contentResolver, zA)).a(Uri.class, AssetFileDescriptor.class, new x.a(contentResolver, zA)).a(Uri.class, InputStream.class, new y.a()).a(URL.class, InputStream.class, new b3.g.a()).a(Uri.class, File.class, new a3.l.a(context)).a(a3.h.class, InputStream.class, new b3.a.C0089a()).a(byte[].class, ByteBuffer.class, new a3.b.a()).a(byte[].class, InputStream.class, new a3.b.d()).a(Uri.class, Uri.class, w.a.a()).a(Drawable.class, Drawable.class, w.a.a()).b(Drawable.class, Drawable.class, new m()).q(Bitmap.class, BitmapDrawable.class, new h3.b(resources)).q(Bitmap.class, byte[].class, aVar2).q(Drawable.class, byte[].class, new h3.c(dVar, aVar2, dVar2)).q(g3.c.class, byte[].class, dVar2);
        u2.e eVarD = VideoDecoder.d(dVar);
        registry2.b(ByteBuffer.class, Bitmap.class, eVarD);
        registry2.b(ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, eVarD));
    }

    private static void c(Context context, b bVar, Registry registry, List list, j3.a aVar) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
        if (aVar != null) {
            aVar.a(context, bVar, registry);
        }
    }

    static p3.f.b d(b bVar, List list, j3.a aVar) {
        return new a(bVar, list, aVar);
    }
}
