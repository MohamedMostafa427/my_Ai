package Model;

import a.g;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import c.t;
import com.instantgaming.android.news.R;
import java.io.File;
import services.Constants;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class DownloadManagerHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DownloadReceiver f4a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class DownloadReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Uri uriD;
            long longExtra = intent.getLongExtra("extra_download_id", -1L);
            if (longExtra == -1 || (uriD = DownloadManagerHelper.d(context, longExtra)) == null) {
                return;
            }
            DownloadManagerHelper.e(context, uriD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Uri d(Context context, long j10) {
        DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(j10);
        try {
            Cursor cursorQuery = downloadManager.query(query);
            try {
                if (!cursorQuery.moveToFirst() || cursorQuery.getInt(cursorQuery.getColumnIndex("status")) != 8) {
                    cursorQuery.close();
                    return null;
                }
                Uri uri = Uri.parse(cursorQuery.getString(cursorQuery.getColumnIndex("local_uri")));
                cursorQuery.close();
                return uri;
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
        e10.printStackTrace();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Context context, Uri uri) {
        String path;
        Intent intent = new Intent("android.intent.action.SEND");
        if (uri == null || (path = uri.getPath()) == null) {
            return;
        }
        File file = new File(path);
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(t.a(uri.getPath()));
        intent.putExtra("android.intent.extra.STREAM", FileProvider.h(context, "com.instantgaming.android.news" + context.getString(R.string.file_provider_name), file));
        intent.setType(mimeTypeFromExtension);
        intent.addFlags(1);
        try {
            context.startActivity(Intent.createChooser(intent, ""));
        } catch (Exception unused) {
        }
    }

    public long c(Context context, String str, String str2) {
        DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str2);
        request.setNotificationVisibility(1);
        String strB = g.b(context);
        request.addRequestHeader("User-Agent", Constants.a.a(context));
        if (strB != null) {
            request.addRequestHeader("Cookie", strB);
        }
        this.f4a = new DownloadReceiver();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(this.f4a, intentFilter, 2);
        } else {
            context.registerReceiver(this.f4a, intentFilter);
        }
        return downloadManager.enqueue(request);
    }
}
