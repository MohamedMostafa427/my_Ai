package androidx.collection;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f1373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1374b;

    public /* synthetic */ h(int i10, kotlin.jvm.internal.f fVar) {
        this(i10);
    }

    public static /* synthetic */ String f(h hVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence3;
        return hVar.e(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    public final float a() {
        if (d()) {
            throw new NoSuchElementException("FloatList is empty.");
        }
        return this.f1373a[0];
    }

    public final float b(int i10) {
        if (i10 >= 0 && i10 < this.f1374b) {
            return this.f1373a[i10];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(i10);
        sb.append(" must be in 0..");
        sb.append(this.f1374b - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final int c() {
        return this.f1374b;
    }

    public final boolean d() {
        return this.f1374b == 0;
    }

    public final String e(CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated) {
        kotlin.jvm.internal.k.f(separator, "separator");
        kotlin.jvm.internal.k.f(prefix, "prefix");
        kotlin.jvm.internal.k.f(postfix, "postfix");
        kotlin.jvm.internal.k.f(truncated, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(prefix);
        float[] fArr = this.f1373a;
        int i11 = this.f1374b;
        for (int i12 = 0; i12 < i11; i12++) {
            float f10 = fArr[i12];
            if (i12 == i10) {
                sb.append(truncated);
                String string = sb.toString();
                kotlin.jvm.internal.k.e(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i12 != 0) {
                sb.append(separator);
            }
            sb.append(f10);
        }
        sb.append(postfix);
        String string2 = sb.toString();
        kotlin.jvm.internal.k.e(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            int i10 = hVar.f1374b;
            int i11 = this.f1374b;
            if (i10 == i11) {
                float[] fArr = this.f1373a;
                float[] fArr2 = hVar.f1373a;
                r8.f fVarK = r8.g.k(0, i11);
                int iC = fVarK.c();
                int iF = fVarK.f();
                if (iC > iF) {
                    return true;
                }
                while (fArr[iC] == fArr2[iC]) {
                    if (iC == iF) {
                        return true;
                    }
                    iC++;
                }
                return false;
            }
        }
        return false;
    }

    public final float g() {
        if (d()) {
            throw new NoSuchElementException("FloatList is empty.");
        }
        return this.f1373a[this.f1374b - 1];
    }

    public int hashCode() {
        float[] fArr = this.f1373a;
        int i10 = this.f1374b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Float.hashCode(fArr[i11]) * 31;
        }
        return iHashCode;
    }

    public String toString() {
        return f(this, null, "[", "]", 0, null, 25, null);
    }

    private h(int i10) {
        this.f1373a = i10 == 0 ? j.a() : new float[i10];
    }
}
