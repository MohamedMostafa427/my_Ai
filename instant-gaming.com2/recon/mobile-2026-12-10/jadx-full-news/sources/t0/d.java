package t0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f17386a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f17387a;

        a(Object obj) {
            this.f17387a = (InputContentInfo) obj;
        }

        @Override // t0.d.b
        public Uri a() {
            return this.f17387a.getContentUri();
        }

        @Override // t0.d.b
        public void b() {
            this.f17387a.requestPermission();
        }

        @Override // t0.d.b
        public Uri c() {
            return this.f17387a.getLinkUri();
        }

        @Override // t0.d.b
        public Object d() {
            return this.f17387a;
        }

        @Override // t0.d.b
        public ClipDescription getDescription() {
            return this.f17387a.getDescription();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface b {
        Uri a();

        void b();

        Uri c();

        Object d();

        ClipDescription getDescription();
    }

    private d(b bVar) {
        this.f17386a = bVar;
    }

    public static d f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new d(new a(obj));
    }

    public Uri a() {
        return this.f17386a.a();
    }

    public ClipDescription b() {
        return this.f17386a.getDescription();
    }

    public Uri c() {
        return this.f17386a.c();
    }

    public void d() {
        this.f17386a.b();
    }

    public Object e() {
        return this.f17386a.d();
    }
}
