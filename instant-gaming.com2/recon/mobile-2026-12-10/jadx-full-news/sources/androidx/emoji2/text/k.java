package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class k extends f.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f3433k = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b implements f.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f3434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m0.e f3435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f3436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f3437d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f3438e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f3439f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f3440g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        f.i f3441h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ContentObserver f3442i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f3443j;

        b(Context context, m0.e eVar, a aVar) {
            p0.g.h(context, "Context cannot be null");
            p0.g.h(eVar, "FontRequest cannot be null");
            this.f3434a = context.getApplicationContext();
            this.f3435b = eVar;
            this.f3436c = aVar;
        }

        private void b() {
            synchronized (this.f3437d) {
                try {
                    this.f3441h = null;
                    ContentObserver contentObserver = this.f3442i;
                    if (contentObserver != null) {
                        this.f3436c.c(this.f3434a, contentObserver);
                        this.f3442i = null;
                    }
                    Handler handler = this.f3438e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f3443j);
                    }
                    this.f3438e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f3440g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f3439f = null;
                    this.f3440g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private m0.g.b e() {
            try {
                m0.g.a aVarB = this.f3436c.b(this.f3434a, this.f3435b);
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
            synchronized (this.f3437d) {
                this.f3441h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f3437d) {
                try {
                    if (this.f3441h == null) {
                        return;
                    }
                    try {
                        m0.g.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f3437d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            l0.m.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f3436c.a(this.f3434a, bVarE);
                            ByteBuffer byteBufferE = g0.n.e(this.f3434a, null, bVarE.d());
                            if (byteBufferE == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            n nVarB = n.b(typefaceA, byteBufferE);
                            l0.m.b();
                            synchronized (this.f3437d) {
                                try {
                                    f.i iVar = this.f3441h;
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
                        synchronized (this.f3437d) {
                            try {
                                f.i iVar2 = this.f3441h;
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
            synchronized (this.f3437d) {
                try {
                    if (this.f3441h == null) {
                        return;
                    }
                    if (this.f3439f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = c.b("emojiCompat");
                        this.f3440g = threadPoolExecutorB;
                        this.f3439f = threadPoolExecutorB;
                    }
                    this.f3439f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f3444a.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f3437d) {
                this.f3439f = executor;
            }
        }
    }

    public k(Context context, m0.e eVar) {
        super(new b(context, eVar, f3433k));
    }

    public k c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
