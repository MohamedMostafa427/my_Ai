package g4;

import android.graphics.Bitmap;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.SmartLoginOption;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.z;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.j;
import kotlin.text.f;
import m7.b;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13532a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f13533b = a.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashMap f13534c = new HashMap();

    /* JADX INFO: renamed from: g4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0171a implements NsdManager.RegistrationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f13536b;

        C0171a(String str, String str2) {
            this.f13535a = str;
            this.f13536b = str2;
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onRegistrationFailed(NsdServiceInfo serviceInfo, int i10) {
            j.f(serviceInfo, "serviceInfo");
            a.a(this.f13536b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceRegistered(NsdServiceInfo NsdServiceInfo) {
            j.f(NsdServiceInfo, "NsdServiceInfo");
            if (j.a(this.f13535a, NsdServiceInfo.getServiceName())) {
                return;
            }
            a.a(this.f13536b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceUnregistered(NsdServiceInfo serviceInfo) {
            j.f(serviceInfo, "serviceInfo");
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onUnregistrationFailed(NsdServiceInfo serviceInfo, int i10) {
            j.f(serviceInfo, "serviceInfo");
        }
    }

    private a() {
    }

    public static final void a(String str) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            f13532a.b(str);
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    private final void b(String str) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            NsdManager.RegistrationListener registrationListener = (NsdManager.RegistrationListener) f13534c.get(str);
            if (registrationListener != null) {
                Object systemService = z.m().getSystemService("servicediscovery");
                j.d(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
                try {
                    ((NsdManager) systemService).unregisterService(registrationListener);
                } catch (IllegalArgumentException e10) {
                    y0.k0(f13533b, e10);
                }
                f13534c.remove(str);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final Bitmap c(String str) {
        if (m4.a.c(a.class)) {
            return null;
        }
        try {
            EnumMap enumMap = new EnumMap(EncodeHintType.class);
            enumMap.put(EncodeHintType.MARGIN, 2);
            try {
                b bVarA = new com.google.zxing.b().a(str, BarcodeFormat.QR_CODE, 200, 200, enumMap);
                int iH = bVarA.h();
                int i10 = bVarA.i();
                int[] iArr = new int[iH * i10];
                for (int i11 = 0; i11 < iH; i11++) {
                    int i12 = i11 * i10;
                    for (int i13 = 0; i13 < i10; i13++) {
                        iArr[i12 + i13] = bVarA.g(i13, i11) ? -16777216 : -1;
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, iH, Bitmap.Config.ARGB_8888);
                try {
                    bitmapCreateBitmap.setPixels(iArr, 0, i10, 0, 0, i10, iH);
                    return bitmapCreateBitmap;
                } catch (WriterException unused) {
                    return bitmapCreateBitmap;
                }
            } catch (WriterException unused2) {
                return null;
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return null;
        }
    }

    public static final String d(Map map) {
        if (m4.a.c(a.class)) {
            return null;
        }
        if (map == null) {
            try {
                map = new HashMap();
            } catch (Throwable th) {
                m4.a.b(th, a.class);
                return null;
            }
        }
        String DEVICE = Build.DEVICE;
        j.e(DEVICE, "DEVICE");
        map.put("device", DEVICE);
        String MODEL = Build.MODEL;
        j.e(MODEL, "MODEL");
        map.put("model", MODEL);
        String string = new JSONObject(map).toString();
        j.e(string, "JSONObject(info as Map<*, *>).toString()");
        return string;
    }

    public static final boolean e() {
        if (m4.a.c(a.class)) {
            return false;
        }
        try {
            s sVarF = FetchedAppSettingsManager.f(z.n());
            return sVarF != null && sVarF.x().contains(SmartLoginOption.Enabled);
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return false;
        }
    }

    public static final boolean f(String str) {
        if (m4.a.c(a.class)) {
            return false;
        }
        try {
            if (e()) {
                return f13532a.g(str);
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return false;
        }
    }

    private final boolean g(String str) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            HashMap map = f13534c;
            if (map.containsKey(str)) {
                return true;
            }
            String str2 = "fbsdk_" + ("android-" + f.G(z.G(), '.', '|', false, 4, null)) + '_' + str;
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = z.m().getSystemService("servicediscovery");
            j.d(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
            C0171a c0171a = new C0171a(str2, str);
            map.put(str, c0171a);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, c0171a);
            return true;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }
}
