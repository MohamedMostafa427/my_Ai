package c;

import Model.DownloadManagerHelper;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.webkit.URLUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f6284b;

    public s(Context context, BroadcastReceiver broadcastReceiver) {
        this.f6283a = context;
        this.f6284b = broadcastReceiver;
    }

    private String b(String str) {
        return str + "_" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.US).format(new Date()) + "_" + (new Random().nextInt(1000) + 1);
    }

    public void a(String str, String str2, String str3, String str4) {
        new DownloadManagerHelper().c(this.f6283a, str, URLUtil.guessFileName(str, str2, str3).replace(".bin", str4).replace("downloadfile", b("igdoc")));
    }
}
