package com.facebook;

import com.facebook.internal.w0;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f7847i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f7848j = f0.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GraphRequest f7849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpURLConnection f7850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JSONObject f7852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JSONArray f7853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FacebookRequestError f7854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSONObject f7855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JSONArray f7856h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final f0 b(GraphRequest graphRequest, HttpURLConnection httpURLConnection, Object NULL, Object obj) throws JSONException {
            if (NULL instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) NULL;
                FacebookRequestError facebookRequestErrorA = FacebookRequestError.f7223s.a(jSONObject, obj, httpURLConnection);
                if (facebookRequestErrorA != null) {
                    String unused = f0.f7848j;
                    facebookRequestErrorA.toString();
                    if (facebookRequestErrorA.b() == 190 && w0.a0(graphRequest.m())) {
                        if (facebookRequestErrorA.g() != 493) {
                            AccessToken.f7130p.i(null);
                        } else {
                            AccessToken.c cVar = AccessToken.f7130p;
                            AccessToken accessTokenE = cVar.e();
                            if (accessTokenE != null && !accessTokenE.n()) {
                                cVar.d();
                            }
                        }
                    }
                    return new f0(graphRequest, httpURLConnection, facebookRequestErrorA);
                }
                Object objP = w0.P(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                if (objP instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) objP;
                    return new f0(graphRequest, httpURLConnection, jSONObject2.toString(), jSONObject2);
                }
                if (objP instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objP;
                    return new f0(graphRequest, httpURLConnection, jSONArray.toString(), jSONArray);
                }
                NULL = JSONObject.NULL;
                kotlin.jvm.internal.k.e(NULL, "NULL");
            }
            if (NULL == JSONObject.NULL) {
                return new f0(graphRequest, httpURLConnection, NULL.toString(), (JSONObject) null);
            }
            throw new FacebookException("Got unexpected object type in response, class: " + NULL.getClass().getSimpleName());
        }

        private final List c(HttpURLConnection httpURLConnection, List list, Object obj) {
            Object obj2;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            if (size == 1) {
                GraphRequest graphRequest = (GraphRequest) list.get(0);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("body", obj);
                    jSONObject.put("code", httpURLConnection != null ? httpURLConnection.getResponseCode() : 200);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    obj2 = jSONArray;
                } catch (IOException e10) {
                    arrayList.add(new f0(graphRequest, httpURLConnection, new FacebookRequestError(httpURLConnection, e10)));
                    obj2 = obj;
                } catch (JSONException e11) {
                    arrayList.add(new f0(graphRequest, httpURLConnection, new FacebookRequestError(httpURLConnection, e11)));
                    obj2 = obj;
                }
            } else {
                obj2 = obj;
            }
            if (obj2 instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj2;
                if (jSONArray2.length() == size) {
                    int length = jSONArray2.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        GraphRequest graphRequest2 = (GraphRequest) list.get(i10);
                        try {
                            Object obj3 = ((JSONArray) obj2).get(i10);
                            kotlin.jvm.internal.k.e(obj3, "obj");
                            arrayList.add(b(graphRequest2, httpURLConnection, obj3, obj));
                        } catch (FacebookException e12) {
                            arrayList.add(new f0(graphRequest2, httpURLConnection, new FacebookRequestError(httpURLConnection, e12)));
                        } catch (JSONException e13) {
                            arrayList.add(new f0(graphRequest2, httpURLConnection, new FacebookRequestError(httpURLConnection, e13)));
                        }
                    }
                    return arrayList;
                }
            }
            throw new FacebookException("Unexpected number of results");
        }

        public final List a(List requests, HttpURLConnection httpURLConnection, FacebookException facebookException) {
            kotlin.jvm.internal.k.f(requests, "requests");
            ArrayList arrayList = new ArrayList(kotlin.collections.k.w(requests, 10));
            Iterator it = requests.iterator();
            while (it.hasNext()) {
                arrayList.add(new f0((GraphRequest) it.next(), httpURLConnection, new FacebookRequestError(httpURLConnection, facebookException)));
            }
            return arrayList;
        }

        public final List d(InputStream inputStream, HttpURLConnection httpURLConnection, e0 requests) {
            kotlin.jvm.internal.k.f(requests, "requests");
            String strV0 = w0.v0(inputStream);
            com.facebook.internal.m0.f8180e.c(LoggingBehavior.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(strV0.length()), strV0);
            return e(strV0, httpURLConnection, requests);
        }

        public final List e(String responseString, HttpURLConnection httpURLConnection, e0 requests) throws JSONException {
            kotlin.jvm.internal.k.f(responseString, "responseString");
            kotlin.jvm.internal.k.f(requests, "requests");
            Object resultObject = new JSONTokener(responseString).nextValue();
            kotlin.jvm.internal.k.e(resultObject, "resultObject");
            List listC = c(httpURLConnection, requests, resultObject);
            com.facebook.internal.m0.f8180e.c(LoggingBehavior.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", requests.s(), Integer.valueOf(responseString.length()), listC);
            return listC;
        }

        public final List f(HttpURLConnection connection, e0 requests) {
            List listA;
            kotlin.jvm.internal.k.f(connection, "connection");
            kotlin.jvm.internal.k.f(requests, "requests");
            try {
                try {
                    try {
                        if (!z.K()) {
                            String unused = f0.f7848j;
                            throw new FacebookException("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                        }
                        InputStream errorStream = connection.getResponseCode() >= 400 ? connection.getErrorStream() : connection.getInputStream();
                        List listD = d(errorStream, connection, requests);
                        w0.j(errorStream);
                        return listD;
                    } catch (FacebookException e10) {
                        com.facebook.internal.m0.f8180e.c(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", e10);
                        listA = a(requests, connection, e10);
                        w0.j(null);
                        return listA;
                    }
                } catch (Exception e11) {
                    com.facebook.internal.m0.f8180e.c(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", e11);
                    listA = a(requests, connection, new FacebookException(e11));
                    w0.j(null);
                    return listA;
                }
            } catch (Throwable th) {
                w0.j(null);
                throw th;
            }
        }

        private a() {
        }
    }

    public f0(GraphRequest request, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject, JSONArray jSONArray, FacebookRequestError facebookRequestError) {
        kotlin.jvm.internal.k.f(request, "request");
        this.f7849a = request;
        this.f7850b = httpURLConnection;
        this.f7851c = str;
        this.f7852d = jSONObject;
        this.f7853e = jSONArray;
        this.f7854f = facebookRequestError;
        this.f7855g = jSONObject;
        this.f7856h = jSONArray;
    }

    public final FacebookRequestError b() {
        return this.f7854f;
    }

    public final JSONObject c() {
        return this.f7852d;
    }

    public final JSONObject d() {
        return this.f7855g;
    }

    public String toString() {
        String str;
        try {
            kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.f7850b;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200)}, 1));
            kotlin.jvm.internal.k.e(str, "format(locale, format, *args)");
        } catch (IOException unused) {
            str = "unknown";
        }
        String str2 = "{Response:  responseCode: " + str + ", graphObject: " + this.f7852d + ", error: " + this.f7854f + "}";
        kotlin.jvm.internal.k.e(str2, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(GraphRequest request, HttpURLConnection httpURLConnection, String rawResponse, JSONObject jSONObject) {
        this(request, httpURLConnection, rawResponse, jSONObject, null, null);
        kotlin.jvm.internal.k.f(request, "request");
        kotlin.jvm.internal.k.f(rawResponse, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(GraphRequest request, HttpURLConnection httpURLConnection, String rawResponse, JSONArray graphObjects) {
        this(request, httpURLConnection, rawResponse, null, graphObjects, null);
        kotlin.jvm.internal.k.f(request, "request");
        kotlin.jvm.internal.k.f(rawResponse, "rawResponse");
        kotlin.jvm.internal.k.f(graphObjects, "graphObjects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(GraphRequest request, HttpURLConnection httpURLConnection, FacebookRequestError error) {
        this(request, httpURLConnection, null, null, null, error);
        kotlin.jvm.internal.k.f(request, "request");
        kotlin.jvm.internal.k.f(error, "error");
    }
}
