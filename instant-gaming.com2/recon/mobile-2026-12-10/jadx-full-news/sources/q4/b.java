package q4;

import android.util.Base64;
import com.facebook.z;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import j8.j;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.k;
import kotlin.text.f;
import org.json.JSONObject;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16855a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f16856b = "/.well-known/oauth/openid/keys/";

    private b() {
    }

    public static final PublicKey b(String key) throws InvalidKeySpecException {
        k.f(key, "key");
        byte[] bArrDecode = Base64.decode(f.H(f.H(f.H(key, "\n", "", false, 4, null), "-----BEGIN PUBLIC KEY-----", "", false, 4, null), "-----END PUBLIC KEY-----", "", false, 4, null), 0);
        k.e(bArrDecode, "decode(pubKeyString, Base64.DEFAULT)");
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArrDecode));
        k.e(publicKeyGeneratePublic, "kf.generatePublic(x509publicKey)");
        return publicKeyGeneratePublic;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String c(final String kid) {
        k.f(kid, "kid");
        final URL url = new URL("https", "www." + z.x(), f16856b);
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        z.w().execute(new Runnable() { // from class: q4.a
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                b.d(url, ref$ObjectRef, kid, reentrantLock, conditionNewCondition);
            }
        });
        reentrantLock.lock();
        try {
            conditionNewCondition.await(5000L, TimeUnit.MILLISECONDS);
            return (String) ref$ObjectRef.element;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.String] */
    public static final void d(URL openIdKeyUrl, Ref$ObjectRef result, String kid, ReentrantLock lock, Condition condition) throws IOException {
        k.f(openIdKeyUrl, "$openIdKeyUrl");
        k.f(result, "$result");
        k.f(kid, "$kid");
        k.f(lock, "$lock");
        URLConnection uRLConnectionOpenConnection = openIdKeyUrl.openConnection();
        k.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        try {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                k.e(inputStream, "connection.inputStream");
                String strD = j.d(new BufferedReader(new InputStreamReader(inputStream, u8.a.f17662b), UserMetadata.MAX_INTERNAL_KEY_SIZE));
                httpURLConnection.getInputStream().close();
                result.element = new JSONObject(strD).optString(kid);
                httpURLConnection.disconnect();
                lock.lock();
                try {
                    condition.signal();
                    m mVar = m.f18828a;
                } finally {
                    lock.unlock();
                }
            } catch (Throwable th) {
                httpURLConnection.disconnect();
                lock.lock();
                try {
                    condition.signal();
                    m mVar2 = m.f18828a;
                    throw th;
                } finally {
                    lock.unlock();
                }
            }
        } catch (Exception e10) {
            f16855a.getClass();
            e10.getMessage();
            httpURLConnection.disconnect();
            lock.lock();
            try {
                condition.signal();
                m mVar3 = m.f18828a;
            } finally {
                lock.unlock();
            }
        }
    }

    public static final boolean e(PublicKey publicKey, String data, String signature) {
        k.f(publicKey, "publicKey");
        k.f(data, "data");
        k.f(signature, "signature");
        try {
            Signature signature2 = Signature.getInstance("SHA256withRSA");
            signature2.initVerify(publicKey);
            byte[] bytes = data.getBytes(u8.a.f17662b);
            k.e(bytes, "this as java.lang.String).getBytes(charset)");
            signature2.update(bytes);
            byte[] bArrDecode = Base64.decode(signature, 8);
            k.e(bArrDecode, "decode(signature, Base64.URL_SAFE)");
            return signature2.verify(bArrDecode);
        } catch (Exception unused) {
            return false;
        }
    }
}
