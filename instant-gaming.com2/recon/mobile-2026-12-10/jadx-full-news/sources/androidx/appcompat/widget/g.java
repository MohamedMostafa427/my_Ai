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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f1182b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f1183c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g0 f1184a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements g0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f1185a = {j.e.R, j.e.P, j.e.f13861a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f1186b = {j.e.f13875o, j.e.B, j.e.f13880t, j.e.f13876p, j.e.f13877q, j.e.f13879s, j.e.f13878r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f1187c = {j.e.O, j.e.Q, j.e.f13871k, j.e.K, j.e.L, j.e.M, j.e.N};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f1188d = {j.e.f13883w, j.e.f13869i, j.e.f13882v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f1189e = {j.e.J, j.e.S};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f1190f = {j.e.f13863c, j.e.f13867g, j.e.f13864d, j.e.f13868h};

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
            int iC = k0.c(context, j.a.f13837w);
            return new ColorStateList(new int[][]{k0.f1239b, k0.f1242e, k0.f1240c, k0.f1246i}, new int[]{k0.b(context, j.a.f13835u), g0.a.g(iC, i10), g0.a.g(iC, i10), i10});
        }

        private ColorStateList i(Context context) {
            return h(context, k0.c(context, j.a.f13834t));
        }

        private ColorStateList j(Context context) {
            return h(context, k0.c(context, j.a.f13835u));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i10 = j.a.A;
            ColorStateList colorStateListE = k0.e(context, i10);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = k0.f1239b;
                iArr2[0] = k0.b(context, i10);
                iArr[1] = k0.f1243f;
                iArr2[1] = k0.c(context, j.a.f13836v);
                iArr[2] = k0.f1246i;
                iArr2[2] = k0.c(context, i10);
            } else {
                int[] iArr3 = k0.f1239b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = k0.f1243f;
                iArr2[1] = k0.c(context, j.a.f13836v);
                iArr[2] = k0.f1246i;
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
                mode = g.f1182b;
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
            PorterDuff.Mode mode = g.f1182b;
            if (!f(this.f1185a, i10)) {
                if (f(this.f1187c, i10)) {
                    i11 = j.a.f13836v;
                } else {
                    if (f(this.f1188d, i10)) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    } else {
                        if (i10 == j.e.f13881u) {
                            iRound = Math.round(40.8f);
                            i11 = 16842800;
                            mode = mode;
                        } else if (i10 != j.e.f13872l) {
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
            i11 = j.a.f13838x;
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
            if (i10 == j.e.f13870j) {
                return new LayerDrawable(new Drawable[]{g0Var.i(context, j.e.f13869i), g0Var.i(context, j.e.f13871k)});
            }
            if (i10 == j.e.f13885y) {
                return l(g0Var, context, j.d.f13858i);
            }
            if (i10 == j.e.f13884x) {
                return l(g0Var, context, j.d.f13859j);
            }
            if (i10 == j.e.f13886z) {
                return l(g0Var, context, j.d.f13860k);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.g0.c
        public ColorStateList d(Context context, int i10) {
            if (i10 == j.e.f13873m) {
                return k.a.a(context, j.c.f13846e);
            }
            if (i10 == j.e.I) {
                return k.a.a(context, j.c.f13849h);
            }
            if (i10 == j.e.H) {
                return k(context);
            }
            if (i10 == j.e.f13866f) {
                return j(context);
            }
            if (i10 == j.e.f13862b) {
                return g(context);
            }
            if (i10 == j.e.f13865e) {
                return i(context);
            }
            if (i10 == j.e.D || i10 == j.e.E) {
                return k.a.a(context, j.c.f13848g);
            }
            if (f(this.f1186b, i10)) {
                return k0.e(context, j.a.f13838x);
            }
            if (f(this.f1189e, i10)) {
                return k.a.a(context, j.c.f13845d);
            }
            if (f(this.f1190f, i10)) {
                return k.a.a(context, j.c.f13844c);
            }
            if (i10 == j.e.A) {
                return k.a.a(context, j.c.f13847f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.g0.c
        public boolean e(Context context, int i10, Drawable drawable) {
            if (i10 == j.e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i11 = j.a.f13838x;
                m(drawableFindDrawableByLayerId, k0.c(context, i11), g.f1182b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), k0.c(context, i11), g.f1182b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), k0.c(context, j.a.f13836v), g.f1182b);
                return true;
            }
            if (i10 != j.e.f13885y && i10 != j.e.f13884x && i10 != j.e.f13886z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), k0.b(context, j.a.f13838x), g.f1182b);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i12 = j.a.f13836v;
            m(drawableFindDrawableByLayerId2, k0.c(context, i12), g.f1182b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), k0.c(context, i12), g.f1182b);
            return true;
        }
    }

    public static synchronized g b() {
        try {
            if (f1183c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1183c;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        return g0.k(i10, mode);
    }

    public static synchronized void h() {
        if (f1183c == null) {
            g gVar = new g();
            f1183c = gVar;
            gVar.f1184a = g0.g();
            f1183c.f1184a.t(new a());
        }
    }

    static void i(Drawable drawable, m0 m0Var, int[] iArr) {
        g0.v(drawable, m0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i10) {
        return this.f1184a.i(context, i10);
    }

    synchronized Drawable d(Context context, int i10, boolean z10) {
        return this.f1184a.j(context, i10, z10);
    }

    synchronized ColorStateList f(Context context, int i10) {
        return this.f1184a.l(context, i10);
    }

    public synchronized void g(Context context) {
        this.f1184a.r(context);
    }
}
