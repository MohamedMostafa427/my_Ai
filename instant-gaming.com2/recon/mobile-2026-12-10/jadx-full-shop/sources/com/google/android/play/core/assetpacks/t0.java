package com.google.android.play.core.assetpacks;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class t0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f11119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.work.f.a f11120c;

    /* synthetic */ t0(String str, Bundle bundle, androidx.work.f.a aVar, y0 y0Var) {
        this.f11118a = str;
        this.f11119b = bundle;
        this.f11120c = aVar;
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final /* synthetic */ void a(String str) {
        u0.a(this, str);
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void b(String str) {
        ArrayList parcelableArrayList = this.f11119b.getParcelableArrayList(str);
        if (parcelableArrayList == null) {
            return;
        }
        String[] strArr = new String[parcelableArrayList.size()];
        for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
            Intent intent = (Intent) parcelableArrayList.get(i10);
            strArr[i10] = (intent == null || intent.getData() == null) ? "" : intent.getData().toString();
        }
        this.f11120c.j(this.f11118a + str + ":intent_data", strArr);
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void c(String str, long j10) {
        Bundle bundle = this.f11119b;
        this.f11120c.h(this.f11118a.concat(str), bundle.getLong(str, j10));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void d(String str) {
        Bundle bundle = this.f11119b;
        this.f11120c.g(this.f11118a.concat(str), bundle.getInt(str));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void e(String str) {
        Bundle bundle = this.f11119b;
        this.f11120c.e(this.f11118a.concat("notification_intent_reconstruct_from_data"), bundle.getBoolean("notification_intent_reconstruct_from_data"));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final List f(String str) {
        ArrayList<String> stringArrayList = this.f11119b.getStringArrayList(str);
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
        this.f11120c.j(this.f11118a.concat(str), strArr);
        return stringArrayList;
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void g(String str) {
        String string = this.f11119b.getString(str);
        if (string == null) {
            return;
        }
        this.f11120c.i(this.f11118a.concat(str), string);
    }
}
