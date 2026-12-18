package com.facebook.login.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.AccessToken;
import com.facebook.LoggingBehavior;
import com.facebook.Profile;
import com.facebook.internal.d0;
import com.facebook.internal.e0;
import com.facebook.internal.f0;
import com.facebook.internal.n0;
import com.facebook.j0;
import com.facebook.login.y;
import com.facebook.login.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ProfilePictureView extends FrameLayout {
    private static final String BITMAP_HEIGHT_KEY = "ProfilePictureView_height";
    private static final String BITMAP_KEY = "ProfilePictureView_bitmap";
    private static final String BITMAP_WIDTH_KEY = "ProfilePictureView_width";
    public static final int CUSTOM = -1;
    public static final a Companion = new a(null);
    private static final boolean IS_CROPPED_DEFAULT_VALUE = true;
    private static final String IS_CROPPED_KEY = "ProfilePictureView_isCropped";
    public static final int LARGE = -4;
    private static final int MIN_SIZE = 1;
    public static final int NORMAL = -3;
    private static final String PENDING_REFRESH_KEY = "ProfilePictureView_refresh";
    private static final String PRESET_SIZE_KEY = "ProfilePictureView_presetSize";
    private static final String PROFILE_ID_KEY = "ProfilePictureView_profileId";
    public static final int SMALL = -2;
    private static final String SUPER_STATE_KEY = "ProfilePictureView_superState";
    private static final String TAG;
    private Bitmap customizedDefaultProfilePicture;
    private final ImageView image;
    private Bitmap imageContents;
    private boolean isCropped;
    private e0 lastRequest;
    private b onErrorListener;
    private int presetSize;
    private String profileId;
    private j0 profileTracker;
    private int queryHeight;
    private int queryWidth;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c extends j0 {
        c() {
        }

        @Override // com.facebook.j0
        protected void c(Profile profile, Profile profile2) {
            ProfilePictureView.this.setProfileId(profile2 != null ? profile2.b() : null);
            ProfilePictureView.this.refreshImage(ProfilePictureView.IS_CROPPED_DEFAULT_VALUE);
        }
    }

    static {
        String simpleName = ProfilePictureView.class.getSimpleName();
        kotlin.jvm.internal.j.e(simpleName, "ProfilePictureView::class.java.simpleName");
        TAG = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePictureView(Context context) {
        super(context);
        kotlin.jvm.internal.j.f(context, "context");
        this.image = new ImageView(getContext());
        this.isCropped = IS_CROPPED_DEFAULT_VALUE;
        this.presetSize = -1;
        initialize();
    }

    private final int getPresetSizeInPixels(boolean z10) {
        int i10;
        if (m4.a.c(this)) {
            return 0;
        }
        try {
            int i11 = this.presetSize;
            if (i11 == -1 && !z10) {
                return 0;
            }
            if (i11 == -4) {
                i10 = y.f8663a;
            } else if (i11 == -3) {
                i10 = y.f8664b;
            } else if (i11 == -2) {
                i10 = y.f8665c;
            } else {
                if (i11 != -1) {
                    return 0;
                }
                i10 = y.f8664b;
            }
            return getResources().getDimensionPixelSize(i10);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return 0;
        }
    }

    private final Uri getProfilePictureUri(String str) {
        Profile profileB = Profile.f7302l.b();
        return (profileB == null || !AccessToken.f7143p.h()) ? e0.f8111f.a(this.profileId, this.queryWidth, this.queryHeight, str) : profileB.d(this.queryWidth, this.queryHeight);
    }

    private final void initialize() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            removeAllViews();
            this.image.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.image.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            addView(this.image);
            this.profileTracker = new c();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final boolean isUnspecifiedDimensions() {
        if (this.queryWidth == 0 && this.queryHeight == 0) {
            return IS_CROPPED_DEFAULT_VALUE;
        }
        return false;
    }

    private final void parseAttributes(AttributeSet attributeSet) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.facebook.login.e0.f8530d0);
            kotlin.jvm.internal.j.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ook_profile_picture_view)");
            setPresetSize(typedArrayObtainStyledAttributes.getInt(com.facebook.login.e0.f8534f0, -1));
            setCropped(typedArrayObtainStyledAttributes.getBoolean(com.facebook.login.e0.f8532e0, IS_CROPPED_DEFAULT_VALUE));
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void processResponse(f0 f0Var) {
        if (m4.a.c(this) || f0Var == null) {
            return;
        }
        try {
            if (kotlin.jvm.internal.j.a(f0Var.c(), this.lastRequest)) {
                this.lastRequest = null;
                Bitmap bitmapA = f0Var.a();
                Exception excB = f0Var.b();
                if (excB != null) {
                    n0.f8195e.a(LoggingBehavior.REQUESTS, 6, TAG, excB.toString());
                } else if (bitmapA != null) {
                    setImageBitmap(bitmapA);
                    if (f0Var.d()) {
                        sendImageRequest(false);
                    }
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshImage(boolean z10) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            boolean zUpdateImageQueryParameters = updateImageQueryParameters();
            String str = this.profileId;
            if (str != null && str.length() != 0 && !isUnspecifiedDimensions()) {
                if (!zUpdateImageQueryParameters && !z10) {
                    return;
                }
                sendImageRequest(IS_CROPPED_DEFAULT_VALUE);
                return;
            }
            setBlankProfilePicture();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void sendImageRequest(boolean z10) {
        AccessToken accessTokenE;
        String strL;
        if (m4.a.c(this)) {
            return;
        }
        try {
            AccessToken.c cVar = AccessToken.f7143p;
            String str = "";
            if (cVar.g() && (accessTokenE = cVar.e()) != null && (strL = accessTokenE.l()) != null) {
                str = strL;
            }
            Uri profilePictureUri = getProfilePictureUri(str);
            Context context = getContext();
            kotlin.jvm.internal.j.e(context, "context");
            e0 e0VarA = new e0.a(context, profilePictureUri).b(z10).d(this).c(new e0.b() { // from class: com.facebook.login.widget.g
                @Override // com.facebook.internal.e0.b
                public final void a(f0 f0Var) {
                    ProfilePictureView.sendImageRequest$lambda$2(this.f8658a, f0Var);
                }
            }).a();
            e0 e0Var = this.lastRequest;
            if (e0Var != null) {
                d0.d(e0Var);
            }
            this.lastRequest = e0VarA;
            d0.f(e0VarA);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendImageRequest$lambda$2(ProfilePictureView this$0, f0 f0Var) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        this$0.processResponse(f0Var);
    }

    private final void setBlankProfilePicture() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            e0 e0Var = this.lastRequest;
            if (e0Var != null) {
                d0.d(e0Var);
            }
            Bitmap bitmap = this.customizedDefaultProfilePicture;
            if (bitmap == null) {
                setImageBitmap(BitmapFactory.decodeResource(getResources(), this.isCropped ? z.f8667b : z.f8666a));
                return;
            }
            updateImageQueryParameters();
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, this.queryWidth, this.queryHeight, false);
            kotlin.jvm.internal.j.e(bitmapCreateScaledBitmap, "createScaledBitmap(custo…idth, queryHeight, false)");
            setImageBitmap(bitmapCreateScaledBitmap);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void setImageBitmap(Bitmap bitmap) {
        if (m4.a.c(this) || bitmap == null) {
            return;
        }
        try {
            this.imageContents = bitmap;
            this.image.setImageBitmap(bitmap);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final boolean updateImageQueryParameters() {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            int height = getHeight();
            int width = getWidth();
            boolean z10 = IS_CROPPED_DEFAULT_VALUE;
            if (width >= 1 && height >= 1) {
                int presetSizeInPixels = getPresetSizeInPixels(false);
                if (presetSizeInPixels != 0) {
                    height = presetSizeInPixels;
                    width = height;
                }
                if (width <= height) {
                    height = this.isCropped ? width : 0;
                } else {
                    width = this.isCropped ? height : 0;
                }
                if (width == this.queryWidth && height == this.queryHeight) {
                    z10 = false;
                }
                this.queryWidth = width;
                this.queryHeight = height;
                return z10;
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    public final b getOnErrorListener() {
        return null;
    }

    public final int getPresetSize() {
        return this.presetSize;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final boolean getShouldUpdateOnProfileChange() {
        j0 j0Var = this.profileTracker;
        if (j0Var != null) {
            return j0Var.b();
        }
        return false;
    }

    public final boolean isCropped() {
        return this.isCropped;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.lastRequest = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        refreshImage(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        boolean z10;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i11);
        boolean z11 = IS_CROPPED_DEFAULT_VALUE;
        if (mode == 1073741824 || layoutParams.height != -2) {
            z10 = false;
        } else {
            size = getPresetSizeInPixels(IS_CROPPED_DEFAULT_VALUE);
            i11 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
            z10 = true;
        }
        if (View.MeasureSpec.getMode(i10) == 1073741824 || layoutParams.width != -2) {
            z11 = z10;
        } else {
            size2 = getPresetSizeInPixels(IS_CROPPED_DEFAULT_VALUE);
            i10 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
        }
        if (!z11) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(size2, size);
            measureChildren(i10, i11);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable state) {
        kotlin.jvm.internal.j.f(state, "state");
        if (!kotlin.jvm.internal.j.a(state.getClass(), Bundle.class)) {
            super.onRestoreInstanceState(state);
            return;
        }
        Bundle bundle = (Bundle) state;
        super.onRestoreInstanceState(bundle.getParcelable(SUPER_STATE_KEY));
        setProfileId(bundle.getString(PROFILE_ID_KEY));
        setPresetSize(bundle.getInt(PRESET_SIZE_KEY));
        setCropped(bundle.getBoolean(IS_CROPPED_KEY));
        this.queryWidth = bundle.getInt(BITMAP_WIDTH_KEY);
        this.queryHeight = bundle.getInt(BITMAP_HEIGHT_KEY);
        refreshImage(IS_CROPPED_DEFAULT_VALUE);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable(SUPER_STATE_KEY, parcelableOnSaveInstanceState);
        bundle.putString(PROFILE_ID_KEY, this.profileId);
        bundle.putInt(PRESET_SIZE_KEY, this.presetSize);
        bundle.putBoolean(IS_CROPPED_KEY, this.isCropped);
        bundle.putInt(BITMAP_WIDTH_KEY, this.queryWidth);
        bundle.putInt(BITMAP_HEIGHT_KEY, this.queryHeight);
        bundle.putBoolean(PENDING_REFRESH_KEY, this.lastRequest != null ? IS_CROPPED_DEFAULT_VALUE : false);
        return bundle;
    }

    public final void setCropped(boolean z10) {
        this.isCropped = z10;
        refreshImage(false);
    }

    public final void setDefaultProfilePicture(Bitmap bitmap) {
        this.customizedDefaultProfilePicture = bitmap;
    }

    public final void setPresetSize(int i10) {
        if (i10 != -4 && i10 != -3 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException("Must use a predefined preset size");
        }
        this.presetSize = i10;
        requestLayout();
    }

    public final void setProfileId(String str) {
        String str2 = this.profileId;
        boolean z10 = IS_CROPPED_DEFAULT_VALUE;
        if (str2 == null || str2.length() == 0 || !kotlin.text.f.A(this.profileId, str, IS_CROPPED_DEFAULT_VALUE)) {
            setBlankProfilePicture();
        } else {
            z10 = false;
        }
        this.profileId = str;
        refreshImage(z10);
    }

    public final void setShouldUpdateOnProfileChange(boolean z10) {
        if (z10) {
            j0 j0Var = this.profileTracker;
            if (j0Var != null) {
                j0Var.d();
                return;
            }
            return;
        }
        j0 j0Var2 = this.profileTracker;
        if (j0Var2 != null) {
            j0Var2.e();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePictureView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(attrs, "attrs");
        this.image = new ImageView(getContext());
        this.isCropped = IS_CROPPED_DEFAULT_VALUE;
        this.presetSize = -1;
        initialize();
        parseAttributes(attrs);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePictureView(Context context, AttributeSet attrs, int i10) {
        super(context, attrs, i10);
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(attrs, "attrs");
        this.image = new ImageView(getContext());
        this.isCropped = IS_CROPPED_DEFAULT_VALUE;
        this.presetSize = -1;
        initialize();
        parseAttributes(attrs);
    }

    public final void setOnErrorListener(b bVar) {
    }
}
