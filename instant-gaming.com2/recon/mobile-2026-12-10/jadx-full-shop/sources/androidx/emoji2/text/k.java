package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class k extends f.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f3428k = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {
        public Typeface a(Context context, m0.g.b bVar) {
            return m0.g.a(context, null, new m0.g.b[]{bVar});
        }

        public m0.g.a b(Context context, m0.e eVar) {
            return m0.g.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b implements f.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f3429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m0.e f3430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f3431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f3432d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f3433e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f3434f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f3435g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        f.i f3436h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ContentObserver f3437i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f3438j;

        b(Context context, m0.e eVar, a aVar) {
            p0.g.h(context, "Context cannot be null");
            p0.g.h(eVar, "FontRequest cannot be null");
            this.f3429a = context.getApplicationContext();
            this.f3430b = eVar;
            this.f3431c = aVar;
        }

        private void b() {
            synchronized (this.f3432d) {
                try {
                    this.f3436h = null;
                    ContentObserver contentObserver = this.f3437i;
                    if (contentObserver != null) {
                        this.f3431c.c(this.f3429a, contentObserver);
                        this.f3437i = null;
                    }
                    Handler handler = this.f3433e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f3438j);
                    }
                    this.f3433e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f3435g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f3434f = null;
                    this.f3435g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private m0.g.b e() {
            try {
                m0.g.a aVarB = this.f3431c.b(this.f3429a, this.f3430b);
                if (aVarB.e() == 0) {
                    m0.g.b[] bVarArrC = aVarB.c();
                    if (bVarArrC == null || bVarArrC.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrC[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.e() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @Override // androidx.emoji2.text.f.h
        public void a(f.i iVar) {
            p0.g.h(iVar, "LoaderCallback cannot be null");
            synchronized (this.f3432d) {
                this.f3436h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f3432d) {
                try {
                    if (this.f3436h == null) {
                        return;
                    }
                    try {
                        m0.g.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f3432d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            l0.m.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f3431c.a(this.f3429a, bVarE);
                            ByteBuffer byteBufferE = g0.n.e(this.f3429a, null, bVarE.d());
                            if (byteBufferE == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            n nVarB = n.b(typefaceA, byteBufferE);
                            l0.m.b();
                            synchronized (this.f3432d) {
                                try {
                                    f.i iVar = this.f3436h;
                                    if (iVar != null) {
                                        iVar.b(nVarB);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            b();
                        } catch (Throwable th2) {
                            l0.m.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f3432d) {
                            try {
                                f.i iVar2 = this.f3436h;
                                if (iVar2 != null) {
                                    iVar2.a(th3);
                                }
                                b();
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }

        void d() {
            synchronized (this.f3432d) {
                try {
                    if (this.f3436h == null) {
                        return;
                    }
                    if (this.f3434f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = c.b("emojiCompat");
                        this.f3435g = threadPoolExecutorB;
                        this.f3434f = threadPoolExecutorB;
                    }
                    this.f3434f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f3439a.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f3432d) {
                this.f3434f = executor;
            }
        }
    }

    public k(Context context, m0.e eVar) {
        super(new b(context, eVar, f3428k));
    }

    public k c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
