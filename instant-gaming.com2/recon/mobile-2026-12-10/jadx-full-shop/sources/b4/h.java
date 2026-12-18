package b4;

import android.text.TextUtils;
import com.facebook.z;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f6130a = new h();

    private h() {
    }

    public static final File a() {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            File file = new File(z.m().getFilesDir(), "facebook_ml/");
            if (file.exists() || file.mkdirs()) {
                return file;
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final Map c(File file) {
        Map map;
        JSONObject jSONObject;
        JSONArray jSONArrayNames;
        Map map2 = null;
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            j.f(file, "file");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                int iAvailable = fileInputStream.available();
                DataInputStream dataInputStream = new DataInputStream(fileInputStream);
                byte[] bArr = new byte[iAvailable];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                if (iAvailable < 4) {
                    return null;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 4);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                int i10 = byteBufferWrap.getInt();
                int i11 = i10 + 4;
                if (iAvailable < i11 || (jSONArrayNames = (jSONObject = new JSONObject(new String(bArr, 4, i10, u8.a.f17677b))).names()) == null) {
                    return null;
                }
                int length = jSONArrayNames.length();
                String[] strArr = new String[length];
                for (int i12 = 0; i12 < length; i12++) {
                    strArr[i12] = jSONArrayNames.getString(i12);
                }
                kotlin.collections.e.w(strArr);
                HashMap map3 = new HashMap();
                int i13 = 0;
                while (i13 < length) {
                    String str = strArr[i13];
                    if (str == null) {
                        map = map2;
                    } else {
                        JSONArray jSONArray = jSONObject.getJSONArray(str);
                        int length2 = jSONArray.length();
                        int[] iArr = new int[length2];
                        int i14 = 1;
                        map = map2;
                        for (int i15 = 0; i15 < length2; i15++) {
                            try {
                                int i16 = jSONArray.getInt(i15);
                                iArr[i15] = i16;
                                i14 *= i16;
                            } catch (Exception unused) {
                                return map;
                            } catch (Throwable th) {
                                th = th;
                                m4.a.b(th, h.class);
                                return map;
                            }
                        }
                        int i17 = i14 * 4;
                        int i18 = i11 + i17;
                        if (i18 > iAvailable) {
                            return map;
                        }
                        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i11, i17);
                        byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                        a aVar = new a(iArr);
                        byteBufferWrap2.asFloatBuffer().get(aVar.a(), 0, i14);
                        map3.put(str, aVar);
                        i11 = i18;
                    }
                    i13++;
                    map2 = map;
                }
                return map3;
            } catch (Exception unused2) {
                return map2;
            }
        } catch (Throwable th2) {
            th = th2;
            map = map2;
        }
    }

    public final String b(String str) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            j.f(str, "str");
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = j.g(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            String strJoin = TextUtils.join(" ", (String[]) new Regex("\\s+").e(str.subSequence(i10, length + 1).toString(), 0).toArray(new String[0]));
            j.e(strJoin, "join(\" \", strArray)");
            return strJoin;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final int[] d(String texts, int i10) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            j.f(texts, "texts");
            int[] iArr = new int[i10];
            String strB = b(texts);
            Charset charsetForName = Charset.forName("UTF-8");
            j.e(charsetForName, "forName(\"UTF-8\")");
            byte[] bytes = strB.getBytes(charsetForName);
            j.e(bytes, "this as java.lang.String).getBytes(charset)");
            for (int i11 = 0; i11 < i10; i11++) {
                if (i11 < bytes.length) {
                    iArr[i11] = bytes[i11] & 255;
                } else {
                    iArr[i11] = 0;
                }
            }
            return iArr;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }
}
