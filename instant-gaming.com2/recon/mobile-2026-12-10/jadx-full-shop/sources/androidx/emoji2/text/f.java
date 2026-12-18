package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f3370o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f3371p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile f f3372q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f3374b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f3377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final h f3378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f3379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f3380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f3381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int[] f3382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f3383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f3384l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f3385m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final e f3386n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f3373a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f3375c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f3376d = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.i f3387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile n f3388c;

        /* JADX INFO: renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class C0039a extends i {
            C0039a() {
            }

            @Override // androidx.emoji2.text.f.i
            public void a(Throwable th) {
                a.this.f3390a.n(th);
            }

            @Override // androidx.emoji2.text.f.i
            public void b(n nVar) {
                a.this.d(nVar);
            }
        }

        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.emoji2.text.f.b
        void a() {
            try {
                this.f3390a.f3378f.a(new C0039a());
            } catch (Throwable th) {
                this.f3390a.n(th);
            }
        }

        @Override // androidx.emoji2.text.f.b
        CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f3387b.h(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.f.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f3388c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f3390a.f3380h);
        }

        void d(n nVar) {
            if (nVar == null) {
                this.f3390a.n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f3388c = nVar;
            n nVar2 = this.f3388c;
            j jVar = this.f3390a.f3379g;
            e eVar = this.f3390a.f3386n;
            f fVar = this.f3390a;
            this.f3387b = new androidx.emoji2.text.i(nVar2, jVar, eVar, fVar.f3381i, fVar.f3382j, androidx.emoji2.text.h.a());
            this.f3390a.o();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f f3390a;

        b(f fVar) {
            this.f3390a = fVar;
        }

        abstract void a();

        abstract CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10);

        abstract void c(EditorInfo editorInfo);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f3391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j f3392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3393c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f3394d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f3395e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Set f3396f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f3397g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f3398h = -16711936;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f3399i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        e f3400j = new androidx.emoji2.text.e();

        protected c(h hVar) {
            p0.g.h(hVar, "metadataLoader cannot be null.");
            this.f3391a = hVar;
        }

        protected final h a() {
            return this.f3391a;
        }

        public c b(int i10) {
            this.f3399i = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class d implements j {
        @Override // androidx.emoji2.text.f.j
        public androidx.emoji2.text.j a(p pVar) {
            return new q(pVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface e {
        boolean a(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f3401a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Throwable f3402c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f3403e;

        g(AbstractC0040f abstractC0040f, int i10) {
            this(Arrays.asList((AbstractC0040f) p0.g.h(abstractC0040f, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f3401a.size();
            int i10 = 0;
            if (this.f3403e != 1) {
                while (i10 < size) {
                    ((AbstractC0040f) this.f3401a.get(i10)).a(this.f3402c);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((AbstractC0040f) this.f3401a.get(i10)).b();
                    i10++;
                }
            }
        }

        g(Collection collection, int i10) {
            this(collection, i10, null);
        }

        g(Collection collection, int i10, Throwable th) {
            p0.g.h(collection, "initCallbacks cannot be null");
            this.f3401a = new ArrayList(collection);
            this.f3403e = i10;
            this.f3402c = th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface h {
        void a(i iVar);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class i {
        public abstract void a(Throwable th);

        public abstract void b(n nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface j {
        androidx.emoji2.text.j a(p pVar);
    }

    private f(c cVar) {
        this.f3380h = cVar.f3393c;
        this.f3381i = cVar.f3394d;
        this.f3382j = cVar.f3395e;
        this.f3383k = cVar.f3397g;
        this.f3384l = cVar.f3398h;
        this.f3378f = cVar.f3391a;
        this.f3385m = cVar.f3399i;
        this.f3386n = cVar.f3400j;
        androidx.collection.b bVar = new androidx.collection.b();
        this.f3374b = bVar;
        j jVar = cVar.f3392b;
        this.f3379g = jVar == null ? new d() : jVar;
        Set set = cVar.f3396f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f3396f);
        }
        this.f3377e = new a(this);
        m();
    }

    public static f c() {
        f fVar;
        synchronized (f3370o) {
            fVar = f3372q;
            p0.g.i(fVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return fVar;
    }

    public static boolean f(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        return androidx.emoji2.text.i.b(inputConnection, editable, i10, i11, z10);
    }

    public static boolean g(Editable editable, int i10, KeyEvent keyEvent) {
        return androidx.emoji2.text.i.c(editable, i10, keyEvent);
    }

    public static f h(c cVar) {
        f fVar;
        f fVar2 = f3372q;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f3370o) {
            try {
                fVar = f3372q;
                if (fVar == null) {
                    fVar = new f(cVar);
                    f3372q = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static boolean i() {
        return f3372q != null;
    }

    private boolean k() {
        return e() == 1;
    }

    private void m() {
        this.f3373a.writeLock().lock();
        try {
            if (this.f3385m == 0) {
                this.f3375c = 0;
            }
            this.f3373a.writeLock().unlock();
            if (e() == 0) {
                this.f3377e.a();
            }
        } catch (Throwable th) {
            this.f3373a.writeLock().unlock();
            throw th;
        }
    }

    public int d() {
        return this.f3384l;
    }

    public int e() {
        this.f3373a.readLock().lock();
        try {
            return this.f3375c;
        } finally {
            this.f3373a.readLock().unlock();
        }
    }

    public boolean j() {
        return this.f3383k;
    }

    public void l() {
        p0.g.i(this.f3385m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (k()) {
            return;
        }
        this.f3373a.writeLock().lock();
        try {
            if (this.f3375c == 0) {
                this.f3373a.writeLock().unlock();
                return;
            }
            this.f3375c = 0;
            this.f3373a.writeLock().unlock();
            this.f3377e.a();
        } catch (Throwable th) {
            this.f3373a.writeLock().unlock();
            throw th;
        }
    }

    void n(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f3373a.writeLock().lock();
        try {
            this.f3375c = 2;
            arrayList.addAll(this.f3374b);
            this.f3374b.clear();
            this.f3373a.writeLock().unlock();
            this.f3376d.post(new g(arrayList, this.f3375c, th));
        } catch (Throwable th2) {
            this.f3373a.writeLock().unlock();
            throw th2;
        }
    }

    void o() {
        ArrayList arrayList = new ArrayList();
        this.f3373a.writeLock().lock();
        try {
            this.f3375c = 1;
            arrayList.addAll(this.f3374b);
            this.f3374b.clear();
            this.f3373a.writeLock().unlock();
            this.f3376d.post(new g(arrayList, this.f3375c));
        } catch (Throwable th) {
            this.f3373a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence p(CharSequence charSequence) {
        return q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence q(CharSequence charSequence, int i10, int i11) {
        return r(charSequence, i10, i11, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    public CharSequence r(CharSequence charSequence, int i10, int i11, int i12) {
        return s(charSequence, i10, i11, i12, 0);
    }

    public CharSequence s(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        p0.g.i(k(), "Not initialized yet");
        p0.g.e(i10, "start cannot be negative");
        p0.g.e(i11, "end cannot be negative");
        p0.g.e(i12, "maxEmojiCount cannot be negative");
        p0.g.b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        p0.g.b(i10 <= charSequence.length(), "start should be < than charSequence length");
        p0.g.b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f3380h : false;
        } else {
            z10 = true;
        }
        return this.f3377e.b(charSequence, i10, i11, i12, z10);
    }

    public void t(AbstractC0040f abstractC0040f) {
        p0.g.h(abstractC0040f, "initCallback cannot be null");
        this.f3373a.writeLock().lock();
        try {
            if (this.f3375c == 1 || this.f3375c == 2) {
                this.f3376d.post(new g(abstractC0040f, this.f3375c));
            } else {
                this.f3374b.add(abstractC0040f);
            }
        } finally {
            this.f3373a.writeLock().unlock();
        }
    }

    public void u(AbstractC0040f abstractC0040f) {
        p0.g.h(abstractC0040f, "initCallback cannot be null");
        this.f3373a.writeLock().lock();
        try {
            this.f3374b.remove(abstractC0040f);
        } finally {
            this.f3373a.writeLock().unlock();
        }
    }

    public void v(EditorInfo editorInfo) {
        if (!k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f3377e.c(editorInfo);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class AbstractC0040f {
        public void b() {
        }

        public void a(Throwable th) {
        }
    }
}
