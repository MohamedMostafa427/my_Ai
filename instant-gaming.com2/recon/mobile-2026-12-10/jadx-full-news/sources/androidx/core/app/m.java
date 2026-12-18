package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f2745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f2746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final u[] f2747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final u[] f2748d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f2749e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f2750f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f2751g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f2752h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2753i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f2754j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f2755k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f2756l;

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.c(null, "", i10) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f2755k;
        }

        public boolean b() {
            return this.f2749e;
        }

        public Bundle c() {
            return this.f2745a;
        }

        public IconCompat d() {
            int i10;
            if (this.f2746b == null && (i10 = this.f2753i) != 0) {
                this.f2746b = IconCompat.c(null, "", i10);
            }
            return this.f2746b;
        }

        public u[] e() {
            return this.f2747c;
        }

        public int f() {
            return this.f2751g;
        }

        public boolean g() {
            return this.f2750f;
        }

        public CharSequence h() {
            return this.f2754j;
        }

        public boolean i() {
            return this.f2756l;
        }

        public boolean j() {
            return this.f2752h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, u[] uVarArr, u[] uVarArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f2750f = true;
            this.f2746b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.f2753i = iconCompat.e();
            }
            this.f2754j = e.d(charSequence);
            this.f2755k = pendingIntent;
            this.f2745a = bundle == null ? new Bundle() : bundle;
            this.f2747c = uVarArr;
            this.f2748d = uVarArr2;
            this.f2749e = z10;
            this.f2751g = i10;
            this.f2750f = z11;
            this.f2752h = z12;
            this.f2756l = z13;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private IconCompat f2757e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IconCompat f2758f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f2759g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f2760h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f2761i;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.m$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class C0033b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        @Override // androidx.core.app.m.f
        public void b(l lVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(lVar.a()).setBigContentTitle(this.f2790b);
            IconCompat iconCompat = this.f2757e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0033b.a(bigContentTitle, this.f2757e.m(lVar instanceof n ? ((n) lVar).f() : null));
                } else if (iconCompat.g() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f2757e.d());
                }
            }
            if (this.f2759g) {
                if (this.f2758f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.a(bigContentTitle, this.f2758f.m(lVar instanceof n ? ((n) lVar).f() : null));
                }
            }
            if (this.f2792d) {
                bigContentTitle.setSummaryText(this.f2791c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C0033b.c(bigContentTitle, this.f2761i);
                C0033b.b(bigContentTitle, this.f2760h);
            }
        }

        @Override // androidx.core.app.m.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b h(Bitmap bitmap) {
            this.f2758f = bitmap == null ? null : IconCompat.b(bitmap);
            this.f2759g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            this.f2757e = bitmap == null ? null : IconCompat.b(bitmap);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f2762e;

        @Override // androidx.core.app.m.f
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.m.f
        public void b(l lVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(lVar.a()).setBigContentTitle(this.f2790b).bigText(this.f2762e);
            if (this.f2792d) {
                bigTextStyleBigText.setSummaryText(this.f2791c);
            }
        }

        @Override // androidx.core.app.m.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c h(CharSequence charSequence) {
            this.f2762e = e.d(charSequence);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected e f2789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f2790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f2791c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f2792d = false;

        public void a(Bundle bundle) {
            if (this.f2792d) {
                bundle.putCharSequence("android.summaryText", this.f2791c);
            }
            CharSequence charSequence = this.f2790b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strC = c();
            if (strC != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strC);
            }
        }

        public abstract void b(l lVar);

        protected abstract String c();

        public RemoteViews d(l lVar) {
            return null;
        }

        public RemoteViews e(l lVar) {
            return null;
        }

        public RemoteViews f(l lVar) {
            return null;
        }

        public void g(e eVar) {
            if (this.f2789a != eVar) {
                this.f2789a = eVar;
                if (eVar != null) {
                    eVar.v(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class e {
        boolean A;
        boolean B;
        String C;
        Bundle D;
        int E;
        int F;
        Notification G;
        RemoteViews H;
        RemoteViews I;
        RemoteViews J;
        String K;
        int L;
        String M;
        long N;
        int O;
        int P;
        boolean Q;
        Notification R;
        boolean S;
        Object T;
        public ArrayList U;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f2763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f2764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList f2765c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList f2766d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f2767e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f2768f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        PendingIntent f2769g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f2770h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        RemoteViews f2771i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        IconCompat f2772j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f2773k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f2774l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f2775m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f2776n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f2777o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        f f2778p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        CharSequence f2779q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f2780r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        CharSequence[] f2781s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f2782t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f2783u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f2784v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        String f2785w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f2786x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        String f2787y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f2788z;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        static class a {
            static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i10) {
                return builder.setContentType(i10);
            }

            static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i10) {
                return builder.setUsage(i10);
            }
        }

        public e(Context context, String str) {
            this.f2764b = new ArrayList();
            this.f2765c = new ArrayList();
            this.f2766d = new ArrayList();
            this.f2776n = true;
            this.f2788z = false;
            this.E = 0;
            this.F = 0;
            this.L = 0;
            this.O = 0;
            this.P = 0;
            Notification notification = new Notification();
            this.R = notification;
            this.f2763a = context;
            this.K = str;
            notification.when = System.currentTimeMillis();
            this.R.audioStreamType = -1;
            this.f2775m = 0;
            this.U = new ArrayList();
            this.Q = true;
        }

        protected static CharSequence d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void m(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.R;
                notification.flags = i10 | notification.flags;
            } else {
                Notification notification2 = this.R;
                notification2.flags = (~i10) & notification2.flags;
            }
        }

        public e a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f2764b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new n(this).c();
        }

        public Bundle c() {
            if (this.D == null) {
                this.D = new Bundle();
            }
            return this.D;
        }

        public e e(boolean z10) {
            m(16, z10);
            return this;
        }

        public e f(String str) {
            this.K = str;
            return this;
        }

        public e g(int i10) {
            this.E = i10;
            return this;
        }

        public e h(PendingIntent pendingIntent) {
            this.f2769g = pendingIntent;
            return this;
        }

        public e i(CharSequence charSequence) {
            this.f2768f = d(charSequence);
            return this;
        }

        public e j(CharSequence charSequence) {
            this.f2767e = d(charSequence);
            return this;
        }

        public e k(int i10) {
            Notification notification = this.R;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e l(PendingIntent pendingIntent) {
            this.R.deleteIntent = pendingIntent;
            return this;
        }

        public e n(Bitmap bitmap) {
            this.f2772j = bitmap == null ? null : IconCompat.b(m.b(this.f2763a, bitmap));
            return this;
        }

        public e o(int i10, int i11, int i12) {
            Notification notification = this.R;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e p(boolean z10) {
            this.f2788z = z10;
            return this;
        }

        public e q(int i10) {
            this.f2774l = i10;
            return this;
        }

        public e r(int i10) {
            this.f2775m = i10;
            return this;
        }

        public e s(boolean z10) {
            this.f2776n = z10;
            return this;
        }

        public e t(int i10) {
            this.R.icon = i10;
            return this;
        }

        public e u(Uri uri) {
            Notification notification = this.R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderD = a.d(a.c(a.b(), 4), 5);
            this.R.audioAttributes = a.a(builderD);
            return this;
        }

        public e v(f fVar) {
            if (this.f2778p != fVar) {
                this.f2778p = fVar;
                if (fVar != null) {
                    fVar.g(this);
                }
            }
            return this;
        }

        public e w(CharSequence charSequence) {
            this.R.tickerText = d(charSequence);
            return this;
        }

        public e x(long[] jArr) {
            this.R.vibrate = jArr;
            return this;
        }

        public e y(int i10) {
            this.F = i10;
            return this;
        }

        public e z(long j10) {
            this.R.when = j10;
            return this;
        }

        public e(Context context) {
            this(context, null);
        }
    }

    public static Bitmap b(Context context, Bitmap bitmap) {
        return bitmap;
    }
}
