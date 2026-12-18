package i3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile r f13737d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f13738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f13739b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13740c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements p3.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f13741a;

        a(Context context) {
            this.f13741a = context;
        }

        @Override // p3.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f13741a.getSystemService("connectivity");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements i3.b.a {
        b() {
        }

        @Override // i3.b.a
        public void a(boolean z10) {
            ArrayList arrayList;
            p3.l.b();
            synchronized (r.this) {
                arrayList = new ArrayList(r.this.f13739b);
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((i3.b.a) obj).a(z10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface c {
        boolean a();

        void unregister();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f13744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i3.b.a f13745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p3.f.b f13746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f13747d = new a();

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: i3.r$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            class RunnableC0179a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f13749a;

                RunnableC0179a(boolean z10) {
                    this.f13749a = z10;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.f13749a);
                }
            }

            a() {
            }

            private void b(boolean z10) {
                p3.l.w(new RunnableC0179a(z10));
            }

            void a(boolean z10) {
                p3.l.b();
                d dVar = d.this;
                boolean z11 = dVar.f13744a;
                dVar.f13744a = z10;
                if (z11 != z10) {
                    dVar.f13745b.a(z10);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                b(false);
            }
        }

        d(p3.f.b bVar, i3.b.a aVar) {
            this.f13746c = bVar;
            this.f13745b = aVar;
        }

        @Override // i3.r.c
        public boolean a() {
            this.f13744a = ((ConnectivityManager) this.f13746c.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) this.f13746c.get()).registerDefaultNetworkCallback(this.f13747d);
                return true;
            } catch (RuntimeException unused) {
                return false;
            }
        }

        @Override // i3.r.c
        public void unregister() {
            ((ConnectivityManager) this.f13746c.get()).unregisterNetworkCallback(this.f13747d);
        }
    }

    private r(Context context) {
        this.f13738a = new d(p3.f.a(new a(context)), new b());
    }

    static r a(Context context) {
        if (f13737d == null) {
            synchronized (r.class) {
                try {
                    if (f13737d == null) {
                        f13737d = new r(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f13737d;
    }

    private void b() {
        if (this.f13740c || this.f13739b.isEmpty()) {
            return;
        }
        this.f13740c = this.f13738a.a();
    }

    private void c() {
        if (this.f13740c && this.f13739b.isEmpty()) {
            this.f13738a.unregister();
            this.f13740c = false;
        }
    }

    synchronized void d(i3.b.a aVar) {
        this.f13739b.add(aVar);
        b();
    }

    synchronized void e(i3.b.a aVar) {
        this.f13739b.remove(aVar);
        c();
    }
}
