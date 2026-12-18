package com.google.android.gms.auth.api.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.karumi.dexter.R;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zbs extends com.google.android.gms.internal.p000authapi.zba implements IInterface {
    zbs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void zbc(zbr zbrVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelZba = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbc(parcelZba, zbrVar);
        com.google.android.gms.internal.p000authapi.zbc.zbb(parcelZba, googleSignInOptions);
        zbb(R.styleable.AppCompatTheme_switchStyle, parcelZba);
    }

    public final void zbd(zbr zbrVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelZba = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbc(parcelZba, zbrVar);
        com.google.android.gms.internal.p000authapi.zbc.zbb(parcelZba, googleSignInOptions);
        zbb(R.styleable.AppCompatTheme_textAppearanceLargePopupMenu, parcelZba);
    }

    public final void zbe(zbr zbrVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelZba = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbc(parcelZba, zbrVar);
        com.google.android.gms.internal.p000authapi.zbc.zbb(parcelZba, googleSignInOptions);
        zbb(R.styleable.AppCompatTheme_textAppearanceListItem, parcelZba);
    }
}
