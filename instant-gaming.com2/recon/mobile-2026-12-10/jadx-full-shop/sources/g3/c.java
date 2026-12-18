package g3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import com.karumi.dexter.R;
import java.nio.ByteBuffer;
import java.util.List;
import p3.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable implements g.b, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f13490a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13491c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13492e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f13495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f13496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f13497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Paint f13498m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Rect f13499n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f13500o;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f13501a;

        a(g gVar) {
            this.f13501a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    public c(Context context, t2.a aVar, u2.g gVar, int i10, int i11, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.b.c(context), aVar, i10, i11, gVar, bitmap)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect d() {
        if (this.f13499n == null) {
            this.f13499n = new Rect();
        }
        return this.f13499n;
    }

    private Paint h() {
        if (this.f13498m == null) {
            this.f13498m = new Paint(2);
        }
        return this.f13498m;
    }

    private void j() {
        List list = this.f13500o;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((androidx.vectordrawable.graphics.drawable.b) this.f13500o.get(i10)).b(this);
            }
        }
    }

    private void l() {
        this.f13495j = 0;
    }

    private void n() {
        k.b(!this.f13493h, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f13490a.f13501a.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f13491c) {
                return;
            }
            this.f13491c = true;
            this.f13490a.f13501a.r(this);
            invalidateSelf();
        }
    }

    private void o() {
        this.f13491c = false;
        this.f13490a.f13501a.s(this);
    }

    @Override // g3.g.b
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f13495j++;
        }
        int i10 = this.f13496k;
        if (i10 == -1 || this.f13495j < i10) {
            return;
        }
        stop();
        j();
    }

    public ByteBuffer c() {
        return this.f13490a.f13501a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f13493h) {
            return;
        }
        if (this.f13497l) {
            Gravity.apply(R.styleable.AppCompatTheme_windowActionModeOverlay, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f13497l = false;
        }
        canvas.drawBitmap(this.f13490a.f13501a.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f13490a.f13501a.e();
    }

    public int f() {
        return this.f13490a.f13501a.f();
    }

    public int g() {
        return this.f13490a.f13501a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f13490a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f13490a.f13501a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f13490a.f13501a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f13490a.f13501a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f13491c;
    }

    public void k() {
        this.f13493h = true;
        this.f13490a.f13501a.a();
    }

    public void m(u2.g gVar, Bitmap bitmap) {
        this.f13490a.f13501a.o(gVar, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f13497l = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        h().setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        k.b(!this.f13493h, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f13494i = z10;
        if (!z10) {
            o();
        } else if (this.f13492e) {
            n();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f13492e = true;
        l();
        if (this.f13494i) {
            n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f13492e = false;
        o();
    }

    c(a aVar) {
        this.f13494i = true;
        this.f13496k = -1;
        this.f13490a = (a) k.e(aVar);
    }
}
