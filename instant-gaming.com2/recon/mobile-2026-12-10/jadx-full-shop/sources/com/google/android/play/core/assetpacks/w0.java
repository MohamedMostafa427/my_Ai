package com.google.android.play.core.assetpacks;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class w0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.f f11159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bundle f11160c = new Bundle();

    /* synthetic */ w0(String str, androidx.work.f fVar, y0 y0Var) {
        this.f11158a = str;
        this.f11159b = fVar;
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final /* synthetic */ void a(String str) {
        u0.a(this, str);
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void b(String str) {
        String[] strArrH = this.f11159b.h(this.f11158a + str + ":intent_data");
        if (strArrH == null) {
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(strArrH.length);
        for (String str2 : strArrH) {
            arrayList.add(str2.isEmpty() ? null : new Intent().setData(Uri.parse(str2)));
        }
        this.f11160c.putParcelableArrayList(str, arrayList);
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void c(String str, long j10) {
        this.f11160c.putLong(str, this.f11159b.f(this.f11158a.concat(str), j10));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void d(String str) {
        this.f11160c.putInt(str, this.f11159b.d(this.f11158a.concat(str), 0));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void e(String str) {
        this.f11160c.putBoolean("notification_intent_reconstruct_from_data", this.f11159b.c(this.f11158a.concat("notification_intent_reconstruct_from_data"), false));
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final List f(String str) {
        String[] strArrH = this.f11159b.h(this.f11158a.concat(str));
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
        this.f11160c.putStringArrayList(str, arrayList);
        return arrayList;
    }

    @Override // com.google.android.play.core.assetpacks.v0
    public final void g(String str) {
        this.f11160c.putString(str, this.f11159b.g(this.f11158a.concat(str)));
    }
}
