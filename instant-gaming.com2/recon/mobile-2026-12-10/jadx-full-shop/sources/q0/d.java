package q0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f16690a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f16691a;

        public a(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f16691a = new b(clipData, i10);
            } else {
                this.f16691a = new C0227d(clipData, i10);
            }
        }

        public d a() {
            return this.f16691a.build();
        }

        public a b(Bundle bundle) {
            this.f16691a.setExtras(bundle);
            return this;
        }

        public a c(int i10) {
            this.f16691a.b(i10);
            return this;
        }

        public a d(Uri uri) {
            this.f16691a.a(uri);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f16692a;

        b(ClipData clipData, int i10) {
            this.f16692a = q0.g.a(clipData, i10);
        }

        @Override // q0.d.c
        public void a(Uri uri) {
            this.f16692a.setLinkUri(uri);
        }

        @Override // q0.d.c
        public void b(int i10) {
            this.f16692a.setFlags(i10);
        }

        @Override // q0.d.c
        public d build() {
            return new d(new e(this.f16692a.build()));
        }

        @Override // q0.d.c
        public void setExtras(Bundle bundle) {
            this.f16692a.setExtras(bundle);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface c {
        void a(Uri uri);

        void b(int i10);

        d build();

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: q0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0227d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f16693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f16694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f16695c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f16696d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f16697e;

        C0227d(ClipData clipData, int i10) {
            this.f16693a = clipData;
            this.f16694b = i10;
        }

        @Override // q0.d.c
        public void a(Uri uri) {
            this.f16696d = uri;
        }

        @Override // q0.d.c
        public void b(int i10) {
            this.f16695c = i10;
        }

        @Override // q0.d.c
        public d build() {
            return new d(new g(this));
        }

        @Override // q0.d.c
        public void setExtras(Bundle bundle) {
            this.f16697e = bundle;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f16698a;

        e(ContentInfo contentInfo) {
            this.f16698a = q0.c.a(p0.g.g(contentInfo));
        }

        @Override // q0.d.f
        public ClipData a() {
            return this.f16698a.getClip();
        }

        @Override // q0.d.f
        public int b() {
            return this.f16698a.getFlags();
        }

        @Override // q0.d.f
        public ContentInfo c() {
            return this.f16698a;
        }

        @Override // q0.d.f
        public int getSource() {
            return this.f16698a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f16698a + "}";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface f {
        ClipData a();

        int b();

        ContentInfo c();

        int getSource();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f16699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f16702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f16703e;

        g(C0227d c0227d) {
            this.f16699a = (ClipData) p0.g.g(c0227d.f16693a);
            this.f16700b = p0.g.c(c0227d.f16694b, 0, 5, "source");
            this.f16701c = p0.g.f(c0227d.f16695c, 1);
            this.f16702d = c0227d.f16696d;
            this.f16703e = c0227d.f16697e;
        }

        @Override // q0.d.f
        public ClipData a() {
            return this.f16699a;
        }

        @Override // q0.d.f
        public int b() {
            return this.f16701c;
        }

        @Override // q0.d.f
        public ContentInfo c() {
            return null;
        }

        @Override // q0.d.f
        public int getSource() {
            return this.f16700b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f16699a.getDescription());
            sb.append(", source=");
            sb.append(d.e(this.f16700b));
            sb.append(", flags=");
            sb.append(d.a(this.f16701c));
            if (this.f16702d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f16702d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f16703e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    d(f fVar) {
        this.f16690a = fVar;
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
        return this.f16690a.a();
    }

    public int c() {
        return this.f16690a.b();
    }

    public int d() {
        return this.f16690a.getSource();
    }

    public ContentInfo f() {
        ContentInfo contentInfoC = this.f16690a.c();
        Objects.requireNonNull(contentInfoC);
        return q0.c.a(contentInfoC);
    }

    public String toString() {
        return this.f16690a.toString();
    }
}
