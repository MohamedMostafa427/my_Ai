package com.google.android.play.core.assetpacks;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class t0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f11105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.work.f.a f11106c;

    /* synthetic */ t0(String str, Bundle bundle, androidx.work.f.a aVar, y0 y0Var) {
        this.f11104a = str;
        this.f11105b = bundle;
        this.f11106c = aVar;
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final /* synthetic */ void a(String str) {
        u0.a(this, str);
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void b(String str) {
        ArrayList parcelableArrayList = this.f11105b.getParcelableArrayList(str);
        if (parcelableArrayList == null) {
            return;
        }
        String[] strArr = new String[parcelableArrayList.size()];
        for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
            Intent intent = (Intent) parcelableArrayList.get(i10);
            strArr[i10] = (intent == null || intent.getData() == null) ? "" : intent.getData().toString();
        }
        this.f11106c.j(this.f11104a + str + ":intent_data", strArr);
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void c(String str, long j10) {
        Bundle bundle = this.f11105b;
        this.f11106c.h(this.f11104a.concat(str), bundle.getLong(str, j10));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void d(String str) {
        Bundle bundle = this.f11105b;
        this.f11106c.g(this.f11104a.concat(str), bundle.getInt(str));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void e(String str) {
        Bundle bundle = this.f11105b;
        this.f11106c.e(this.f11104a.concat("notification_intent_reconstruct_from_data"), bundle.getBoolean("notification_intent_reconstruct_from_data"));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final List f(String str) {
        ArrayList<String> stringArrayList = this.f11105b.getStringArrayList(str);
        if (stringArrayList == null) {
            return new ArrayList();
        }
        String[] strArr = new String[stringArrayList.size()];
        for (int i10 = 0; i10 < stringArrayList.size(); i10++) {
            String str2 = stringArrayList.get(i10);
            if (str2 == null) {
                str2 = "";
            }
            strArr[i10] = str2;
        }
        this.f11106c.j(this.f11104a.concat(str), strArr);
        return stringArrayList;
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void g(String str) {
        String string = this.f11105b.getString(str);
        if (string == null) {
            return;
        }
        this.f11106c.i(this.f11104a.concat(str), string);
    }
}
