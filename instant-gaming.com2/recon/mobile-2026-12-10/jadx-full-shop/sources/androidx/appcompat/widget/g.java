package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f1177b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f1178c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g0 f1179a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements g0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f1180a = {j.e.R, j.e.P, j.e.f13878a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f1181b = {j.e.f13892o, j.e.B, j.e.f13897t, j.e.f13893p, j.e.f13894q, j.e.f13896s, j.e.f13895r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f1182c = {j.e.O, j.e.Q, j.e.f13888k, j.e.K, j.e.L, j.e.M, j.e.N};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f1183d = {j.e.f13900w, j.e.f13886i, j.e.f13899v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f1184e = {j.e.J, j.e.S};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f1185f = {j.e.f13880c, j.e.f13884g, j.e.f13881d, j.e.f13885h};

        a() {
        }

        private boolean f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i10) {
            int iC = k0.c(context, j.a.f13854w);
            return new ColorStateList(new int[][]{k0.f1234b, k0.f1237e, k0.f1235c, k0.f1241i}, new int[]{k0.b(context, j.a.f13852u), g0.a.g(iC, i10), g0.a.g(iC, i10), i10});
        }

        private ColorStateList i(Context context) {
            return h(context, k0.c(context, j.a.f13851t));
        }

        private ColorStateList j(Context context) {
            return h(context, k0.c(context, j.a.f13852u));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i10 = j.a.A;
            ColorStateList colorStateListE = k0.e(context, i10);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = k0.f1234b;
                iArr2[0] = k0.b(context, i10);
                iArr[1] = k0.f1238f;
                iArr2[1] = k0.c(context, j.a.f13853v);
                iArr[2] = k0.f1241i;
                iArr2[2] = k0.c(context, i10);
            } else {
                int[] iArr3 = k0.f1234b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = k0.f1238f;
                iArr2[1] = k0.c(context, j.a.f13853v);
                iArr[2] = k0.f1241i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(g0 g0Var, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableI = g0Var.i(context, j.e.F);
            Drawable drawableI2 = g0Var.i(context, j.e.G);
            if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableI;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableI2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = g.f1177b;
            }
            drawableMutate.setColorFilter(g.e(i10, mode));
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0050  */
        /* JADX WARN: Code duplicated, block: B:25:0x0061  */
        /* JADX WARN: Code duplicated, block: B:27:0x0065 A[RETURN] */
        @Override // androidx.appcompat.widget.g0.c
        public boolean a(Context context, int i10, Drawable drawable) {
            int i11;
            boolean z10;
            int iRound;
            Drawable drawableMutate;
            PorterDuff.Mode mode = g.f1177b;
            if (!f(this.f1180a, i10)) {
                if (f(this.f1182c, i10)) {
                    i11 = j.a.f13853v;
                } else {
                    if (f(this.f1183d, i10)) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    } else {
                        if (i10 == j.e.f13898u) {
                            iRound = Math.round(40.8f);
                            i11 = 16842800;
                            mode = mode;
                        } else if (i10 != j.e.f13889l) {
                            i11 = 0;
                            z10 = false;
                            iRound = -1;
                        }
                        z10 = true;
                    }
                    mode = mode;
                    iRound = -1;
                    i11 = 16842801;
                    z10 = true;
                }
                if (z10) {
                    return false;
                }
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(g.e(k0.c(context, i11), mode));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            i11 = j.a.f13855x;
            z10 = true;
            iRound = -1;
            if (z10) {
                return false;
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setColorFilter(g.e(k0.c(context, i11), mode));
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.g0.c
        public PorterDuff.Mode b(int i10) {
            if (i10 == j.e.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.g0.c
        public Drawable c(g0 g0Var, Context context, int i10) {
            if (i10 == j.e.f13887j) {
                return new LayerDrawable(new Drawable[]{g0Var.i(context, j.e.f13886i), g0Var.i(context, j.e.f13888k)});
            }
            if (i10 == j.e.f13902y) {
                return l(g0Var, context, j.d.f13875i);
            }
            if (i10 == j.e.f13901x) {
                return l(g0Var, context, j.d.f13876j);
            }
            if (i10 == j.e.f13903z) {
                return l(g0Var, context, j.d.f13877k);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.g0.c
        public ColorStateList d(Context context, int i10) {
            if (i10 == j.e.f13890m) {
                return k.a.a(context, j.c.f13863e);
            }
            if (i10 == j.e.I) {
                return k.a.a(context, j.c.f13866h);
            }
            if (i10 == j.e.H) {
                return k(context);
            }
            if (i10 == j.e.f13883f) {
                return j(context);
            }
            if (i10 == j.e.f13879b) {
                return g(context);
            }
            if (i10 == j.e.f13882e) {
                return i(context);
            }
            if (i10 == j.e.D || i10 == j.e.E) {
                return k.a.a(context, j.c.f13865g);
            }
            if (f(this.f1181b, i10)) {
                return k0.e(context, j.a.f13855x);
            }
            if (f(this.f1184e, i10)) {
                return k.a.a(context, j.c.f13862d);
            }
            if (f(this.f1185f, i10)) {
                return k.a.a(context, j.c.f13861c);
            }
            if (i10 == j.e.A) {
                return k.a.a(context, j.c.f13864f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.g0.c
        public boolean e(Context context, int i10, Drawable drawable) {
            if (i10 == j.e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i11 = j.a.f13855x;
                m(drawableFindDrawableByLayerId, k0.c(context, i11), g.f1177b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), k0.c(context, i11), g.f1177b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), k0.c(context, j.a.f13853v), g.f1177b);
                return true;
            }
            if (i10 != j.e.f13902y && i10 != j.e.f13901x && i10 != j.e.f13903z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), k0.b(context, j.a.f13855x), g.f1177b);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i12 = j.a.f13853v;
            m(drawableFindDrawableByLayerId2, k0.c(context, i12), g.f1177b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), k0.c(context, i12), g.f1177b);
            return true;
        }
    }

    public static synchronized g b() {
        try {
            if (f1178c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1178c;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        return g0.k(i10, mode);
    }

    public static synchronized void h() {
        if (f1178c == null) {
            g gVar = new g();
            f1178c = gVar;
            gVar.f1179a = g0.g();
            f1178c.f1179a.t(new a());
        }
    }

    static void i(Drawable drawable, m0 m0Var, int[] iArr) {
        g0.v(drawable, m0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i10) {
        return this.f1179a.i(context, i10);
    }

    synchronized Drawable d(Context context, int i10, boolean z10) {
        return this.f1179a.j(context, i10, z10);
    }

    synchronized ColorStateList f(Context context, int i10) {
        return this.f1179a.l(context, i10);
    }

    public synchronized void g(Context context) {
        this.f1179a.r(context);
    }
}
