package c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.webkit.URLUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f6298b;

    public s(Context context, BroadcastReceiver broadcastReceiver) {
        this.f6297a = context;
        this.f6298b = broadcastReceiver;
    }

    private String b(String str) {
        return str + "_" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.US).format(new Date()) + "_" + (new Random().nextInt(1000) + 1);
    }

    public void a(String str, String str2, String str3, String str4) {
        new w().f(this.f6297a, str, URLUtil.guessFileName(str, str2, str3).replace(".bin", str4).replace("downloadfile", b("igdoc")), this.f6298b);
    }
}
