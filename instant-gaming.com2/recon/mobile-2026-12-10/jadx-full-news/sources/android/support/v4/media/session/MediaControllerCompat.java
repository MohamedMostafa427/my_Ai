package android.support.v4.media.session;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.view.KeyEvent;
import androidx.core.app.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class MediaControllerCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaSessionCompat.Token f367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet f368c = new HashSet();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class MediaControllerImplApi21 implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Object f369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f370b = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f371c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private HashMap f372d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final MediaSessionCompat.Token f373e;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class ExtraBinderRequestResultReceiver extends ResultReceiver {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private WeakReference f374a;

            ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.f374a = new WeakReference(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            protected void onReceiveResult(int i10, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = (MediaControllerImplApi21) this.f374a.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi21.f370b) {
                    mediaControllerImplApi21.f373e.e(android.support.v4.media.session.b.a.q0(g.a(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                    mediaControllerImplApi21.f373e.f(bundle.getBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE"));
                    mediaControllerImplApi21.b();
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class a extends a.BinderC0016a {
            a(a aVar) {
                super(aVar);
            }

            @Override // android.support.v4.media.session.a
            public void F(CharSequence charSequence) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public void H() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public void I(MediaMetadataCompat mediaMetadataCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public void o(Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public void o0(ParcelableVolumeInfo parcelableVolumeInfo) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public void p(List list) {
                throw new AssertionError();
            }
        }

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) throws RemoteException {
            this.f373e = token;
            Object objB = android.support.v4.media.session.c.b(context, token.d());
            this.f369a = objB;
            if (objB == null) {
                throw new RemoteException();
            }
            if (token.c() == null) {
                c();
            }
        }

        private void c() {
            d("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public boolean a(KeyEvent keyEvent) {
            return android.support.v4.media.session.c.a(this.f369a, keyEvent);
        }

        void b() {
            if (this.f373e.c() == null) {
                return;
            }
            Iterator it = this.f371c.iterator();
            if (!it.hasNext()) {
                this.f371c.clear();
                return;
            }
            android.support.v4.media.a.a(it.next());
            this.f372d.put(null, new a(null));
            throw null;
        }

        public void d(String str, Bundle bundle, ResultReceiver resultReceiver) {
            android.support.v4.media.session.c.c(this.f369a, str, bundle, resultReceiver);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface b {
        boolean a(KeyEvent keyEvent);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c extends MediaControllerImplApi21 {
        public c(Context context, MediaSessionCompat.Token token) {
            super(context, token);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class d extends c {
        public d(Context context, MediaSessionCompat.Token token) {
            super(context, token);
        }
    }

    public MediaControllerCompat(Context context, MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
        this.f367b = token;
        this.f366a = new d(context, token);
    }

    public boolean a(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.f366a.a(keyEvent);
        }
        throw new IllegalArgumentException("KeyEvent may not be null");
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class BinderC0016a extends android.support.v4.media.session.a.AbstractBinderC0017a {

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private final WeakReference f375h;

            BinderC0016a(a aVar) {
                this.f375h = new WeakReference(aVar);
            }

            @Override // android.support.v4.media.session.a
            public void K(int i10) {
                android.support.v4.media.a.a(this.f375h.get());
            }

            @Override // android.support.v4.media.session.a
            public void P(int i10) {
                android.support.v4.media.a.a(this.f375h.get());
            }

            @Override // android.support.v4.media.session.a
            public void k0(PlaybackStateCompat playbackStateCompat) {
                android.support.v4.media.a.a(this.f375h.get());
            }

            @Override // android.support.v4.media.session.a
            public void n() {
                android.support.v4.media.a.a(this.f375h.get());
            }

            @Override // android.support.v4.media.session.a
            public void onEvent(String str, Bundle bundle) {
                android.support.v4.media.a.a(this.f375h.get());
            }

            @Override // android.support.v4.media.session.a
            public void x(boolean z10) {
                android.support.v4.media.a.a(this.f375h.get());
            }

            @Override // android.support.v4.media.session.a
            public void D(boolean z10) {
            }
        }
    }
}
