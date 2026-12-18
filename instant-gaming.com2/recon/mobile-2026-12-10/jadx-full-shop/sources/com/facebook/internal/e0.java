package com.facebook.internal;

import android.content.Context;
import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f8111f = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f8113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f8114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f8116e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f8117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f8118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f8119c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f8120d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f8121e;

        public a(Context context, Uri imageUri) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(imageUri, "imageUri");
            this.f8117a = context;
            this.f8118b = imageUri;
        }

        public final e0 a() {
            Context context = this.f8117a;
            Uri uri = this.f8118b;
            b bVar = this.f8119c;
            boolean z10 = this.f8120d;
            Object obj = this.f8121e;
            if (obj == null) {
                obj = new Object();
            } else if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            return new e0(context, uri, bVar, z10, obj, null);
        }

        public final a b(boolean z10) {
            this.f8120d = z10;
            return this;
        }

        public final a c(b bVar) {
            this.f8119c = bVar;
            return this;
        }

        public final a d(Object obj) {
            this.f8121e = obj;
            return this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.j.a(this.f8117a, aVar.f8117a) && kotlin.jvm.internal.j.a(this.f8118b, aVar.f8118b);
        }

        public int hashCode() {
            return (this.f8117a.hashCode() * 31) + this.f8118b.hashCode();
        }

        public String toString() {
            return "Builder(context=" + this.f8117a + ", imageUri=" + this.f8118b + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        void a(f0 f0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Uri a(String str, int i10, int i11, String str2) {
            z0.n(str, "userId");
            int iMax = Math.max(i10, 0);
            int iMax2 = Math.max(i11, 0);
            if (iMax == 0 && iMax2 == 0) {
                throw new IllegalArgumentException("Either width or height must be greater than 0");
            }
            Uri.Builder builderBuildUpon = Uri.parse(t0.h()).buildUpon();
            kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
            String str3 = String.format(Locale.US, "%s/%s/picture", Arrays.copyOf(new Object[]{com.facebook.z.z(), str}, 2));
            kotlin.jvm.internal.j.e(str3, "format(locale, format, *args)");
            Uri.Builder builderPath = builderBuildUpon.path(str3);
            if (iMax2 != 0) {
                builderPath.appendQueryParameter("height", String.valueOf(iMax2));
            }
            if (iMax != 0) {
                builderPath.appendQueryParameter("width", String.valueOf(iMax));
            }
            builderPath.appendQueryParameter("migration_overrides", "{october_2012:true}");
            if (!y0.e0(str2)) {
                builderPath.appendQueryParameter("access_token", str2);
            } else if (!y0.e0(com.facebook.z.u()) && !y0.e0(com.facebook.z.n())) {
                builderPath.appendQueryParameter("access_token", com.facebook.z.n() + '|' + com.facebook.z.u());
            }
            Uri uriBuild = builderPath.build();
            kotlin.jvm.internal.j.e(uriBuild, "builder.build()");
            return uriBuild;
        }

        private c() {
        }
    }

    public /* synthetic */ e0(Context context, Uri uri, b bVar, boolean z10, Object obj, kotlin.jvm.internal.f fVar) {
        this(context, uri, bVar, z10, obj);
    }

    public final b a() {
        return this.f8114c;
    }

    public final Object b() {
        return this.f8116e;
    }

    public final Uri c() {
        return this.f8113b;
    }

    public final boolean d() {
        return this.f8115d;
    }

    private e0(Context context, Uri uri, b bVar, boolean z10, Object obj) {
        this.f8112a = context;
        this.f8113b = uri;
        this.f8114c = bVar;
        this.f8115d = z10;
        this.f8116e = obj;
    }
}
