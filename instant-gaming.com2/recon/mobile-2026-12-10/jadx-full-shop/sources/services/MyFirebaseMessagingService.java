package services;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.m;
import androidx.core.app.p;
import c.b0;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.instantgaming.android.Activities.WebViewActivity;
import com.instantgaming.android.R;
import java.io.IOException;
import java.util.UUID;
import okhttp3.w;
import okhttp3.x;
import okhttp3.z;
import services.MyFirebaseMessagingService;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class MyFirebaseMessagingService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f17372a = new b0(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f17373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f17375c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f17376d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f17377e;

        a(Context context, String str, String str2, String str3, String str4) {
            this.f17374b = str;
            this.f17373a = context;
            this.f17376d = str4;
            this.f17375c = str2;
            this.f17377e = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            if (!this.f17375c.isEmpty() && (this.f17375c.startsWith("https") || this.f17375c.startsWith("http"))) {
                try {
                    z zVarExecute = FirebasePerfOkHttpClient.execute(new w().w(new x.a().j(this.f17375c).b()));
                    if (zVarExecute.y()) {
                        return BitmapFactory.decodeStream(zVarExecute.a().a());
                    }
                    zVarExecute.f();
                    return null;
                } catch (IOException e10) {
                    e10.getMessage();
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(final Bitmap bitmap) {
            super.onPostExecute(bitmap);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: services.a
                @Override // java.lang.Runnable
                public final void run() {
                    MyFirebaseMessagingService.a aVar = this.f17378a;
                    MyFirebaseMessagingService.h(aVar.f17373a, aVar.f17374b, aVar.f17376d, aVar.f17377e, bitmap);
                }
            });
        }
    }

    public static /* synthetic */ void d(MyFirebaseMessagingService myFirebaseMessagingService, String str, String str2, String str3, String str4) {
        myFirebaseMessagingService.getClass();
        new a(myFirebaseMessagingService.getApplicationContext(), str, str2, str3, str4).execute(new Void[0]);
    }

    private static void f(Context context) {
        NotificationChannel notificationChannel = new NotificationChannel(context.getString(R.string.default_notification_channel_id), context.getString(R.string.default_notification_channel_name), 3);
        notificationChannel.setLockscreenVisibility(1);
        ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
    }

    public static m.e g(Context context, String str, int i10) {
        return new m.e(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(final Context context, String str, String str2, final String str3, Bitmap bitmap) {
        f(context);
        p pVarB = p.b(context);
        if ((Build.VERSION.SDK_INT < 33 || d0.a.a(context, "android.permission.POST_NOTIFICATIONS") == 0) && pVarB.a()) {
            String strB = c.z.b(context, str3);
            Intent intent = new Intent(context, (Class<?>) WebViewActivity.class);
            intent.putExtra(ImagesContract.URL, str2);
            if (strB != null) {
                intent.putExtra("notification_analytics_click_id", strB);
            }
            String string = UUID.randomUUID().toString();
            intent.setData(Uri.parse("instantgaming://notification/" + string));
            m.e eVarH = g(context, context.getString(R.string.default_notification_channel_id), 3).i(str).v(new m.c().h(str)).u(RingtoneManager.getDefaultUri(2)).r(1).e(true).h(PendingIntent.getActivity(context, string.hashCode(), intent, 201326592));
            eVarH.t(R.drawable.ic_notif_white);
            eVarH.g(context.getResources().getColor(R.color.base_color));
            if (bitmap != null) {
                eVarH.v(new m.b().i(bitmap).h(null));
            }
            if (str3 != null && !str3.isEmpty()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: fa.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.a.c(context, str3, "impression");
                    }
                });
            }
            pVarB.d(0, eVarH.b());
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        final String str = remoteMessage.getData().get(ImagesContract.URL);
        final String str2 = remoteMessage.getData().get("url_analytics");
        final String str3 = remoteMessage.getData().get("body");
        final String str4 = remoteMessage.getData().get("image");
        if (str4 != null && str3 != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: fa.a
                @Override // java.lang.Runnable
                public final void run() {
                    MyFirebaseMessagingService.d(this.f13429a, str3, str4, str2, str);
                }
            });
            return;
        }
        if (str3 != null) {
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            h(this, str3, str, str2, null);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        super.onNewToken(str);
        if (str.isEmpty()) {
            return;
        }
        this.f17372a.o(str);
    }
}
