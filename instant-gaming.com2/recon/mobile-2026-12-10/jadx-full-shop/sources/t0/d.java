package t0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f17401a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f17402a;

        a(Object obj) {
            this.f17402a = (InputContentInfo) obj;
        }

        @Override // t0.d.b
        public Uri a() {
            return this.f17402a.getContentUri();
        }

        @Override // t0.d.b
        public void b() {
            this.f17402a.requestPermission();
        }

        @Override // t0.d.b
        public Uri c() {
            return this.f17402a.getLinkUri();
        }

        @Override // t0.d.b
        public Object d() {
            return this.f17402a;
        }

        @Override // t0.d.b
        public ClipDescription getDescription() {
            return this.f17402a.getDescription();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface b {
        Uri a();

        void b();

        Uri c();

        Object d();

        ClipDescription getDescription();
    }

    private d(b bVar) {
        this.f17401a = bVar;
    }

    public static d f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new d(new a(obj));
    }

    public Uri a() {
        return this.f17401a.a();
    }

    public ClipDescription b() {
        return this.f17401a.getDescription();
    }

    public Uri c() {
        return this.f17401a.c();
    }

    public void d() {
        this.f17401a.b();
    }

    public Object e() {
        return this.f17401a.d();
    }
}
