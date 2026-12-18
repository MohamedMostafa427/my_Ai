package i3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile r f13754d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f13755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f13756b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13757c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements p3.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f13758a;

        a(Context context) {
            this.f13758a = context;
        }

        @Override // p3.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f13758a.getSystemService("connectivity");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements i3.b.a {
        b() {
        }

        @Override // i3.b.a
        public void a(boolean z10) {
            ArrayList arrayList;
            p3.l.b();
            synchronized (r.this) {
                arrayList = new ArrayList(r.this.f13756b);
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface c {
        boolean a();

        void unregister();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f13761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i3.b.a f13762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p3.f.b f13763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f13764d = new a();

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: i3.r$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
            class RunnableC0180a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f13766a;

                RunnableC0180a(boolean z10) {
                    this.f13766a = z10;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.f13766a);
                }
            }

            a() {
            }

            private void b(boolean z10) {
                p3.l.w(new RunnableC0180a(z10));
            }

            void a(boolean z10) {
                p3.l.b();
                d dVar = d.this;
                boolean z11 = dVar.f13761a;
                dVar.f13761a = z10;
                if (z11 != z10) {
                    dVar.f13762b.a(z10);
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
            this.f13763c = bVar;
            this.f13762b = aVar;
        }

        @Override // i3.r.c
        public boolean a() {
            this.f13761a = ((ConnectivityManager) this.f13763c.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) this.f13763c.get()).registerDefaultNetworkCallback(this.f13764d);
                return true;
            } catch (RuntimeException unused) {
                return false;
            }
        }

        @Override // i3.r.c
        public void unregister() {
            ((ConnectivityManager) this.f13763c.get()).unregisterNetworkCallback(this.f13764d);
        }
    }

    private r(Context context) {
        this.f13755a = new d(p3.f.a(new a(context)), new b());
    }

    static r a(Context context) {
        if (f13754d == null) {
            synchronized (r.class) {
                try {
                    if (f13754d == null) {
                        f13754d = new r(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f13754d;
    }

    private void b() {
        if (this.f13757c || this.f13756b.isEmpty()) {
            return;
        }
        this.f13757c = this.f13755a.a();
    }

    private void c() {
        if (this.f13757c && this.f13756b.isEmpty()) {
            this.f13755a.unregister();
            this.f13757c = false;
        }
    }

    synchronized void d(i3.b.a aVar) {
        this.f13756b.add(aVar);
        b();
    }

    synchronized void e(i3.b.a aVar) {
        this.f13756b.remove(aVar);
        c();
    }
}
