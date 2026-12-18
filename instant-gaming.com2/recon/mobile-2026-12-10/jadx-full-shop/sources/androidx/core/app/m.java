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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f2740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f2741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final u[] f2742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final u[] f2743d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f2744e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f2745f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f2746g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f2747h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2748i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f2749j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f2750k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f2751l;

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.c(null, "", i10) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f2750k;
        }

        public boolean b() {
            return this.f2744e;
        }

        public Bundle c() {
            return this.f2740a;
        }

        public IconCompat d() {
            int i10;
            if (this.f2741b == null && (i10 = this.f2748i) != 0) {
                this.f2741b = IconCompat.c(null, "", i10);
            }
            return this.f2741b;
        }

        public u[] e() {
            return this.f2742c;
        }

        public int f() {
            return this.f2746g;
        }

        public boolean g() {
            return this.f2745f;
        }

        public CharSequence h() {
            return this.f2749j;
        }

        public boolean i() {
            return this.f2751l;
        }

        public boolean j() {
            return this.f2747h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, u[] uVarArr, u[] uVarArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f2745f = true;
            this.f2741b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.f2748i = iconCompat.e();
            }
            this.f2749j = e.d(charSequence);
            this.f2750k = pendingIntent;
            this.f2740a = bundle == null ? new Bundle() : bundle;
            this.f2742c = uVarArr;
            this.f2743d = uVarArr2;
            this.f2744e = z10;
            this.f2746g = i10;
            this.f2745f = z11;
            this.f2747h = z12;
            this.f2751l = z13;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private IconCompat f2752e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IconCompat f2753f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f2754g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f2755h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f2756i;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.m$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(lVar.a()).setBigContentTitle(this.f2785b);
            IconCompat iconCompat = this.f2752e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0033b.a(bigContentTitle, this.f2752e.m(lVar instanceof n ? ((n) lVar).f() : null));
                } else if (iconCompat.g() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f2752e.d());
                }
            }
            if (this.f2754g) {
                if (this.f2753f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.a(bigContentTitle, this.f2753f.m(lVar instanceof n ? ((n) lVar).f() : null));
                }
            }
            if (this.f2787d) {
                bigContentTitle.setSummaryText(this.f2786c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C0033b.c(bigContentTitle, this.f2756i);
                C0033b.b(bigContentTitle, this.f2755h);
            }
        }

        @Override // androidx.core.app.m.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b h(Bitmap bitmap) {
            this.f2753f = bitmap == null ? null : IconCompat.b(bitmap);
            this.f2754g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            this.f2752e = bitmap == null ? null : IconCompat.b(bitmap);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f2757e;

        @Override // androidx.core.app.m.f
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.m.f
        public void b(l lVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(lVar.a()).setBigContentTitle(this.f2785b).bigText(this.f2757e);
            if (this.f2787d) {
                bigTextStyleBigText.setSummaryText(this.f2786c);
            }
        }

        @Override // androidx.core.app.m.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c h(CharSequence charSequence) {
            this.f2757e = e.d(charSequence);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected e f2784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f2785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f2786c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f2787d = false;

        public void a(Bundle bundle) {
            if (this.f2787d) {
                bundle.putCharSequence("android.summaryText", this.f2786c);
            }
            CharSequence charSequence = this.f2785b;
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
            if (this.f2784a != eVar) {
                this.f2784a = eVar;
                if (eVar != null) {
                    eVar.v(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        public Context f2758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f2759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList f2760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList f2761d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f2762e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f2763f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        PendingIntent f2764g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f2765h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        RemoteViews f2766i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        IconCompat f2767j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f2768k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f2769l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f2770m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f2771n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f2772o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        f f2773p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        CharSequence f2774q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f2775r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        CharSequence[] f2776s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f2777t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f2778u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f2779v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        String f2780w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f2781x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        String f2782y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f2783z;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
            this.f2759b = new ArrayList();
            this.f2760c = new ArrayList();
            this.f2761d = new ArrayList();
            this.f2771n = true;
            this.f2783z = false;
            this.E = 0;
            this.F = 0;
            this.L = 0;
            this.O = 0;
            this.P = 0;
            Notification notification = new Notification();
            this.R = notification;
            this.f2758a = context;
            this.K = str;
            notification.when = System.currentTimeMillis();
            this.R.audioStreamType = -1;
            this.f2770m = 0;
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
            this.f2759b.add(new a(i10, charSequence, pendingIntent));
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
            this.f2764g = pendingIntent;
            return this;
        }

        public e i(CharSequence charSequence) {
            this.f2763f = d(charSequence);
            return this;
        }

        public e j(CharSequence charSequence) {
            this.f2762e = d(charSequence);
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
            this.f2767j = bitmap == null ? null : IconCompat.b(m.b(this.f2758a, bitmap));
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
            this.f2783z = z10;
            return this;
        }

        public e q(int i10) {
            this.f2769l = i10;
            return this;
        }

        public e r(int i10) {
            this.f2770m = i10;
            return this;
        }

        public e s(boolean z10) {
            this.f2771n = z10;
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
            if (this.f2773p != fVar) {
                this.f2773p = fVar;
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
