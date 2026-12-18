package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.z;
import k5.c;
import k5.e;
import k5.l;
import k5.m;
import q5.a;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {
    private static final int DEF_STYLE_RES = l.K;
    private static final int[][] ENABLED_CHECKED_STATES = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private final a elevationOverlayProvider;
    private ColorStateList materialThemeColorsThumbTintList;
    private ColorStateList materialThemeColorsTrackTintList;
    private boolean useMaterialThemeColors;

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.materialThemeColorsThumbTintList == null) {
            int iD = o5.a.d(this, c.f14374o);
            int iD2 = o5.a.d(this, j.a.f13836v);
            float dimension = getResources().getDimension(e.f14424d1);
            if (this.elevationOverlayProvider.e()) {
                dimension += c0.l(this);
            }
            int iC = this.elevationOverlayProvider.c(iD, dimension);
            int[][] iArr = ENABLED_CHECKED_STATES;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = o5.a.j(iD, iD2, 1.0f);
            iArr2[1] = iC;
            iArr2[2] = o5.a.j(iD, iD2, 0.38f);
            iArr2[3] = iC;
            this.materialThemeColorsThumbTintList = new ColorStateList(iArr, iArr2);
        }
        return this.materialThemeColorsThumbTintList;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.materialThemeColorsTrackTintList == null) {
            int[][] iArr = ENABLED_CHECKED_STATES;
            int[] iArr2 = new int[iArr.length];
            int iD = o5.a.d(this, c.f14374o);
            int iD2 = o5.a.d(this, j.a.f13836v);
            int iD3 = o5.a.d(this, c.f14368l);
            iArr2[0] = o5.a.j(iD, iD2, 0.54f);
            iArr2[1] = o5.a.j(iD, iD3, 0.32f);
            iArr2[2] = o5.a.j(iD, iD2, 0.12f);
            iArr2[3] = o5.a.j(iD, iD3, 0.12f);
            this.materialThemeColorsTrackTintList = new ColorStateList(iArr, iArr2);
        }
        return this.materialThemeColorsTrackTintList;
    }

    public boolean isUseMaterialThemeColors() {
        return this.useMaterialThemeColors;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.useMaterialThemeColors && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.useMaterialThemeColors && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.useMaterialThemeColors = z10;
        if (z10) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, j.a.O);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchMaterial(Context context, AttributeSet attributeSet, int i10) {
        int i11 = DEF_STYLE_RES;
        super(z5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        this.elevationOverlayProvider = new a(context2);
        TypedArray typedArrayI = z.i(context2, attributeSet, m.Ra, i10, i11, new int[0]);
        this.useMaterialThemeColors = typedArrayI.getBoolean(m.Sa, false);
        typedArrayI.recycle();
    }
}
