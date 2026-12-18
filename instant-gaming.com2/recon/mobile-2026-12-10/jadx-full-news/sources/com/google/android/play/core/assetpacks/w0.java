package com.google.android.play.core.assetpacks;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class w0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.f f11145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bundle f11146c = new Bundle();

    /* synthetic */ w0(String str, androidx.work.f fVar, y0 y0Var) {
        this.f11144a = str;
        this.f11145b = fVar;
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final /* synthetic */ void a(String str) {
        u0.a(this, str);
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void b(String str) {
        String[] strArrH = this.f11145b.h(this.f11144a + str + ":intent_data");
        if (strArrH == null) {
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(strArrH.length);
        for (String str2 : strArrH) {
            arrayList.add(str2.isEmpty() ? null : new Intent().setData(Uri.parse(str2)));
        }
        this.f11146c.putParcelableArrayList(str, arrayList);
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void c(String str, long j10) {
        this.f11146c.putLong(str, this.f11145b.f(this.f11144a.concat(str), j10));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void d(String str) {
        this.f11146c.putInt(str, this.f11145b.d(this.f11144a.concat(str), 0));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void e(String str) {
        this.f11146c.putBoolean("notification_intent_reconstruct_from_data", this.f11145b.c(this.f11144a.concat("notification_intent_reconstruct_from_data"), false));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final List f(String str) {
        String[] strArrH = this.f11145b.h(this.f11144a.concat(str));
        if (strArrH == null) {
            return new ArrayList();
        }
        ArrayList<String> arrayList = new ArrayList<>(strArrH.length);
        for (String str2 : strArrH) {
            if (true == str2.isEmpty()) {
                str2 = null;
            }
            arrayList.add(str2);
        }
        this.f11146c.putStringArrayList(str, arrayList);
        return arrayList;
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void g(String str) {
        this.f11146c.putString(str, this.f11145b.g(this.f11144a.concat(str)));
    }
}
