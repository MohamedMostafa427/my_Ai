package com.facebook.appevents.cloudbridge;

import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import com.facebook.internal.m0;
import com.facebook.internal.w0;
import com.google.firebase.messaging.Constants;
import com.google.firebase.perf.FirebasePerformance;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.UninitializedPropertyAccessException;
import kotlin.collections.c0;
import kotlin.collections.w;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.p;
import kotlin.text.f;
import org.json.JSONArray;
import org.json.JSONObject;
import z7.g;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class AppEventsConversionsAPITransformerWebRequests {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AppEventsConversionsAPITransformerWebRequests f7389a = new AppEventsConversionsAPITransformerWebRequests();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashSet f7390b = c0.f(200, 202);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashSet f7391c = c0.f(503, 504, 429);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f7392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static List f7393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f7394f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f7396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f7397c;

        public a(String datasetID, String cloudBridgeURL, String accessKey) {
            k.f(datasetID, "datasetID");
            k.f(cloudBridgeURL, "cloudBridgeURL");
            k.f(accessKey, "accessKey");
            this.f7395a = datasetID;
            this.f7396b = cloudBridgeURL;
            this.f7397c = accessKey;
        }

        public final String a() {
            return this.f7397c;
        }

        public final String b() {
            return this.f7396b;
        }

        public final String c() {
            return this.f7395a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return k.a(this.f7395a, aVar.f7395a) && k.a(this.f7396b, aVar.f7396b) && k.a(this.f7397c, aVar.f7397c);
        }

        public int hashCode() {
            return (((this.f7395a.hashCode() * 31) + this.f7396b.hashCode()) * 31) + this.f7397c.hashCode();
        }

        public String toString() {
            return "CloudBridgeCredentials(datasetID=" + this.f7395a + ", cloudBridgeURL=" + this.f7396b + ", accessKey=" + this.f7397c + ')';
        }
    }

    private AppEventsConversionsAPITransformerWebRequests() {
    }

    public static final void d(String datasetID, String url, String accessKey) {
        k.f(datasetID, "datasetID");
        k.f(url, "url");
        k.f(accessKey, "accessKey");
        AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests = f7389a;
        appEventsConversionsAPITransformerWebRequests.i(new a(datasetID, url, accessKey));
        appEventsConversionsAPITransformerWebRequests.j(new ArrayList());
    }

    private final List k(GraphRequest graphRequest) {
        JSONObject jSONObjectQ = graphRequest.q();
        if (jSONObjectQ == null) {
            return null;
        }
        Map mapT = w.t(w0.o(jSONObjectQ));
        Object objW = graphRequest.w();
        k.d(objW, "null cannot be cast to non-null type kotlin.Any");
        mapT.put("custom_events", objW);
        StringBuilder sb = new StringBuilder();
        for (String str : mapT.keySet()) {
            sb.append(str);
            sb.append(" : ");
            sb.append(mapT.get(str));
            sb.append(System.getProperty("line.separator"));
        }
        m0.f8180e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb);
        return AppEventsConversionsAPITransformer.f7368a.e(mapT);
    }

    public static final void l(final GraphRequest request) {
        k.f(request, "request");
        w0.E0(new Runnable() { // from class: com.facebook.appevents.cloudbridge.c
            @Override // java.lang.Runnable
            public final void run() {
                AppEventsConversionsAPITransformerWebRequests.m(request);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(GraphRequest request) {
        k.f(request, "$request");
        String strR = request.r();
        List listB0 = strR != null ? f.B0(strR, new String[]{"/"}, false, 0, 6, null) : null;
        if (listB0 == null || listB0.size() != 2) {
            m0.f8180e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", request);
            return;
        }
        try {
            AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests = f7389a;
            String str = appEventsConversionsAPITransformerWebRequests.e().b() + "/capi/" + appEventsConversionsAPITransformerWebRequests.e().c() + "/events";
            List listK = appEventsConversionsAPITransformerWebRequests.k(request);
            if (listK == null) {
                return;
            }
            appEventsConversionsAPITransformerWebRequests.c(listK);
            int iMin = Math.min(appEventsConversionsAPITransformerWebRequests.f().size(), 10);
            List listE0 = kotlin.collections.k.e0(appEventsConversionsAPITransformerWebRequests.f(), new r8.f(0, iMin - 1));
            appEventsConversionsAPITransformerWebRequests.f().subList(0, iMin).clear();
            JSONArray jSONArray = new JSONArray((Collection) listE0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, jSONArray);
            linkedHashMap.put("accessKey", appEventsConversionsAPITransformerWebRequests.e().a());
            appEventsConversionsAPITransformerWebRequests.h(str, FirebasePerformance.HttpMethod.POST, new JSONObject(linkedHashMap).toString(), w.f(g.a("Content-Type", "application/json")), 60000, new AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1(listE0));
        } catch (UninitializedPropertyAccessException e10) {
            m0.f8180e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n Credentials not initialized Error when logging: \n%s", e10);
        }
    }

    public final void c(List list) {
        if (list != null) {
            f().addAll(list);
        }
        int iMax = Math.max(0, f().size() - 1000);
        if (iMax > 0) {
            List listH = kotlin.collections.k.H(f(), iMax);
            k.d(listH, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
            j(p.a(listH));
        }
    }

    public final a e() {
        a aVar = f7392d;
        if (aVar != null) {
            return aVar;
        }
        k.u("credentials");
        return null;
    }

    public final List f() {
        List list = f7393e;
        if (list != null) {
            return list;
        }
        k.u("transformedEvents");
        return null;
    }

    public final void g(Integer num, List processedEvents, int i10) {
        k.f(processedEvents, "processedEvents");
        if (kotlin.collections.k.F(f7391c, num)) {
            if (f7394f >= i10) {
                f().clear();
                f7394f = 0;
            } else {
                f().addAll(0, processedEvents);
                f7394f++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public final void h(String urlStr, String requestMethod, String str, Map map, int i10, m8.p pVar) {
        Set<String> setKeySet;
        k.f(urlStr, "urlStr");
        k.f(requestMethod, "requestMethod");
        try {
            URLConnection uRLConnectionOpenConnection = new URL(urlStr).openConnection();
            k.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod(requestMethod);
            if (map != null && (setKeySet = map.keySet()) != null) {
                for (String str2 : setKeySet) {
                    httpURLConnection.setRequestProperty(str2, (String) map.get(str2));
                }
            }
            httpURLConnection.setDoOutput(httpURLConnection.getRequestMethod().equals(FirebasePerformance.HttpMethod.POST) || httpURLConnection.getRequestMethod().equals(FirebasePerformance.HttpMethod.PUT));
            httpURLConnection.setConnectTimeout(i10);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
            bufferedWriter.write(str);
            bufferedWriter.flush();
            bufferedWriter.close();
            bufferedOutputStream.close();
            StringBuilder sb = new StringBuilder();
            if (f7390b.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(line);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            j8.b.a(bufferedReader, th);
                            throw th2;
                        }
                    }
                    m0.f8180e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", e.toString());
                    if (pVar != null) {
                        pVar.invoke(null, 503);
                    }
                }
                m mVar = m.f18828a;
                j8.b.a(bufferedReader, null);
            }
            String string = sb.toString();
            k.e(string, "connResponseSB.toString()");
            m0.f8180e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nResponse Received: \n%s\n%s", string, Integer.valueOf(httpURLConnection.getResponseCode()));
            if (pVar != null) {
                pVar.invoke(string, Integer.valueOf(httpURLConnection.getResponseCode()));
            }
        } catch (UnknownHostException e10) {
            m0.f8180e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", e10.toString());
            if (pVar != null) {
                pVar.invoke(null, 503);
            }
        } catch (IOException e11) {
            m0.f8180e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "Send to server failed: \n%s", e11.toString());
        }
    }

    public final void i(a aVar) {
        k.f(aVar, "<set-?>");
        f7392d = aVar;
    }

    public final void j(List list) {
        k.f(list, "<set-?>");
        f7393e = list;
    }
}
