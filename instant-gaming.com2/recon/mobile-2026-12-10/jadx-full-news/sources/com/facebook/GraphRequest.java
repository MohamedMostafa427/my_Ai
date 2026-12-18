package com.facebook;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.internal.s0;
import com.facebook.internal.w0;
import com.facebook.internal.x0;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class GraphRequest {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f7247n = new c(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f7248o = GraphRequest.class.getSimpleName();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f7249p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static String f7250q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f7251r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile String f7252s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AccessToken f7253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f7255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f7256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f7257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bundle f7259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f7260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f7261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f7262j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private HttpMethod f7263k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7264l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f7265m;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class ParcelableResourceWithMimeType<RESOURCE extends Parcelable> implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7267a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Parcelable f7268c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f7266e = new b(null);
        public static final Parcelable.Creator<ParcelableResourceWithMimeType<?>> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ParcelableResourceWithMimeType createFromParcel(Parcel source) {
                kotlin.jvm.internal.k.f(source, "source");
                return new ParcelableResourceWithMimeType(source, (kotlin.jvm.internal.f) null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ParcelableResourceWithMimeType[] newArray(int i10) {
                return new ParcelableResourceWithMimeType[i10];
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class b {
            public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
                this();
            }

            private b() {
            }
        }

        public /* synthetic */ ParcelableResourceWithMimeType(Parcel parcel, kotlin.jvm.internal.f fVar) {
            this(parcel);
        }

        public final String a() {
            return this.f7267a;
        }

        public final Parcelable b() {
            return this.f7268c;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i10) {
            kotlin.jvm.internal.k.f(out, "out");
            out.writeString(this.f7267a);
            out.writeParcelable(this.f7268c, i10);
        }

        public ParcelableResourceWithMimeType(Parcelable parcelable, String str) {
            this.f7267a = str;
            this.f7268c = parcelable;
        }

        private ParcelableResourceWithMimeType(Parcel parcel) {
            this.f7267a = parcel.readString();
            this.f7268c = parcel.readParcelable(z.m().getClassLoader());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final GraphRequest f7269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f7270b;

        public a(GraphRequest request, Object obj) {
            kotlin.jvm.internal.k.f(request, "request");
            this.f7269a = request;
            this.f7270b = obj;
        }

        public final GraphRequest a() {
            return this.f7269a;
        }

        public final Object b() {
            return this.f7270b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        void a(f0 f0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String C(Object obj) {
            if (obj instanceof String) {
                return (String) obj;
            }
            if ((obj instanceof Boolean) || (obj instanceof Number)) {
                return obj.toString();
            }
            if (!(obj instanceof Date)) {
                throw new IllegalArgumentException("Unsupported parameter type.");
            }
            String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
            kotlin.jvm.internal.k.e(str, "iso8601DateFormat.format(value)");
            return str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        public final void D(JSONObject jSONObject, String str, e eVar) {
            boolean z10;
            if (u(str)) {
                int iB0 = kotlin.text.f.b0(str, ":", 0, false, 6, null);
                int iB1 = kotlin.text.f.b0(str, "?", 0, false, 6, null);
                if (iB0 <= 3 || (iB1 != -1 && iB0 >= iB1)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Object value = jSONObject.opt(key);
                boolean z11 = z10 && kotlin.text.f.A(key, "image", true);
                kotlin.jvm.internal.k.e(key, "key");
                kotlin.jvm.internal.k.e(value, "value");
                E(key, value, eVar, z11);
            }
        }

        private final void E(String str, Object obj, e eVar, boolean z10) {
            Class<?> cls = obj.getClass();
            if (JSONObject.class.isAssignableFrom(cls)) {
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                if (z10) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                        String str2 = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
                        Object objOpt = jSONObject.opt(next);
                        kotlin.jvm.internal.k.e(objOpt, "jsonObject.opt(propertyName)");
                        E(str2, objOpt, eVar, z10);
                    }
                    return;
                }
                if (jSONObject.has("id")) {
                    String strOptString = jSONObject.optString("id");
                    kotlin.jvm.internal.k.e(strOptString, "jsonObject.optString(\"id\")");
                    E(str, strOptString, eVar, z10);
                    return;
                } else if (jSONObject.has(ImagesContract.URL)) {
                    String strOptString2 = jSONObject.optString(ImagesContract.URL);
                    kotlin.jvm.internal.k.e(strOptString2, "jsonObject.optString(\"url\")");
                    E(str, strOptString2, eVar, z10);
                    return;
                } else {
                    if (jSONObject.has("fbsdk:create_object")) {
                        String string = jSONObject.toString();
                        kotlin.jvm.internal.k.e(string, "jsonObject.toString()");
                        E(str, string, eVar, z10);
                        return;
                    }
                    return;
                }
            }
            if (JSONArray.class.isAssignableFrom(cls)) {
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type org.json.JSONArray");
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    kotlin.jvm.internal.o oVar2 = kotlin.jvm.internal.o.f15013a;
                    String str3 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i10)}, 2));
                    kotlin.jvm.internal.k.e(str3, "format(locale, format, *args)");
                    Object objOpt2 = jSONArray.opt(i10);
                    kotlin.jvm.internal.k.e(objOpt2, "jsonArray.opt(i)");
                    E(str3, objOpt2, eVar, z10);
                }
                return;
            }
            if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                eVar.a(str, obj.toString());
                return;
            }
            if (Date.class.isAssignableFrom(cls)) {
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type java.util.Date");
                String str4 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                kotlin.jvm.internal.k.e(str4, "iso8601DateFormat.format(date)");
                eVar.a(str, str4);
                return;
            }
            w0.l0(GraphRequest.f7248o, "The type of property " + str + " in the graph object is unknown. It won't be sent in the request.");
        }

        private final void F(e0 e0Var, com.facebook.internal.m0 m0Var, int i10, URL url, OutputStream outputStream, boolean z10) throws JSONException, IOException {
            f fVar = new f(outputStream, m0Var, z10);
            if (i10 != 1) {
                String strP = p(e0Var);
                if (strP.length() == 0) {
                    throw new FacebookException("App ID was not specified at the request or Settings.");
                }
                fVar.a("batch_app_id", strP);
                HashMap map = new HashMap();
                K(fVar, e0Var, map);
                if (m0Var != null) {
                    m0Var.b("  Attachments:\n");
                }
                I(map, fVar);
                return;
            }
            GraphRequest graphRequestM = e0Var.get(0);
            HashMap map2 = new HashMap();
            for (String key : graphRequestM.u().keySet()) {
                Object obj = graphRequestM.u().get(key);
                if (v(obj)) {
                    kotlin.jvm.internal.k.e(key, "key");
                    map2.put(key, new a(graphRequestM, obj));
                }
            }
            if (m0Var != null) {
                m0Var.b("  Parameters:\n");
            }
            J(graphRequestM.u(), fVar, graphRequestM);
            if (m0Var != null) {
                m0Var.b("  Attachments:\n");
            }
            I(map2, fVar);
            JSONObject jSONObjectQ = graphRequestM.q();
            if (jSONObjectQ != null) {
                String path = url.getPath();
                kotlin.jvm.internal.k.e(path, "url.path");
                D(jSONObjectQ, path, fVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void H(ArrayList callbacks, e0 requests) {
            kotlin.jvm.internal.k.f(callbacks, "$callbacks");
            kotlin.jvm.internal.k.f(requests, "$requests");
            int size = callbacks.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = callbacks.get(i10);
                i10++;
                Pair pair = (Pair) obj;
                b bVar = (b) pair.first;
                Object obj2 = pair.second;
                kotlin.jvm.internal.k.e(obj2, "pair.second");
                bVar.a((f0) obj2);
            }
            Iterator it = requests.r().iterator();
            while (it.hasNext()) {
                ((e0.a) it.next()).a(requests);
            }
        }

        private final void I(Map map, f fVar) throws IOException {
            for (Map.Entry entry : map.entrySet()) {
                if (GraphRequest.f7247n.v(((a) entry.getValue()).b())) {
                    fVar.j((String) entry.getKey(), ((a) entry.getValue()).b(), ((a) entry.getValue()).a());
                }
            }
        }

        private final void J(Bundle bundle, f fVar, GraphRequest graphRequest) throws IOException {
            for (String key : bundle.keySet()) {
                Object obj = bundle.get(key);
                if (w(obj)) {
                    kotlin.jvm.internal.k.e(key, "key");
                    fVar.j(key, obj, graphRequest);
                }
            }
        }

        private final void K(f fVar, Collection collection, Map map) throws JSONException, IOException {
            JSONArray jSONArray = new JSONArray();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((GraphRequest) it.next()).B(jSONArray, map);
            }
            fVar.l("batch", jSONArray, collection);
        }

        private final void M(HttpURLConnection httpURLConnection, boolean z10) {
            if (!z10) {
                httpURLConnection.setRequestProperty("Content-Type", q());
            } else {
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
            }
        }

        private final HttpURLConnection g(URL url) throws IOException {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            kotlin.jvm.internal.k.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestProperty("User-Agent", r());
            httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
            httpURLConnection.setChunkedStreamingMode(0);
            return httpURLConnection;
        }

        private final String p(e0 e0Var) {
            String strP = e0Var.p();
            if (strP != null && !e0Var.isEmpty()) {
                return strP;
            }
            Iterator<E> it = e0Var.iterator();
            while (it.hasNext()) {
                AccessToken accessTokenM = ((GraphRequest) it.next()).m();
                if (accessTokenM != null) {
                    return accessTokenM.c();
                }
            }
            String str = GraphRequest.f7250q;
            return (str == null || str.length() <= 0) ? z.n() : str;
        }

        private final String q() {
            kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
            String str = String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{GraphRequest.f7249p}, 1));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            return str;
        }

        private final String r() {
            if (GraphRequest.f7252s == null) {
                kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                String str = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "19.0.0"}, 2));
                kotlin.jvm.internal.k.e(str, "format(format, *args)");
                GraphRequest.f7252s = str;
                String strA = com.facebook.internal.j0.a();
                if (!w0.e0(strA)) {
                    String str2 = String.format(Locale.ROOT, "%s/%s", Arrays.copyOf(new Object[]{GraphRequest.f7252s, strA}, 2));
                    kotlin.jvm.internal.k.e(str2, "format(locale, format, *args)");
                    GraphRequest.f7252s = str2;
                }
            }
            return GraphRequest.f7252s;
        }

        private final boolean s(e0 e0Var) {
            for (e0.a aVar : e0Var.r()) {
            }
            Iterator<E> it = e0Var.iterator();
            while (it.hasNext()) {
                ((GraphRequest) it.next()).o();
            }
            return false;
        }

        private final boolean t(e0 e0Var) {
            Iterator<E> it = e0Var.iterator();
            while (it.hasNext()) {
                GraphRequest graphRequest = (GraphRequest) it.next();
                Iterator<String> it2 = graphRequest.u().keySet().iterator();
                while (it2.hasNext()) {
                    if (v(graphRequest.u().get(it2.next()))) {
                        return false;
                    }
                }
            }
            return true;
        }

        private final boolean u(String str) {
            Matcher matcher = GraphRequest.f7251r.matcher(str);
            if (matcher.matches()) {
                str = matcher.group(1);
                kotlin.jvm.internal.k.e(str, "matcher.group(1)");
            }
            return kotlin.text.f.L(str, "me/", false, 2, null) || kotlin.text.f.L(str, "/me/", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean v(Object obj) {
            return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof ParcelableResourceWithMimeType);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean w(Object obj) {
            return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(d dVar, f0 response) {
            kotlin.jvm.internal.k.f(response, "response");
            if (dVar != null) {
                dVar.a(response.c(), response);
            }
        }

        public final GraphRequest A(AccessToken accessToken, String str, JSONObject jSONObject, b bVar) {
            GraphRequest graphRequest = new GraphRequest(accessToken, str, null, HttpMethod.POST, bVar, null, 32, null);
            graphRequest.E(jSONObject);
            return graphRequest;
        }

        public final GraphRequest B(AccessToken accessToken, String str, Bundle bundle, b bVar) {
            return new GraphRequest(accessToken, str, bundle, HttpMethod.POST, bVar, null, 32, null);
        }

        public final void G(final e0 requests, List responses) {
            kotlin.jvm.internal.k.f(requests, "requests");
            kotlin.jvm.internal.k.f(responses, "responses");
            int size = requests.size();
            final ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < size; i10++) {
                GraphRequest graphRequestM = requests.get(i10);
                if (graphRequestM.o() != null) {
                    arrayList.add(new Pair(graphRequestM.o(), responses.get(i10)));
                }
            }
            if (arrayList.size() > 0) {
                Runnable runnable = new Runnable() { // from class: com.facebook.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        GraphRequest.c.H(arrayList, requests);
                    }
                };
                Handler handlerQ = requests.q();
                if (handlerQ != null) {
                    handlerQ.post(runnable);
                } else {
                    runnable.run();
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:52:? A[SYNTHETIC] */
        public final void L(e0 requests, HttpURLConnection connection) throws Throwable {
            Throwable th;
            URL url;
            OutputStream l0Var;
            e0 e0Var;
            kotlin.jvm.internal.k.f(requests, "requests");
            kotlin.jvm.internal.k.f(connection, "connection");
            com.facebook.internal.m0 m0Var = new com.facebook.internal.m0(LoggingBehavior.REQUESTS, "Request");
            int size = requests.size();
            boolean zT = t(requests);
            OutputStream outputStream = null;
            HttpMethod httpMethodT = size == 1 ? requests.get(0).t() : null;
            if (httpMethodT == null) {
                httpMethodT = HttpMethod.POST;
            }
            connection.setRequestMethod(httpMethodT.name());
            M(connection, zT);
            URL url2 = connection.getURL();
            m0Var.b("Request:\n");
            m0Var.d("Id", requests.s());
            kotlin.jvm.internal.k.e(url2, "url");
            m0Var.d("URL", url2);
            Object requestMethod = connection.getRequestMethod();
            kotlin.jvm.internal.k.e(requestMethod, "connection.requestMethod");
            m0Var.d("Method", requestMethod);
            Object requestProperty = connection.getRequestProperty("User-Agent");
            kotlin.jvm.internal.k.e(requestProperty, "connection.getRequestProperty(\"User-Agent\")");
            m0Var.d("User-Agent", requestProperty);
            Object requestProperty2 = connection.getRequestProperty("Content-Type");
            kotlin.jvm.internal.k.e(requestProperty2, "connection.getRequestProperty(\"Content-Type\")");
            m0Var.d("Content-Type", requestProperty2);
            connection.setConnectTimeout(requests.v());
            connection.setReadTimeout(requests.v());
            if (httpMethodT != HttpMethod.POST) {
                m0Var.e();
                return;
            }
            connection.setDoOutput(true);
            try {
                OutputStream bufferedOutputStream = new BufferedOutputStream(connection.getOutputStream());
                if (zT) {
                    try {
                        bufferedOutputStream = new GZIPOutputStream(bufferedOutputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = bufferedOutputStream;
                        if (outputStream == null) {
                            throw th;
                        }
                        outputStream.close();
                        throw th;
                    }
                }
                try {
                    if (s(requests)) {
                        k0 k0Var = new k0(requests.q());
                        F(requests, null, size, url2, k0Var, zT);
                        url = url2;
                        OutputStream outputStream2 = bufferedOutputStream;
                        try {
                            l0Var = new l0(outputStream2, requests, k0Var.e(), k0Var.d());
                            zT = zT;
                            size = size;
                            e0Var = requests;
                        } catch (Throwable th3) {
                            th = th3;
                            outputStream = outputStream2;
                            th = th;
                            if (outputStream == null) {
                                throw th;
                            }
                            outputStream.close();
                            throw th;
                        }
                    } else {
                        url = url2;
                        l0Var = bufferedOutputStream;
                        e0Var = requests;
                    }
                    try {
                        F(e0Var, m0Var, size, url, l0Var, zT);
                        l0Var.close();
                        m0Var.e();
                    } catch (Throwable th4) {
                        th = th4;
                        outputStream = l0Var;
                        th = th;
                        if (outputStream == null) {
                            throw th;
                        }
                        outputStream.close();
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    outputStream = bufferedOutputStream;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }

        public final HttpURLConnection N(e0 requests) throws Throwable {
            kotlin.jvm.internal.k.f(requests, "requests");
            O(requests);
            try {
                HttpURLConnection httpURLConnectionG = null;
                try {
                    httpURLConnectionG = g(requests.size() == 1 ? new URL(requests.get(0).x()) : new URL(s0.h()));
                    L(requests, httpURLConnectionG);
                    return httpURLConnectionG;
                } catch (IOException e10) {
                    w0.r(httpURLConnectionG);
                    throw new FacebookException("could not construct request body", e10);
                } catch (JSONException e11) {
                    w0.r(httpURLConnectionG);
                    throw new FacebookException("could not construct request body", e11);
                }
            } catch (MalformedURLException e12) {
                throw new FacebookException("could not construct URL for request", e12);
            }
        }

        public final void O(e0 requests) {
            kotlin.jvm.internal.k.f(requests, "requests");
            Iterator<E> it = requests.iterator();
            while (it.hasNext()) {
                GraphRequest graphRequest = (GraphRequest) it.next();
                if (HttpMethod.GET == graphRequest.t() && w0.e0(graphRequest.u().getString("fields"))) {
                    com.facebook.internal.m0.a aVar = com.facebook.internal.m0.f8180e;
                    LoggingBehavior loggingBehavior = LoggingBehavior.DEVELOPER_ERRORS;
                    StringBuilder sb = new StringBuilder();
                    sb.append("GET requests for /");
                    String strR = graphRequest.r();
                    if (strR == null) {
                        strR = "";
                    }
                    sb.append(strR);
                    sb.append(" should contain an explicit \"fields\" parameter.");
                    aVar.a(loggingBehavior, 5, "Request", sb.toString());
                }
            }
        }

        public final f0 h(GraphRequest request) {
            kotlin.jvm.internal.k.f(request, "request");
            List listK = k(request);
            if (listK.size() == 1) {
                return (f0) listK.get(0);
            }
            throw new FacebookException("invalid state: expected a single response");
        }

        public final List i(e0 requests) throws Throwable {
            Exception exc;
            HttpURLConnection httpURLConnectionN;
            List listO;
            kotlin.jvm.internal.k.f(requests, "requests");
            x0.l(requests, "requests");
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnectionN = N(requests);
                exc = null;
            } catch (Exception e10) {
                exc = e10;
                httpURLConnectionN = null;
            } catch (Throwable th) {
                th = th;
                w0.r(httpURLConnection);
                throw th;
            }
            try {
                if (httpURLConnectionN != null) {
                    listO = o(httpURLConnectionN, requests);
                } else {
                    List listA = f0.f7847i.a(requests.t(), null, new FacebookException(exc));
                    G(requests, listA);
                    listO = listA;
                }
                w0.r(httpURLConnectionN);
                return listO;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnectionN;
                w0.r(httpURLConnection);
                throw th;
            }
        }

        public final List j(Collection requests) {
            kotlin.jvm.internal.k.f(requests, "requests");
            return i(new e0(requests));
        }

        public final List k(GraphRequest... requests) {
            kotlin.jvm.internal.k.f(requests, "requests");
            return j(kotlin.collections.e.S(requests));
        }

        public final d0 l(e0 requests) {
            kotlin.jvm.internal.k.f(requests, "requests");
            x0.l(requests, "requests");
            d0 d0Var = new d0(requests);
            d0Var.executeOnExecutor(z.w(), new Void[0]);
            return d0Var;
        }

        public final d0 m(Collection requests) {
            kotlin.jvm.internal.k.f(requests, "requests");
            return l(new e0(requests));
        }

        public final d0 n(GraphRequest... requests) {
            kotlin.jvm.internal.k.f(requests, "requests");
            return m(kotlin.collections.e.S(requests));
        }

        public final List o(HttpURLConnection connection, e0 requests) {
            kotlin.jvm.internal.k.f(connection, "connection");
            kotlin.jvm.internal.k.f(requests, "requests");
            List listF = f0.f7847i.f(connection, requests);
            w0.r(connection);
            int size = requests.size();
            if (size == listF.size()) {
                G(requests, listF);
                j.f8294f.e().l();
                return listF;
            }
            kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
            String str = String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(listF.size()), Integer.valueOf(size)}, 2));
            kotlin.jvm.internal.k.e(str, "format(locale, format, *args)");
            throw new FacebookException(str);
        }

        public final GraphRequest x(AccessToken accessToken, String str, b bVar) {
            return new GraphRequest(accessToken, str, null, null, bVar, null, 32, null);
        }

        public final GraphRequest y(AccessToken accessToken, final d dVar) {
            return new GraphRequest(accessToken, "me", null, null, new b(dVar) { // from class: com.facebook.b0
                @Override // com.facebook.GraphRequest.b
                public final void a(f0 f0Var) {
                    GraphRequest.c.z(null, f0Var);
                }
            }, null, 32, null);
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface d {
        void a(JSONObject jSONObject, f0 f0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface e {
        void a(String str, String str2);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutputStream f7271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.facebook.internal.m0 f7272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f7273c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f7274d;

        public f(OutputStream outputStream, com.facebook.internal.m0 m0Var, boolean z10) {
            kotlin.jvm.internal.k.f(outputStream, "outputStream");
            this.f7271a = outputStream;
            this.f7272b = m0Var;
            this.f7273c = true;
            this.f7274d = z10;
        }

        private final RuntimeException b() {
            return new IllegalArgumentException("value is not a supported type.");
        }

        @Override // com.facebook.GraphRequest.e
        public void a(String key, String value) throws IOException {
            kotlin.jvm.internal.k.f(key, "key");
            kotlin.jvm.internal.k.f(value, "value");
            f(key, null, null);
            i("%s", value);
            k();
            com.facebook.internal.m0 m0Var = this.f7272b;
            if (m0Var != null) {
                m0Var.d("    " + key, value);
            }
        }

        public final void c(String format, Object... args) throws IOException {
            kotlin.jvm.internal.k.f(format, "format");
            kotlin.jvm.internal.k.f(args, "args");
            if (this.f7274d) {
                OutputStream outputStream = this.f7271a;
                kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                Locale locale = Locale.US;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                kotlin.jvm.internal.k.e(str, "format(locale, format, *args)");
                String strEncode = URLEncoder.encode(str, "UTF-8");
                kotlin.jvm.internal.k.e(strEncode, "encode(String.format(Loc… format, *args), \"UTF-8\")");
                byte[] bytes = strEncode.getBytes(u8.a.f17662b);
                kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            if (this.f7273c) {
                OutputStream outputStream2 = this.f7271a;
                Charset charset = u8.a.f17662b;
                byte[] bytes2 = "--".getBytes(charset);
                kotlin.jvm.internal.k.e(bytes2, "this as java.lang.String).getBytes(charset)");
                outputStream2.write(bytes2);
                OutputStream outputStream3 = this.f7271a;
                byte[] bytes3 = GraphRequest.f7249p.getBytes(charset);
                kotlin.jvm.internal.k.e(bytes3, "this as java.lang.String).getBytes(charset)");
                outputStream3.write(bytes3);
                OutputStream outputStream4 = this.f7271a;
                byte[] bytes4 = "\r\n".getBytes(charset);
                kotlin.jvm.internal.k.e(bytes4, "this as java.lang.String).getBytes(charset)");
                outputStream4.write(bytes4);
                this.f7273c = false;
            }
            OutputStream outputStream5 = this.f7271a;
            kotlin.jvm.internal.o oVar2 = kotlin.jvm.internal.o.f15013a;
            Object[] objArrCopyOf2 = Arrays.copyOf(args, args.length);
            String str2 = String.format(format, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
            kotlin.jvm.internal.k.e(str2, "format(format, *args)");
            byte[] bytes5 = str2.getBytes(u8.a.f17662b);
            kotlin.jvm.internal.k.e(bytes5, "this as java.lang.String).getBytes(charset)");
            outputStream5.write(bytes5);
        }

        public final void d(String key, Bitmap bitmap) throws IOException {
            kotlin.jvm.internal.k.f(key, "key");
            kotlin.jvm.internal.k.f(bitmap, "bitmap");
            f(key, key, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, this.f7271a);
            i("", new Object[0]);
            k();
            com.facebook.internal.m0 m0Var = this.f7272b;
            if (m0Var != null) {
                m0Var.d("    " + key, "<Image>");
            }
        }

        public final void e(String key, byte[] bytes) throws IOException {
            kotlin.jvm.internal.k.f(key, "key");
            kotlin.jvm.internal.k.f(bytes, "bytes");
            f(key, key, "content/unknown");
            this.f7271a.write(bytes);
            i("", new Object[0]);
            k();
            com.facebook.internal.m0 m0Var = this.f7272b;
            if (m0Var != null) {
                kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                String str = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bytes.length)}, 1));
                kotlin.jvm.internal.k.e(str, "format(locale, format, *args)");
                m0Var.d("    " + key, str);
            }
        }

        public final void f(String str, String str2, String str3) throws IOException {
            if (this.f7274d) {
                OutputStream outputStream = this.f7271a;
                kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                String str4 = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1));
                kotlin.jvm.internal.k.e(str4, "format(format, *args)");
                byte[] bytes = str4.getBytes(u8.a.f17662b);
                kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            c("Content-Disposition: form-data; name=\"%s\"", str);
            if (str2 != null) {
                c("; filename=\"%s\"", str2);
            }
            i("", new Object[0]);
            if (str3 != null) {
                i("%s: %s", "Content-Type", str3);
            }
            i("", new Object[0]);
        }

        public final void g(String key, Uri contentUri, String str) throws IOException {
            int iQ;
            kotlin.jvm.internal.k.f(key, "key");
            kotlin.jvm.internal.k.f(contentUri, "contentUri");
            if (str == null) {
                str = "content/unknown";
            }
            f(key, key, str);
            if (this.f7271a instanceof k0) {
                ((k0) this.f7271a).b(w0.A(contentUri));
                iQ = 0;
            } else {
                iQ = w0.q(z.m().getContentResolver().openInputStream(contentUri), this.f7271a);
            }
            i("", new Object[0]);
            k();
            com.facebook.internal.m0 m0Var = this.f7272b;
            if (m0Var != null) {
                kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iQ)}, 1));
                kotlin.jvm.internal.k.e(str2, "format(locale, format, *args)");
                m0Var.d("    " + key, str2);
            }
        }

        public final void h(String key, ParcelFileDescriptor descriptor, String str) throws IOException {
            int iQ;
            kotlin.jvm.internal.k.f(key, "key");
            kotlin.jvm.internal.k.f(descriptor, "descriptor");
            if (str == null) {
                str = "content/unknown";
            }
            f(key, key, str);
            OutputStream outputStream = this.f7271a;
            if (outputStream instanceof k0) {
                ((k0) outputStream).b(descriptor.getStatSize());
                iQ = 0;
            } else {
                iQ = w0.q(new ParcelFileDescriptor.AutoCloseInputStream(descriptor), this.f7271a);
            }
            i("", new Object[0]);
            k();
            com.facebook.internal.m0 m0Var = this.f7272b;
            if (m0Var != null) {
                kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iQ)}, 1));
                kotlin.jvm.internal.k.e(str2, "format(locale, format, *args)");
                m0Var.d("    " + key, str2);
            }
        }

        public final void i(String format, Object... args) throws IOException {
            kotlin.jvm.internal.k.f(format, "format");
            kotlin.jvm.internal.k.f(args, "args");
            c(format, Arrays.copyOf(args, args.length));
            if (this.f7274d) {
                return;
            }
            c("\r\n", new Object[0]);
        }

        public final void j(String key, Object obj, GraphRequest graphRequest) throws IOException {
            kotlin.jvm.internal.k.f(key, "key");
            Closeable closeable = this.f7271a;
            if (closeable instanceof m0) {
                kotlin.jvm.internal.k.d(closeable, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
                ((m0) closeable).a(graphRequest);
            }
            c cVar = GraphRequest.f7247n;
            if (cVar.w(obj)) {
                a(key, cVar.C(obj));
                return;
            }
            if (obj instanceof Bitmap) {
                d(key, (Bitmap) obj);
                return;
            }
            if (obj instanceof byte[]) {
                e(key, (byte[]) obj);
                return;
            }
            if (obj instanceof Uri) {
                g(key, (Uri) obj, null);
                return;
            }
            if (obj instanceof ParcelFileDescriptor) {
                h(key, (ParcelFileDescriptor) obj, null);
                return;
            }
            if (!(obj instanceof ParcelableResourceWithMimeType)) {
                throw b();
            }
            ParcelableResourceWithMimeType parcelableResourceWithMimeType = (ParcelableResourceWithMimeType) obj;
            Parcelable parcelableB = parcelableResourceWithMimeType.b();
            String strA = parcelableResourceWithMimeType.a();
            if (parcelableB instanceof ParcelFileDescriptor) {
                h(key, (ParcelFileDescriptor) parcelableB, strA);
            } else {
                if (!(parcelableB instanceof Uri)) {
                    throw b();
                }
                g(key, (Uri) parcelableB, strA);
            }
        }

        public final void k() throws IOException {
            if (!this.f7274d) {
                i("--%s", GraphRequest.f7249p);
                return;
            }
            OutputStream outputStream = this.f7271a;
            byte[] bytes = "&".getBytes(u8.a.f17662b);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
        }

        public final void l(String key, JSONArray requestJsonArray, Collection requests) throws JSONException, IOException {
            kotlin.jvm.internal.k.f(key, "key");
            kotlin.jvm.internal.k.f(requestJsonArray, "requestJsonArray");
            kotlin.jvm.internal.k.f(requests, "requests");
            Closeable closeable = this.f7271a;
            if (!(closeable instanceof m0)) {
                String string = requestJsonArray.toString();
                kotlin.jvm.internal.k.e(string, "requestJsonArray.toString()");
                a(key, string);
                return;
            }
            kotlin.jvm.internal.k.d(closeable, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
            m0 m0Var = (m0) closeable;
            f(key, null, null);
            c("[", new Object[0]);
            Iterator it = requests.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                int i11 = i10 + 1;
                GraphRequest graphRequest = (GraphRequest) it.next();
                JSONObject jSONObject = requestJsonArray.getJSONObject(i10);
                m0Var.a(graphRequest);
                if (i10 > 0) {
                    c(",%s", jSONObject.toString());
                } else {
                    c("%s", jSONObject.toString());
                }
                i10 = i11;
            }
            c("]", new Object[0]);
            com.facebook.internal.m0 m0Var2 = this.f7272b;
            if (m0Var2 != null) {
                String string2 = requestJsonArray.toString();
                kotlin.jvm.internal.k.e(string2, "requestJsonArray.toString()");
                m0Var2.d("    " + key, string2);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f7275a;

        g(ArrayList arrayList) {
            this.f7275a = arrayList;
        }

        @Override // com.facebook.GraphRequest.e
        public void a(String key, String value) {
            kotlin.jvm.internal.k.f(key, "key");
            kotlin.jvm.internal.k.f(value, "value");
            ArrayList arrayList = this.f7275a;
            kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
            String str = String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{key, URLEncoder.encode(value, "UTF-8")}, 2));
            kotlin.jvm.internal.k.e(str, "format(locale, format, *args)");
            arrayList.add(str);
        }
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        kotlin.jvm.internal.k.e(charArray, "this as java.lang.String).toCharArray()");
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        for (int i10 = 0; i10 < iNextInt; i10++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "buffer.toString()");
        f7249p = string;
        f7251r = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public /* synthetic */ GraphRequest(AccessToken accessToken, String str, Bundle bundle, HttpMethod httpMethod, b bVar, String str2, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? null : accessToken, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : bundle, (i10 & 8) != 0 ? null : httpMethod, (i10 & 16) != 0 ? null : bVar, (i10 & 32) != 0 ? null : str2);
    }

    private final boolean A() {
        if (kotlin.jvm.internal.k.a(z.A(), "instagram.com")) {
            return !z();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(JSONArray jSONArray, Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f7256d;
        if (str != null) {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, str);
            jSONObject.put("omit_response_on_success", this.f7258f);
        }
        String str2 = this.f7257e;
        if (str2 != null) {
            jSONObject.put("depends_on", str2);
        }
        String strV = v();
        jSONObject.put("relative_url", strV);
        jSONObject.put(FirebaseAnalytics.Param.METHOD, this.f7263k);
        AccessToken accessToken = this.f7253a;
        if (accessToken != null) {
            com.facebook.internal.m0.f8180e.d(accessToken.l());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f7259g.keySet().iterator();
        while (it.hasNext()) {
            Object obj = this.f7259g.get(it.next());
            if (f7247n.v(obj)) {
                kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                String str3 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(map.size())}, 2));
                kotlin.jvm.internal.k.e(str3, "format(locale, format, *args)");
                arrayList.add(str3);
                map.put(str3, new a(this, obj));
            }
        }
        if (!arrayList.isEmpty()) {
            jSONObject.put("attached_files", TextUtils.join(",", arrayList));
        }
        JSONObject jSONObject2 = this.f7255c;
        if (jSONObject2 != null) {
            ArrayList arrayList2 = new ArrayList();
            f7247n.D(jSONObject2, strV, new g(arrayList2));
            jSONObject.put("body", TextUtils.join("&", arrayList2));
        }
        jSONArray.put(jSONObject);
    }

    private final boolean I() {
        String strN = n();
        boolean zR = strN != null ? kotlin.text.f.R(strN, "|", false, 2, null) : false;
        if (strN == null || !kotlin.text.f.L(strN, "IG", false, 2, null) || zR || !z()) {
            return (A() || zR) ? false : true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(b bVar, f0 response) {
        kotlin.jvm.internal.k.f(response, "response");
        JSONObject jSONObjectC = response.c();
        JSONObject jSONObjectOptJSONObject = jSONObjectC != null ? jSONObjectC.optJSONObject("__debug__") : null;
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("messages") : null;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("message") : null;
                String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("type") : null;
                String strOptString3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("link") : null;
                if (strOptString != null && strOptString2 != null) {
                    LoggingBehavior loggingBehavior = LoggingBehavior.GRAPH_API_DEBUG_INFO;
                    if (kotlin.jvm.internal.k.a(strOptString2, "warning")) {
                        loggingBehavior = LoggingBehavior.GRAPH_API_DEBUG_WARNING;
                    }
                    if (!w0.e0(strOptString3)) {
                        strOptString = strOptString + " Link: " + strOptString3;
                    }
                    com.facebook.internal.m0.a aVar = com.facebook.internal.m0.f8180e;
                    String TAG = f7248o;
                    kotlin.jvm.internal.k.e(TAG, "TAG");
                    aVar.b(loggingBehavior, TAG, strOptString);
                }
            }
        }
        if (bVar != null) {
            bVar.a(response);
        }
    }

    private final void i() {
        Bundle bundle = this.f7259g;
        if (I()) {
            bundle.putString("access_token", p());
        } else {
            String strN = n();
            if (strN != null) {
                bundle.putString("access_token", strN);
            }
        }
        if (!bundle.containsKey("access_token")) {
            w0.e0(z.u());
        }
        bundle.putString("sdk", "android");
        bundle.putString("format", "json");
        if (z.N(LoggingBehavior.GRAPH_API_DEBUG_INFO)) {
            bundle.putString("debug", "info");
        } else if (z.N(LoggingBehavior.GRAPH_API_DEBUG_WARNING)) {
            bundle.putString("debug", "warning");
        }
    }

    private final String j(String str, boolean z10) {
        if (!z10 && this.f7263k == HttpMethod.POST) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.f7259g.keySet()) {
            Object obj = this.f7259g.get(str2);
            if (obj == null) {
                obj = "";
            }
            c cVar = f7247n;
            if (cVar.w(obj)) {
                builderBuildUpon.appendQueryParameter(str2, cVar.C(obj).toString());
            } else if (this.f7263k != HttpMethod.GET) {
                kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                String str3 = String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1));
                kotlin.jvm.internal.k.e(str3, "format(locale, format, *args)");
                throw new IllegalArgumentException(str3);
            }
        }
        String string = builderBuildUpon.toString();
        kotlin.jvm.internal.k.e(string, "uriBuilder.toString()");
        return string;
    }

    private final String n() {
        AccessToken accessToken = this.f7253a;
        if (accessToken != null) {
            if (!this.f7259g.containsKey("access_token")) {
                String strL = accessToken.l();
                com.facebook.internal.m0.f8180e.d(strL);
                return strL;
            }
        } else if (!this.f7259g.containsKey("access_token")) {
            return p();
        }
        return this.f7259g.getString("access_token");
    }

    private final String p() {
        String strN = z.n();
        String strU = z.u();
        if (strN.length() <= 0 || strU.length() <= 0) {
            w0.l0(f7248o, "Warning: Request without access token missing application ID or client token.");
            return null;
        }
        return strN + '|' + strU;
    }

    private final String s() {
        if (f7251r.matcher(this.f7254b).matches()) {
            return this.f7254b;
        }
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f7261i, this.f7254b}, 2));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    private final String y(String str) {
        if (!A()) {
            str = s0.f();
        }
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{str, s()}, 2));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        return str2;
    }

    private final boolean z() {
        if (this.f7254b == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("^/?");
        sb.append(z.n());
        sb.append("/?.*");
        return this.f7264l || Pattern.matches(sb.toString(), this.f7254b) || Pattern.matches("^/?app/?.*", this.f7254b);
    }

    public final void C(final b bVar) {
        if (z.N(LoggingBehavior.GRAPH_API_DEBUG_INFO) || z.N(LoggingBehavior.GRAPH_API_DEBUG_WARNING)) {
            this.f7262j = new b() { // from class: com.facebook.a0
                @Override // com.facebook.GraphRequest.b
                public final void a(f0 f0Var) {
                    GraphRequest.b(bVar, f0Var);
                }
            };
        } else {
            this.f7262j = bVar;
        }
    }

    public final void D(boolean z10) {
        this.f7264l = z10;
    }

    public final void E(JSONObject jSONObject) {
        this.f7255c = jSONObject;
    }

    public final void F(HttpMethod httpMethod) {
        if (this.f7265m != null && httpMethod != HttpMethod.GET) {
            throw new FacebookException("Can't change HTTP method on request with overridden URL.");
        }
        if (httpMethod == null) {
            httpMethod = HttpMethod.GET;
        }
        this.f7263k = httpMethod;
    }

    public final void G(Bundle bundle) {
        kotlin.jvm.internal.k.f(bundle, "<set-?>");
        this.f7259g = bundle;
    }

    public final void H(Object obj) {
        this.f7260h = obj;
    }

    public final f0 k() {
        return f7247n.h(this);
    }

    public final d0 l() {
        return f7247n.n(this);
    }

    public final AccessToken m() {
        return this.f7253a;
    }

    public final b o() {
        return this.f7262j;
    }

    public final JSONObject q() {
        return this.f7255c;
    }

    public final String r() {
        return this.f7254b;
    }

    public final HttpMethod t() {
        return this.f7263k;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{Request: ");
        sb.append(" accessToken: ");
        Object obj = this.f7253a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.f7254b);
        sb.append(", graphObject: ");
        sb.append(this.f7255c);
        sb.append(", httpMethod: ");
        sb.append(this.f7263k);
        sb.append(", parameters: ");
        sb.append(this.f7259g);
        sb.append("}");
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return string;
    }

    public final Bundle u() {
        return this.f7259g;
    }

    public final String v() {
        if (this.f7265m != null) {
            throw new FacebookException("Can't override URL for a batch request");
        }
        String strY = y(s0.h());
        i();
        Uri uri = Uri.parse(j(strY, true));
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        String str = String.format("%s?%s", Arrays.copyOf(new Object[]{uri.getPath(), uri.getQuery()}, 2));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    public final Object w() {
        return this.f7260h;
    }

    public final String x() {
        String str = this.f7265m;
        if (str != null) {
            return String.valueOf(str);
        }
        String str2 = this.f7254b;
        String strY = y((this.f7263k == HttpMethod.POST && str2 != null && kotlin.text.f.z(str2, "/videos", false, 2, null)) ? s0.j() : s0.i(z.A()));
        i();
        return j(strY, false);
    }

    public GraphRequest(AccessToken accessToken, String str, Bundle bundle, HttpMethod httpMethod, b bVar, String str2) {
        this.f7258f = true;
        this.f7253a = accessToken;
        this.f7254b = str;
        this.f7261i = str2;
        C(bVar);
        F(httpMethod);
        if (bundle != null) {
            this.f7259g = new Bundle(bundle);
        } else {
            this.f7259g = new Bundle();
        }
        if (this.f7261i == null) {
            this.f7261i = z.z();
        }
    }
}
