package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.ConnectionResult;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f10425e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10426a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f10427b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0134c f10428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0134c f10429d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            c.this.d((C0134c) message.obj);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface b {
        void a(int i10);

        void b();
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class C0134c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference f10431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f10433c;

        C0134c(int i10, b bVar) {
            this.f10431a = new WeakReference(bVar);
            this.f10432b = i10;
        }

        boolean a(b bVar) {
            return bVar != null && this.f10431a.get() == bVar;
        }
    }

    private c() {
    }

    private boolean a(C0134c c0134c, int i10) {
        b bVar = (b) c0134c.f10431a.get();
        if (bVar == null) {
            return false;
        }
        this.f10427b.removeCallbacksAndMessages(c0134c);
        bVar.a(i10);
        return true;
    }

    static c c() {
        if (f10425e == null) {
            f10425e = new c();
        }
        return f10425e;
    }

    private boolean f(b bVar) {
        C0134c c0134c = this.f10428c;
        return c0134c != null && c0134c.a(bVar);
    }

    private boolean g(b bVar) {
        C0134c c0134c = this.f10429d;
        return c0134c != null && c0134c.a(bVar);
    }

    private void l(C0134c c0134c) {
        int i10 = c0134c.f10432b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            i10 = i10 == -1 ? ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED : 2750;
        }
        this.f10427b.removeCallbacksAndMessages(c0134c);
        Handler handler = this.f10427b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c0134c), i10);
    }

    private void n() {
        C0134c c0134c = this.f10429d;
        if (c0134c != null) {
            this.f10428c = c0134c;
            this.f10429d = null;
            b bVar = (b) c0134c.f10431a.get();
            if (bVar != null) {
                bVar.b();
            } else {
                this.f10428c = null;
            }
        }
    }

    public void b(b bVar, int i10) {
        synchronized (this.f10426a) {
            try {
                if (f(bVar)) {
                    a(this.f10428c, i10);
                } else if (g(bVar)) {
                    a(this.f10429d, i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(C0134c c0134c) {
        synchronized (this.f10426a) {
            try {
                if (this.f10428c == c0134c || this.f10429d == c0134c) {
                    a(c0134c, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(b bVar) {
        boolean z10;
        synchronized (this.f10426a) {
            try {
                z10 = f(bVar) || g(bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public void h(b bVar) {
        synchronized (this.f10426a) {
            try {
                if (f(bVar)) {
                    this.f10428c = null;
                    if (this.f10429d != null) {
                        n();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(b bVar) {
        synchronized (this.f10426a) {
            try {
                if (f(bVar)) {
                    l(this.f10428c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(b bVar) {
        synchronized (this.f10426a) {
            try {
                if (f(bVar)) {
                    C0134c c0134c = this.f10428c;
                    if (!c0134c.f10433c) {
                        c0134c.f10433c = true;
                        this.f10427b.removeCallbacksAndMessages(c0134c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(b bVar) {
        synchronized (this.f10426a) {
            try {
                if (f(bVar)) {
                    C0134c c0134c = this.f10428c;
                    if (c0134c.f10433c) {
                        c0134c.f10433c = false;
                        l(c0134c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(int i10, b bVar) {
        synchronized (this.f10426a) {
            try {
                if (f(bVar)) {
                    C0134c c0134c = this.f10428c;
                    c0134c.f10432b = i10;
                    this.f10427b.removeCallbacksAndMessages(c0134c);
                    l(this.f10428c);
                    return;
                }
                if (g(bVar)) {
                    this.f10429d.f10432b = i10;
                } else {
                    this.f10429d = new C0134c(i10, bVar);
                }
                C0134c c0134c2 = this.f10428c;
                if (c0134c2 == null || !a(c0134c2, 4)) {
                    this.f10428c = null;
                    n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
