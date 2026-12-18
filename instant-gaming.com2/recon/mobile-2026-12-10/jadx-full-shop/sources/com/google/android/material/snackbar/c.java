package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.ConnectionResult;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f10439e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10440a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f10441b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0134c f10442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0134c f10443d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface b {
        void a(int i10);

        void b();
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class C0134c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference f10445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f10447c;

        C0134c(int i10, b bVar) {
            this.f10445a = new WeakReference(bVar);
            this.f10446b = i10;
        }

        boolean a(b bVar) {
            return bVar != null && this.f10445a.get() == bVar;
        }
    }

    private c() {
    }

    private boolean a(C0134c c0134c, int i10) {
        b bVar = (b) c0134c.f10445a.get();
        if (bVar == null) {
            return false;
        }
        this.f10441b.removeCallbacksAndMessages(c0134c);
        bVar.a(i10);
        return true;
    }

    static c c() {
        if (f10439e == null) {
            f10439e = new c();
        }
        return f10439e;
    }

    private boolean f(b bVar) {
        C0134c c0134c = this.f10442c;
        return c0134c != null && c0134c.a(bVar);
    }

    private boolean g(b bVar) {
        C0134c c0134c = this.f10443d;
        return c0134c != null && c0134c.a(bVar);
    }

    private void l(C0134c c0134c) {
        int i10 = c0134c.f10446b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            i10 = i10 == -1 ? ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED : 2750;
        }
        this.f10441b.removeCallbacksAndMessages(c0134c);
        Handler handler = this.f10441b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c0134c), i10);
    }

    private void n() {
        C0134c c0134c = this.f10443d;
        if (c0134c != null) {
            this.f10442c = c0134c;
            this.f10443d = null;
            b bVar = (b) c0134c.f10445a.get();
            if (bVar != null) {
                bVar.b();
            } else {
                this.f10442c = null;
            }
        }
    }

    public void b(b bVar, int i10) {
        synchronized (this.f10440a) {
            try {
                if (f(bVar)) {
                    a(this.f10442c, i10);
                } else if (g(bVar)) {
                    a(this.f10443d, i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(C0134c c0134c) {
        synchronized (this.f10440a) {
            try {
                if (this.f10442c == c0134c || this.f10443d == c0134c) {
                    a(c0134c, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(b bVar) {
        boolean z10;
        synchronized (this.f10440a) {
            try {
                z10 = f(bVar) || g(bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public void h(b bVar) {
        synchronized (this.f10440a) {
            try {
                if (f(bVar)) {
                    this.f10442c = null;
                    if (this.f10443d != null) {
                        n();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(b bVar) {
        synchronized (this.f10440a) {
            try {
                if (f(bVar)) {
                    l(this.f10442c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(b bVar) {
        synchronized (this.f10440a) {
            try {
                if (f(bVar)) {
                    C0134c c0134c = this.f10442c;
                    if (!c0134c.f10447c) {
                        c0134c.f10447c = true;
                        this.f10441b.removeCallbacksAndMessages(c0134c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(b bVar) {
        synchronized (this.f10440a) {
            try {
                if (f(bVar)) {
                    C0134c c0134c = this.f10442c;
                    if (c0134c.f10447c) {
                        c0134c.f10447c = false;
                        l(c0134c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(int i10, b bVar) {
        synchronized (this.f10440a) {
            try {
                if (f(bVar)) {
                    C0134c c0134c = this.f10442c;
                    c0134c.f10446b = i10;
                    this.f10441b.removeCallbacksAndMessages(c0134c);
                    l(this.f10442c);
                    return;
                }
                if (g(bVar)) {
                    this.f10443d.f10446b = i10;
                } else {
                    this.f10443d = new C0134c(i10, bVar);
                }
                C0134c c0134c2 = this.f10442c;
                if (c0134c2 == null || !a(c0134c2, 4)) {
                    this.f10442c = null;
                    n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
