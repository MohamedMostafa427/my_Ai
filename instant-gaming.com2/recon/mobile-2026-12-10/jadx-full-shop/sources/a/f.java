package a;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import com.google.firebase.messaging.Constants;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f70a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f71b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f72c;

    public f(Context context, Uri uri, String str) {
        this.f70a = uri;
        this.f71b = str;
        this.f72c = new l(context);
    }

    private Uri[] a(Intent intent) {
        Uri[] uriArr = new Uri[0];
        if (intent == null) {
            Uri uri = this.f70a;
            if (uri != null) {
                return this.f72c.f(uri);
            }
            String str = this.f71b;
            if (str != null) {
                return new Uri[]{Uri.parse(str)};
            }
        } else {
            if (intent.getData() != null) {
                return new Uri[]{intent.getData()};
            }
            Uri uri2 = this.f70a;
            if (uri2 != null) {
                return this.f72c.f(uri2);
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
        Uri uri = this.f70a;
        if (uri != null) {
            return this.f72c.f(uri);
        }
        return (intent == null || intent.getExtras() == null || !intent.getExtras().containsKey(Constants.ScionAnalytics.MessageType.DATA_MESSAGE) || (bitmap = (Bitmap) intent.getExtras().get(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) == null) ? uriArr : this.f72c.e(bitmap);
    }

    public Uri[] c(Intent intent) {
        return Build.VERSION.SDK_INT < 29 ? a(intent) : b(intent);
    }
}
