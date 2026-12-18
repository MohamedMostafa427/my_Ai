package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class MediaBrowserCompat {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final boolean f321b = Log.isLoggable("MediaBrowserCompat", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f322a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class ItemReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        protected void a(int i10, Bundle bundle) {
            MediaSessionCompat.a(bundle);
            if (i10 != 0 || bundle == null || !bundle.containsKey("media_item")) {
                throw null;
            }
            Parcelable parcelable = bundle.getParcelable("media_item");
            if (parcelable != null && !(parcelable instanceof MediaItem)) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f323a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final MediaDescriptionCompat f324c;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public MediaItem[] newArray(int i10) {
                return new MediaItem[i10];
            }
        }

        MediaItem(Parcel parcel) {
            this.f323a = parcel.readInt();
            this.f324c = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaItem{mFlags=" + this.f323a + ", mDescription=" + this.f324c + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f323a);
            this.f324c.writeToParcel(parcel, i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class SearchResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        protected void a(int i10, Bundle bundle) {
            Parcelable[] parcelableArray;
            MediaSessionCompat.a(bundle);
            if (i10 != 0 || bundle == null || !bundle.containsKey("search_results") || (parcelableArray = bundle.getParcelableArray("search_results")) == null) {
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((MediaItem) parcelable);
            }
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference f326b;

        a(g gVar) {
            this.f325a = new WeakReference(gVar);
        }

        void a(Messenger messenger) {
            this.f326b = new WeakReference(messenger);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference weakReference = this.f326b;
            if (weakReference == null || weakReference.get() == null || this.f325a.get() == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.a(data);
            g gVar = (g) this.f325a.get();
            Messenger messenger = (Messenger) this.f326b.get();
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.a(bundle);
                    gVar.e(messenger, data.getString("data_media_item_id"), (MediaSessionCompat.Token) data.getParcelable("data_media_session_token"), bundle);
                } else {
                    if (i10 == 2) {
                        gVar.h(messenger);
                        return;
                    }
                    if (i10 != 3) {
                        message.toString();
                        return;
                    }
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.a(bundle2);
                    Bundle bundle3 = data.getBundle("data_notify_children_changed_options");
                    MediaSessionCompat.a(bundle3);
                    gVar.f(messenger, data.getString("data_media_item_id"), data.getParcelableArrayList("data_media_item_list"), bundle2, bundle3);
                }
            } catch (BadParcelableException unused) {
                if (message.what == 1) {
                    gVar.h(messenger);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f327a = android.support.v4.media.b.c(new C0014b());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f328b;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        interface a {
            void a();

            void b();

            void c();
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private class C0014b implements android.support.v4.media.b.a {
            C0014b() {
            }

            @Override // android.support.v4.media.b.a
            public void a() {
                a aVar = b.this.f328b;
                if (aVar != null) {
                    aVar.a();
                }
                b.this.c();
            }

            @Override // android.support.v4.media.b.a
            public void b() {
                a aVar = b.this.f328b;
                if (aVar != null) {
                    aVar.b();
                }
                b.this.a();
            }

            @Override // android.support.v4.media.b.a
            public void c() {
                a aVar = b.this.f328b;
                if (aVar != null) {
                    aVar.c();
                }
                b.this.b();
            }
        }

        public abstract void a();

        public abstract void b();

        public abstract void c();

        void d(a aVar) {
            this.f328b = aVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface c {
        MediaSessionCompat.Token d();

        void disconnect();

        void g();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class e extends d {
        e(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            super(context, componentName, bVar, bundle);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class f extends e {
        f(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            super(context, componentName, bVar, bundle);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface g {
        void e(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle);

        void f(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2);

        void h(Messenger messenger);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Messenger f339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bundle f340b;

        public h(IBinder iBinder, Bundle bundle) {
            this.f339a = new Messenger(iBinder);
            this.f340b = bundle;
        }

        private void b(int i10, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.f339a.send(messageObtain);
        }

        void a(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putBundle("data_root_hints", this.f340b);
            b(6, bundle, messenger);
        }

        void c(Messenger messenger) throws RemoteException {
            b(7, null, messenger);
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, b bVar, Bundle bundle) {
        this.f322a = new f(context, componentName, bVar, bundle);
    }

    public void a() {
        this.f322a.g();
    }

    public void b() {
        this.f322a.disconnect();
    }

    public MediaSessionCompat.Token c() {
        return this.f322a.d();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class d implements c, g, b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final Object f331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final Bundle f332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final a f333d = new a(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final androidx.collection.a f334e = new androidx.collection.a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f335f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected h f336g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected Messenger f337h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private MediaSessionCompat.Token f338i;

        d(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            this.f330a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f332c = bundle2;
            bundle2.putInt("extra_client_version", 1);
            bVar.d(this);
            this.f331b = android.support.v4.media.b.b(context, componentName, bVar.f327a, bundle2);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b.a
        public void a() {
            this.f336g = null;
            this.f337h = null;
            this.f338i = null;
            this.f333d.a(null);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b.a
        public void b() {
            Bundle bundleE = android.support.v4.media.b.e(this.f331b);
            if (bundleE == null) {
                return;
            }
            this.f335f = bundleE.getInt("extra_service_version", 0);
            IBinder iBinderA = androidx.core.app.g.a(bundleE, "extra_messenger");
            if (iBinderA != null) {
                this.f336g = new h(iBinderA, this.f332c);
                Messenger messenger = new Messenger(this.f333d);
                this.f337h = messenger;
                this.f333d.a(messenger);
                try {
                    this.f336g.a(this.f330a, this.f337h);
                } catch (RemoteException unused) {
                }
            }
            android.support.v4.media.session.b bVarQ0 = android.support.v4.media.session.b.a.q0(androidx.core.app.g.a(bundleE, "extra_session_binder"));
            if (bVarQ0 != null) {
                this.f338i = MediaSessionCompat.Token.b(android.support.v4.media.b.f(this.f331b), bVarQ0);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.c
        public MediaSessionCompat.Token d() {
            if (this.f338i == null) {
                this.f338i = MediaSessionCompat.Token.a(android.support.v4.media.b.f(this.f331b));
            }
            return this.f338i;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.c
        public void disconnect() {
            Messenger messenger;
            h hVar = this.f336g;
            if (hVar != null && (messenger = this.f337h) != null) {
                try {
                    hVar.c(messenger);
                } catch (RemoteException unused) {
                }
            }
            android.support.v4.media.b.d(this.f331b);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.g
        public void f(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2) {
            if (this.f337h != messenger) {
                return;
            }
            android.support.v4.media.a.a(this.f334e.get(str));
            boolean z10 = MediaBrowserCompat.f321b;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.c
        public void g() {
            android.support.v4.media.b.a(this.f331b);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b.a
        public void c() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.g
        public void h(Messenger messenger) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.g
        public void e(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class CustomActionResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        protected void a(int i10, Bundle bundle) {
        }
    }
}
