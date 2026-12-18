package com.google.zxing;

import com.google.zxing.oned.Code128Writer;
import java.util.Map;
import q7.d;
import q7.f;
import q7.h;
import q7.i;
import q7.j;
import q7.m;
import q7.q;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12852a;

        static {
            int[] iArr = new int[BarcodeFormat.values().length];
            f12852a = iArr;
            try {
                iArr[BarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12852a[BarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12852a[BarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12852a[BarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12852a[BarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12852a[BarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12852a[BarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12852a[BarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12852a[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12852a[BarcodeFormat.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f12852a[BarcodeFormat.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f12852a[BarcodeFormat.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f12852a[BarcodeFormat.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // com.google.zxing.c
    public m7.b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map map) {
        c iVar;
        switch (a.f12852a[barcodeFormat.ordinal()]) {
            case 1:
                iVar = new i();
                break;
            case 2:
                iVar = new q();
                break;
            case 3:
                iVar = new h();
                break;
            case 4:
                iVar = new m();
                break;
            case 5:
                iVar = new t7.a();
                break;
            case 6:
                iVar = new d();
                break;
            case 7:
                iVar = new f();
                break;
            case 8:
                iVar = new Code128Writer();
                break;
            case 9:
                iVar = new j();
                break;
            case 10:
                iVar = new r7.a();
                break;
            case 11:
                iVar = new q7.b();
                break;
            case 12:
                iVar = new o7.a();
                break;
            case 13:
                iVar = new k7.a();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(barcodeFormat)));
        }
        return iVar.a(str, barcodeFormat, i10, i11, map);
    }
}
