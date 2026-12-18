package a;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import com.google.firebase.messaging.Constants;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f69a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f70b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f71c;

    public f(Context context, Uri uri, String str) {
        this.f69a = uri;
        this.f70b = str;
        this.f71c = new l(context);
    }

    private Uri[] a(Intent intent) {
        Uri[] uriArr = new Uri[0];
        if (intent == null) {
            Uri uri = this.f69a;
            if (uri != null) {
                return this.f71c.f(uri);
            }
            String str = this.f70b;
            if (str != null) {
                return new Uri[]{Uri.parse(str)};
            }
        } else {
            if (intent.getData() != null) {
                return new Uri[]{intent.getData()};
            }
            Uri uri2 = this.f69a;
            if (uri2 != null) {
                return this.f71c.f(uri2);
            }
        }
        return uriArr;
    }

    private Uri[] b(Intent intent) {
        Bitmap bitmap;
        Uri[] uriArr = new Uri[0];
        if (intent != null && intent.getData() != null) {
            return new Uri[]{intent.getData()};
        }
        Uri uri = this.f69a;
        if (uri != null) {
            return this.f71c.f(uri);
        }
        return (intent == null || intent.getExtras() == null || !intent.getExtras().containsKey(Constants.ScionAnalytics.MessageType.DATA_MESSAGE) || (bitmap = (Bitmap) intent.getExtras().get(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) == null) ? uriArr : this.f71c.e(bitmap);
    }

    public Uri[] c(Intent intent) {
        return Build.VERSION.SDK_INT < 29 ? a(intent) : b(intent);
    }
}
