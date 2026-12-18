package services;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.RingtoneManager;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.m;
import androidx.core.app.p;
import c.w;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.instantgaming.android.Activities.WebViewActivity;
import com.instantgaming.android.news.R;
import java.io.IOException;
import okhttp3.x;
import okhttp3.z;
import services.MyFirebaseMessagingService;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class MyFirebaseMessagingService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f17357a = new w(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f17358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f17360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f17361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f17362e;

        a(Context context, String str, String str2, String str3, String str4) {
            this.f17359b = str;
            this.f17358a = context;
            this.f17361d = str4;
            this.f17360c = str2;
            this.f17362e = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            if (!this.f17360c.isEmpty() && (this.f17360c.startsWith("https") || this.f17360c.startsWith("http"))) {
                try {
                    z zVarC = new okhttp3.w().w(new x.a().h(this.f17360c).b()).c();
                    if (zVarC.y()) {
                        return BitmapFactory.decodeStream(zVarC.a().a());
                    }
                    zVarC.f();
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
                    MyFirebaseMessagingService.a aVar = this.f17363a;
                    MyFirebaseMessagingService.h(aVar.f17358a, aVar.f17359b, aVar.f17361d, aVar.f17362e, bitmap);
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
        Intent intent = new Intent(context, (Class<?>) WebViewActivity.class);
        intent.setAction(Constants.b.f17356a);
        intent.putExtra("message", str);
        intent.putExtra("urlAnalytics", str3);
        intent.putExtra(ImagesContract.URL, str2);
        f(context);
        Intent intent2 = new Intent(context, (Class<?>) WebViewActivity.class);
        intent2.putExtra("urlAnalytics", str3);
        intent2.putExtra(ImagesContract.URL, str2);
        m.e eVarH = g(context, context.getString(R.string.default_notification_channel_id), 3).i(str).v(new m.c().h(str)).u(RingtoneManager.getDefaultUri(2)).r(1).e(true).h(PendingIntent.getActivity(context, (int) System.currentTimeMillis(), intent2, 201326592));
        eVarH.t(R.drawable.ic_notif_white);
        eVarH.g(context.getResources().getColor(R.color.base_color));
        if (bitmap != null) {
            eVarH.v(new m.b().i(bitmap).h(null));
        }
        p pVarB = p.b(context);
        if (d0.a.a(context, "android.permission.POST_NOTIFICATIONS") != 0) {
            return;
        }
        if (!str3.isEmpty()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: fa.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.a.a(context, str3, "impression");
                }
            });
        }
        pVarB.d(0, eVarH.b());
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
                    MyFirebaseMessagingService.d(this.f13412a, str3, str4, str2, str);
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
        this.f17357a.o(str);
    }
}
