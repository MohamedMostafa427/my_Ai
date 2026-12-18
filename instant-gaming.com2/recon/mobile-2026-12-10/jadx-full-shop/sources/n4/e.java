package n4;

import com.facebook.GraphRequest;
import com.facebook.f0;
import com.facebook.internal.y0;
import com.facebook.z;
import com.google.firebase.analytics.FirebaseAnalytics;
import j4.i;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f15850a = new e();

    private e() {
    }

    public static final void d() {
        if (z.q()) {
            h();
        }
    }

    public static final File[] e() {
        File fileF = i.f();
        if (fileF == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileF.listFiles(new FilenameFilter() { // from class: n4.d
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return e.f(file, str);
            }
        });
        j.c(fileArrListFiles);
        return fileArrListFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(File file, String name) {
        j.e(name, "name");
        n nVar = n.f15029a;
        String str = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1));
        j.e(str, "format(format, *args)");
        return new Regex(str).c(name);
    }

    public static final void g(String str) {
        try {
            new a(str).e();
        } catch (Exception unused) {
        }
    }

    public static final void h() {
        if (y0.b0()) {
            return;
        }
        File[] fileArrE = e();
        final ArrayList arrayList = new ArrayList();
        for (File file : fileArrE) {
            a aVar = new a(file);
            if (aVar.d()) {
                arrayList.add(aVar);
            }
        }
        k.y(arrayList, new Comparator() { // from class: n4.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e.i((a) obj, (a) obj2);
            }
        });
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < arrayList.size() && i10 < 1000; i10++) {
            jSONArray.put(arrayList.get(i10));
        }
        i.s("error_reports", jSONArray, new GraphRequest.b() { // from class: n4.c
            @Override // com.facebook.GraphRequest.b
            public final void a(f0 f0Var) {
                e.j(arrayList, f0Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(a aVar, a o10) {
        j.e(o10, "o2");
        return aVar.b(o10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ArrayList validReports, f0 response) {
        JSONObject jSONObjectD;
        j.f(validReports, "$validReports");
        j.f(response, "response");
        try {
            if (response.b() == null && (jSONObjectD = response.d()) != null && jSONObjectD.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                int size = validReports.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = validReports.get(i10);
                    i10++;
                    ((a) obj).a();
                }
            }
        } catch (JSONException unused) {
        }
    }
}
