package com.facebook.appevents.cloudbridge;

import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import com.facebook.internal.n0;
import com.facebook.internal.y0;
import com.google.firebase.messaging.Constants;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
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
import kotlin.collections.k;
import kotlin.collections.w;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.o;
import kotlin.text.f;
import m8.p;
import org.json.JSONArray;
import org.json.JSONObject;
import z7.g;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AppEventsConversionsAPITransformerWebRequests {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AppEventsConversionsAPITransformerWebRequests f7402a = new AppEventsConversionsAPITransformerWebRequests();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashSet f7403b = c0.f(200, 202);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashSet f7404c = c0.f(503, 504, 429);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f7405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static List f7406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f7407f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f7409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f7410c;

        public a(String datasetID, String cloudBridgeURL, String accessKey) {
            j.f(datasetID, "datasetID");
            j.f(cloudBridgeURL, "cloudBridgeURL");
            j.f(accessKey, "accessKey");
            this.f7408a = datasetID;
            this.f7409b = cloudBridgeURL;
            this.f7410c = accessKey;
        }

        public final String a() {
            return this.f7410c;
        }

        public final String b() {
            return this.f7409b;
        }

        public final String c() {
            return this.f7408a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return j.a(this.f7408a, aVar.f7408a) && j.a(this.f7409b, aVar.f7409b) && j.a(this.f7410c, aVar.f7410c);
        }

        public int hashCode() {
            return (((this.f7408a.hashCode() * 31) + this.f7409b.hashCode()) * 31) + this.f7410c.hashCode();
        }

        public String toString() {
            return "CloudBridgeCredentials(datasetID=" + this.f7408a + ", cloudBridgeURL=" + this.f7409b + ", accessKey=" + this.f7410c + ')';
        }
    }

    private AppEventsConversionsAPITransformerWebRequests() {
    }

    public static final void d(String datasetID, String url, String accessKey) {
        j.f(datasetID, "datasetID");
        j.f(url, "url");
        j.f(accessKey, "accessKey");
        AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests = f7402a;
        appEventsConversionsAPITransformerWebRequests.i(new a(datasetID, url, accessKey));
        appEventsConversionsAPITransformerWebRequests.j(new ArrayList());
    }

    private final List k(GraphRequest graphRequest) {
        JSONObject jSONObjectQ = graphRequest.q();
        if (jSONObjectQ == null) {
            return null;
        }
        Map mapT = w.t(y0.o(jSONObjectQ));
        Object objW = graphRequest.w();
        j.d(objW, "null cannot be cast to non-null type kotlin.Any");
        mapT.put("custom_events", objW);
        StringBuilder sb = new StringBuilder();
        for (String str : mapT.keySet()) {
            sb.append(str);
            sb.append(" : ");
            sb.append(mapT.get(str));
            sb.append(System.getProperty("line.separator"));
        }
        n0.f8195e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb);
        return AppEventsConversionsAPITransformer.f7381a.e(mapT);
    }

    public static final void l(final GraphRequest request) {
        j.f(request, "request");
        y0.E0(new Runnable() { // from class: com.facebook.appevents.cloudbridge.c
            @Override // java.lang.Runnable
            public final void run() {
                AppEventsConversionsAPITransformerWebRequests.m(request);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(GraphRequest request) {
        j.f(request, "$request");
        String strR = request.r();
        List listB0 = strR != null ? f.B0(strR, new String[]{"/"}, false, 0, 6, null) : null;
        if (listB0 == null || listB0.size() != 2) {
            n0.f8195e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", request);
            return;
        }
        try {
            AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests = f7402a;
            String str = appEventsConversionsAPITransformerWebRequests.e().b() + "/capi/" + appEventsConversionsAPITransformerWebRequests.e().c() + "/events";
            List listK = appEventsConversionsAPITransformerWebRequests.k(request);
            if (listK == null) {
                return;
            }
            appEventsConversionsAPITransformerWebRequests.c(listK);
            int iMin = Math.min(appEventsConversionsAPITransformerWebRequests.f().size(), 10);
            List listE0 = k.e0(appEventsConversionsAPITransformerWebRequests.f(), new r8.f(0, iMin - 1));
            appEventsConversionsAPITransformerWebRequests.f().subList(0, iMin).clear();
            JSONArray jSONArray = new JSONArray((Collection) listE0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, jSONArray);
            linkedHashMap.put("accessKey", appEventsConversionsAPITransformerWebRequests.e().a());
            appEventsConversionsAPITransformerWebRequests.h(str, FirebasePerformance.HttpMethod.POST, new JSONObject(linkedHashMap).toString(), w.f(g.a("Content-Type", "application/json")), 60000, new AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1(listE0));
        } catch (UninitializedPropertyAccessException e10) {
            n0.f8195e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n Credentials not initialized Error when logging: \n%s", e10);
        }
    }

    public final void c(List list) {
        if (list != null) {
            f().addAll(list);
        }
        int iMax = Math.max(0, f().size() - 1000);
        if (iMax > 0) {
            List listH = k.H(f(), iMax);
            j.d(listH, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
            j(o.a(listH));
        }
    }

    public final a e() {
        a aVar = f7405d;
        if (aVar != null) {
            return aVar;
        }
        j.u("credentials");
        return null;
    }

    public final List f() {
        List list = f7406e;
        if (list != null) {
            return list;
        }
        j.u("transformedEvents");
        return null;
    }

    public final void g(Integer num, List processedEvents, int i10) {
        j.f(processedEvents, "processedEvents");
        if (k.F(f7404c, num)) {
            if (f7407f >= i10) {
                f().clear();
                f7407f = 0;
            } else {
                f().addAll(0, processedEvents);
                f7407f++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x011d  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public final void h(String urlStr, String requestMethod, String str, Map map, int i10, p pVar) {
        Set<String> setKeySet;
        j.f(urlStr, "urlStr");
        j.f(requestMethod, "requestMethod");
        try {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(urlStr).openConnection());
            j.d(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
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
            if (f7403b.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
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
                    n0.f8195e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", e.toString());
                    if (pVar != null) {
                        pVar.invoke(null, 503);
                    }
                }
                m mVar = m.f18844a;
                j8.b.a(bufferedReader, null);
            }
            String string = sb.toString();
            j.e(string, "connResponseSB.toString()");
            n0.f8195e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nResponse Received: \n%s\n%s", string, Integer.valueOf(httpURLConnection.getResponseCode()));
            if (pVar != null) {
                pVar.invoke(string, Integer.valueOf(httpURLConnection.getResponseCode()));
            }
        } catch (UnknownHostException e10) {
            n0.f8195e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", e10.toString());
            if (pVar != null) {
                pVar.invoke(null, 503);
            }
        } catch (IOException e11) {
            n0.f8195e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "Send to server failed: \n%s", e11.toString());
        }
    }

    public final void i(a aVar) {
        j.f(aVar, "<set-?>");
        f7405d = aVar;
    }

    public final void j(List list) {
        j.f(list, "<set-?>");
        f7406e = list;
    }
}
