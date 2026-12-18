package q0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f16674a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f16675a;

        public a(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f16675a = new b(clipData, i10);
            } else {
                this.f16675a = new C0226d(clipData, i10);
            }
        }

        public d a() {
            return this.f16675a.build();
        }

        public a b(Bundle bundle) {
            this.f16675a.setExtras(bundle);
            return this;
        }

        public a c(int i10) {
            this.f16675a.b(i10);
            return this;
        }

        public a d(Uri uri) {
            this.f16675a.a(uri);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f16676a;

        b(ClipData clipData, int i10) {
            this.f16676a = q0.g.a(clipData, i10);
        }

        @Override // q0.d.c
        public void a(Uri uri) {
            this.f16676a.setLinkUri(uri);
        }

        @Override // q0.d.c
        public void b(int i10) {
            this.f16676a.setFlags(i10);
        }

        @Override // q0.d.c
        public d build() {
            return new d(new e(this.f16676a.build()));
        }

        @Override // q0.d.c
        public void setExtras(Bundle bundle) {
            this.f16676a.setExtras(bundle);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface c {
        void a(Uri uri);

        void b(int i10);

        d build();

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: q0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class C0226d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f16677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f16678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f16679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f16680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f16681e;

        C0226d(ClipData clipData, int i10) {
            this.f16677a = clipData;
            this.f16678b = i10;
        }

        @Override // q0.d.c
        public void a(Uri uri) {
            this.f16680d = uri;
        }

        @Override // q0.d.c
        public void b(int i10) {
            this.f16679c = i10;
        }

        @Override // q0.d.c
        public d build() {
            return new d(new g(this));
        }

        @Override // q0.d.c
        public void setExtras(Bundle bundle) {
            this.f16681e = bundle;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f16682a;

        e(ContentInfo contentInfo) {
            this.f16682a = q0.c.a(p0.g.g(contentInfo));
        }

        @Override // q0.d.f
        public ClipData a() {
            return this.f16682a.getClip();
        }

        @Override // q0.d.f
        public int b() {
            return this.f16682a.getFlags();
        }

        @Override // q0.d.f
        public ContentInfo c() {
            return this.f16682a;
        }

        @Override // q0.d.f
        public int getSource() {
            return this.f16682a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f16682a + "}";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface f {
        ClipData a();

        int b();

        ContentInfo c();

        int getSource();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f16683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16685c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f16686d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f16687e;

        g(C0226d c0226d) {
            this.f16683a = (ClipData) p0.g.g(c0226d.f16677a);
            this.f16684b = p0.g.c(c0226d.f16678b, 0, 5, "source");
            this.f16685c = p0.g.f(c0226d.f16679c, 1);
            this.f16686d = c0226d.f16680d;
            this.f16687e = c0226d.f16681e;
        }

        @Override // q0.d.f
        public ClipData a() {
            return this.f16683a;
        }

        @Override // q0.d.f
        public int b() {
            return this.f16685c;
        }

        @Override // q0.d.f
        public ContentInfo c() {
            return null;
        }

        @Override // q0.d.f
        public int getSource() {
            return this.f16684b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f16683a.getDescription());
            sb.append(", source=");
            sb.append(d.e(this.f16684b));
            sb.append(", flags=");
            sb.append(d.a(this.f16685c));
            if (this.f16686d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f16686d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f16687e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    d(f fVar) {
        this.f16674a = fVar;
    }

    static String a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    static String e(int i10) {
        if (i10 == 0) {
            return "SOURCE_APP";
        }
        if (i10 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i10 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i10 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i10 != 4) {
            return i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    public static d g(ContentInfo contentInfo) {
        return new d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f16674a.a();
    }

    public int c() {
        return this.f16674a.b();
    }

    public int d() {
        return this.f16674a.getSource();
    }

    public ContentInfo f() {
        ContentInfo contentInfoC = this.f16674a.c();
        Objects.requireNonNull(contentInfoC);
        return q0.c.a(contentInfoC);
    }

    public String toString() {
        return this.f16674a.toString();
    }
}
