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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f3375o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f3376p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile f f3377q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f3379b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f3382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final h f3383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f3384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f3385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f3386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int[] f3387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f3388k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f3389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f3390m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final e f3391n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f3378a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f3380c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f3381d = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.i f3392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile n f3393c;

        /* JADX INFO: renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class C0039a extends i {
            C0039a() {
            }

            @Override // androidx.emoji2.text.f.i
            public void a(Throwable th) {
                a.this.f3395a.n(th);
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
                this.f3395a.f3383f.a(new C0039a());
            } catch (Throwable th) {
                this.f3395a.n(th);
            }
        }

        @Override // androidx.emoji2.text.f.b
        CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f3392b.h(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.f.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f3393c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f3395a.f3385h);
        }

        void d(n nVar) {
            if (nVar == null) {
                this.f3395a.n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f3393c = nVar;
            n nVar2 = this.f3393c;
            j jVar = this.f3395a.f3384g;
            e eVar = this.f3395a.f3391n;
            f fVar = this.f3395a;
            this.f3392b = new androidx.emoji2.text.i(nVar2, jVar, eVar, fVar.f3386i, fVar.f3387j, androidx.emoji2.text.h.a());
            this.f3395a.o();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f f3395a;

        b(f fVar) {
            this.f3395a = fVar;
        }

        abstract void a();

        abstract CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10);

        abstract void c(EditorInfo editorInfo);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f3396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j f3397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f3399d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f3400e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Set f3401f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f3402g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f3403h = -16711936;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f3404i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        e f3405j = new androidx.emoji2.text.e();

        protected c(h hVar) {
            p0.g.h(hVar, "metadataLoader cannot be null.");
            this.f3396a = hVar;
        }

        protected final h a() {
            return this.f3396a;
        }

        public c b(int i10) {
            this.f3404i = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class d implements j {
        @Override // androidx.emoji2.text.f.j
        public androidx.emoji2.text.j a(p pVar) {
            return new q(pVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface e {
        boolean a(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f3406a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Throwable f3407c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f3408e;

        g(AbstractC0040f abstractC0040f, int i10) {
            this(Arrays.asList((AbstractC0040f) p0.g.h(abstractC0040f, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f3406a.size();
            int i10 = 0;
            if (this.f3408e != 1) {
                while (i10 < size) {
                    ((AbstractC0040f) this.f3406a.get(i10)).a(this.f3407c);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((AbstractC0040f) this.f3406a.get(i10)).b();
                    i10++;
                }
            }
        }

        g(Collection collection, int i10) {
            this(collection, i10, null);
        }

        g(Collection collection, int i10, Throwable th) {
            p0.g.h(collection, "initCallbacks cannot be null");
            this.f3406a = new ArrayList(collection);
            this.f3408e = i10;
            this.f3407c = th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface h {
        void a(i iVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class i {
        public abstract void a(Throwable th);

        public abstract void b(n nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface j {
        androidx.emoji2.text.j a(p pVar);
    }

    private f(c cVar) {
        this.f3385h = cVar.f3398c;
        this.f3386i = cVar.f3399d;
        this.f3387j = cVar.f3400e;
        this.f3388k = cVar.f3402g;
        this.f3389l = cVar.f3403h;
        this.f3383f = cVar.f3396a;
        this.f3390m = cVar.f3404i;
        this.f3391n = cVar.f3405j;
        androidx.collection.b bVar = new androidx.collection.b();
        this.f3379b = bVar;
        j jVar = cVar.f3397b;
        this.f3384g = jVar == null ? new d() : jVar;
        Set set = cVar.f3401f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f3401f);
        }
        this.f3382e = new a(this);
        m();
    }

    public static f c() {
        f fVar;
        synchronized (f3375o) {
            fVar = f3377q;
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
        f fVar2 = f3377q;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f3375o) {
            try {
                fVar = f3377q;
                if (fVar == null) {
                    fVar = new f(cVar);
                    f3377q = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static boolean i() {
        return f3377q != null;
    }

    private boolean k() {
        return e() == 1;
    }

    private void m() {
        this.f3378a.writeLock().lock();
        try {
            if (this.f3390m == 0) {
                this.f3380c = 0;
            }
            this.f3378a.writeLock().unlock();
            if (e() == 0) {
                this.f3382e.a();
            }
        } catch (Throwable th) {
            this.f3378a.writeLock().unlock();
            throw th;
        }
    }

    public int d() {
        return this.f3389l;
    }

    public int e() {
        this.f3378a.readLock().lock();
        try {
            return this.f3380c;
        } finally {
            this.f3378a.readLock().unlock();
        }
    }

    public boolean j() {
        return this.f3388k;
    }

    public void l() {
        p0.g.i(this.f3390m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (k()) {
            return;
        }
        this.f3378a.writeLock().lock();
        try {
            if (this.f3380c == 0) {
                this.f3378a.writeLock().unlock();
                return;
            }
            this.f3380c = 0;
            this.f3378a.writeLock().unlock();
            this.f3382e.a();
        } catch (Throwable th) {
            this.f3378a.writeLock().unlock();
            throw th;
        }
    }

    void n(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f3378a.writeLock().lock();
        try {
            this.f3380c = 2;
            arrayList.addAll(this.f3379b);
            this.f3379b.clear();
            this.f3378a.writeLock().unlock();
            this.f3381d.post(new g(arrayList, this.f3380c, th));
        } catch (Throwable th2) {
            this.f3378a.writeLock().unlock();
            throw th2;
        }
    }

    void o() {
        ArrayList arrayList = new ArrayList();
        this.f3378a.writeLock().lock();
        try {
            this.f3380c = 1;
            arrayList.addAll(this.f3379b);
            this.f3379b.clear();
            this.f3378a.writeLock().unlock();
            this.f3381d.post(new g(arrayList, this.f3380c));
        } catch (Throwable th) {
            this.f3378a.writeLock().unlock();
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
            z10 = i13 != 2 ? this.f3385h : false;
        } else {
            z10 = true;
        }
        return this.f3382e.b(charSequence, i10, i11, i12, z10);
    }

    public void t(AbstractC0040f abstractC0040f) {
        p0.g.h(abstractC0040f, "initCallback cannot be null");
        this.f3378a.writeLock().lock();
        try {
            if (this.f3380c == 1 || this.f3380c == 2) {
                this.f3381d.post(new g(abstractC0040f, this.f3380c));
            } else {
                this.f3379b.add(abstractC0040f);
            }
        } finally {
            this.f3378a.writeLock().unlock();
        }
    }

    public void u(AbstractC0040f abstractC0040f) {
        p0.g.h(abstractC0040f, "initCallback cannot be null");
        this.f3378a.writeLock().lock();
        try {
            this.f3379b.remove(abstractC0040f);
        } finally {
            this.f3378a.writeLock().unlock();
        }
    }

    public void v(EditorInfo editorInfo) {
        if (!k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f3382e.c(editorInfo);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class AbstractC0040f {
        public void b() {
        }

        public void a(Throwable th) {
        }
    }
}
