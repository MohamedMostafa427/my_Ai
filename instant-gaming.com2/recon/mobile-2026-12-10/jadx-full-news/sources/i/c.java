package i;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.w;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import r8.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13628a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        public final Intent a(String[] input) {
            k.f(input, "input");
            Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
            k.e(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return intentPutExtra;
        }

        private a() {
        }
    }

    @Override // i.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String[] input) {
        k.f(context, "context");
        k.f(input, "input");
        return f13628a.a(input);
    }

    @Override // i.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public i.a.C0176a b(Context context, String[] input) {
        k.f(context, "context");
        k.f(input, "input");
        if (input.length == 0) {
            return new i.a.C0176a(w.h());
        }
        for (String str : input) {
            if (d0.a.a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(g.b(w.e(input.length), 16));
        for (String str2 : input) {
            Pair pairA = z7.g.a(str2, Boolean.TRUE);
            linkedHashMap.put(pairA.c(), pairA.d());
        }
        return new i.a.C0176a(linkedHashMap);
    }

    @Override // i.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map c(int i10, Intent intent) {
        if (i10 != -1) {
            return w.h();
        }
        if (intent == null) {
            return w.h();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return w.h();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i11 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i11 == 0));
        }
        return w.p(kotlin.collections.k.p0(kotlin.collections.e.C(stringArrayExtra), arrayList));
    }
}
