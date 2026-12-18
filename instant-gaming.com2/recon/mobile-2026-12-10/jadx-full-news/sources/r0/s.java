package r0;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f17048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17049b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17050c = -1;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;
        public static final a R;
        public static final a S;
        public static final a T;
        public static final a U;
        public static final a V;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f17051e = new a(1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f17052f = new a(2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f17053g = new a(4, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f17054h = new a(8, null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f17055i = new a(16, null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f17056j = new a(32, null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f17057k = new a(64, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f17058l = new a(128, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f17059m = new a(UserVerificationMethods.USER_VERIFY_HANDPRINT, (CharSequence) null, v.b.class);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f17060n = new a(UserVerificationMethods.USER_VERIFY_NONE, (CharSequence) null, v.b.class);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f17061o = new a(1024, (CharSequence) null, v.c.class);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f17062p = new a(2048, (CharSequence) null, v.c.class);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f17063q = new a(BlockstoreClient.MAX_SIZE, null);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f17064r = new a(UserMetadata.MAX_INTERNAL_KEY_SIZE, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f17065s = new a(16384, null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f17066t = new a(32768, null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f17067u = new a(65536, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f17068v = new a(131072, (CharSequence) null, v.g.class);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f17069w = new a(262144, null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f17070x = new a(524288, null);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f17071y = new a(1048576, null);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f17072z = new a(2097152, (CharSequence) null, v.h.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f17073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f17074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class f17075c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final v f17076d;

        static {
            int i10 = Build.VERSION.SDK_INT;
            A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, v.e.class);
            C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            G = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            H = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            I = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            J = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, v.f.class);
            M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, v.d.class);
            N = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            O = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            P = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            Q = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            R = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            U = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            V = new a(i10 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        public a a(CharSequence charSequence, v vVar) {
            return new a(null, this.f17074b, charSequence, vVar, this.f17075c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f17073a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f17073a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f17076d == null) {
                return false;
            }
            Class cls = this.f17075c;
            if (cls != null) {
                try {
                    android.support.v4.media.a.a(cls.getDeclaredConstructor(null).newInstance(null));
                    throw null;
                } catch (Exception unused) {
                    Class cls2 = this.f17075c;
                    if (cls2 != null) {
                        cls2.getName();
                    }
                }
            }
            return this.f17076d.a(view, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f17073a;
            if (obj2 == null) {
                return aVar.f17073a == null;
            }
            return obj2.equals(aVar.f17073a);
        }

        public int hashCode() {
            Object obj = this.f17073a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String strH = s.h(this.f17074b);
            if (strH.equals("ACTION_UNKNOWN") && c() != null) {
                strH = c().toString();
            }
            sb.append(strH);
            return sb.toString();
        }

        public a(int i10, CharSequence charSequence, v vVar) {
            this(null, i10, charSequence, vVar, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i10, CharSequence charSequence, Class cls) {
            this(null, i10, charSequence, null, cls);
        }

        a(Object obj, int i10, CharSequence charSequence, v vVar, Class cls) {
            this.f17074b = i10;
            this.f17076d = vVar;
            if (obj == null) {
                this.f17073a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f17073a = obj;
            }
            this.f17075c = cls;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b {
        public static CharSequence a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c {
        public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f17077a;

        e(Object obj) {
            this.f17077a = obj;
        }

        public static e a(int i10, int i11, boolean z10) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        public static e b(int i10, int i11, boolean z10, int i12) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f17078a;

        f(Object obj) {
            this.f17078a = obj;
        }

        public static f a(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f17079a;

        g(Object obj) {
            this.f17079a = obj;
        }

        public static g a(int i10, float f10, float f11, float f12) {
            return new g(AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12));
        }
    }

    private s(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f17048a = accessibilityNodeInfo;
    }

    private boolean C() {
        return !f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public static s P0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new s(accessibilityNodeInfo);
    }

    public static s V() {
        return P0(AccessibilityNodeInfo.obtain());
    }

    public static s W(View view) {
        return P0(AccessibilityNodeInfo.obtain(view));
    }

    public static s X(s sVar) {
        return P0(AccessibilityNodeInfo.obtain(sVar.f17048a));
    }

    private void c0(int i10, boolean z10) {
        Bundle bundleT = t();
        if (bundleT != null) {
            int i11 = bundleT.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            bundleT.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    private List f(String str) {
        ArrayList<Integer> integerArrayList = this.f17048a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f17048a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    static String h(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case UserVerificationMethods.USER_VERIFY_HANDPRINT /* 256 */:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case UserVerificationMethods.USER_VERIFY_NONE /* 512 */:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case BlockstoreClient.MAX_SIZE /* 4096 */:
                return "ACTION_SCROLL_FORWARD";
            case UserMetadata.MAX_INTERNAL_KEY_SIZE /* 8192 */:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean j(int i10) {
        Bundle bundleT = t();
        return bundleT != null && (bundleT.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    public static ClickableSpan[] p(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public String A() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this.f17048a) : this.f17048a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void A0(View view) {
        this.f17049b = -1;
        this.f17048a.setParent(view);
    }

    public String B() {
        return this.f17048a.getViewIdResourceName();
    }

    public void B0(View view, int i10) {
        this.f17049b = i10;
        this.f17048a.setParent(view, i10);
    }

    public void C0(g gVar) {
        this.f17048a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) gVar.f17079a);
    }

    public boolean D() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f17048a) : j(64);
    }

    public void D0(CharSequence charSequence) {
        this.f17048a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public boolean E() {
        return this.f17048a.isAccessibilityFocused();
    }

    public void E0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f17048a.setScreenReaderFocusable(z10);
        } else {
            c0(1, z10);
        }
    }

    public boolean F() {
        return this.f17048a.isCheckable();
    }

    public void F0(boolean z10) {
        this.f17048a.setScrollable(z10);
    }

    public boolean G() {
        return this.f17048a.isChecked();
    }

    public void G0(boolean z10) {
        this.f17048a.setSelected(z10);
    }

    public boolean H() {
        return this.f17048a.isClickable();
    }

    public void H0(boolean z10) {
        this.f17048a.setShowingHintText(z10);
    }

    public boolean I() {
        return this.f17048a.isContextClickable();
    }

    public void I0(View view) {
        this.f17050c = -1;
        this.f17048a.setSource(view);
    }

    public boolean J() {
        return this.f17048a.isEnabled();
    }

    public void J0(View view, int i10) {
        this.f17050c = i10;
        this.f17048a.setSource(view, i10);
    }

    public boolean K() {
        return this.f17048a.isFocusable();
    }

    public void K0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.b(this.f17048a, charSequence);
        } else {
            this.f17048a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean L() {
        return this.f17048a.isFocused();
    }

    public void L0(CharSequence charSequence) {
        this.f17048a.setText(charSequence);
    }

    public boolean M() {
        return j(67108864);
    }

    public void M0(View view) {
        this.f17048a.setTraversalAfter(view);
    }

    public boolean N() {
        return this.f17048a.isImportantForAccessibility();
    }

    public void N0(boolean z10) {
        this.f17048a.setVisibleToUser(z10);
    }

    public boolean O() {
        return this.f17048a.isLongClickable();
    }

    public AccessibilityNodeInfo O0() {
        return this.f17048a;
    }

    public boolean P() {
        return this.f17048a.isPassword();
    }

    public boolean Q() {
        return this.f17048a.isScrollable();
    }

    public boolean R() {
        return this.f17048a.isSelected();
    }

    public boolean S() {
        return this.f17048a.isShowingHintText();
    }

    public boolean T() {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f17048a) : j(8388608);
    }

    public boolean U() {
        return this.f17048a.isVisibleToUser();
    }

    public boolean Y(int i10, Bundle bundle) {
        return this.f17048a.performAction(i10, bundle);
    }

    public void a(int i10) {
        this.f17048a.addAction(i10);
    }

    public boolean a0(a aVar) {
        return this.f17048a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f17073a);
    }

    public void b(a aVar) {
        this.f17048a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f17073a);
    }

    public void b0(boolean z10) {
        this.f17048a.setAccessibilityFocused(z10);
    }

    public void c(View view) {
        this.f17048a.addChild(view);
    }

    public void d(View view, int i10) {
        this.f17048a.addChild(view, i10);
    }

    public void d0(Rect rect) {
        this.f17048a.setBoundsInParent(rect);
    }

    public void e0(Rect rect) {
        this.f17048a.setBoundsInScreen(rect);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f17048a;
        if (accessibilityNodeInfo == null) {
            if (sVar.f17048a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(sVar.f17048a)) {
            return false;
        }
        return this.f17050c == sVar.f17050c && this.f17049b == sVar.f17049b;
    }

    public void f0(boolean z10) {
        this.f17048a.setCanOpenPopup(z10);
    }

    public List g() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f17048a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    public void g0(boolean z10) {
        this.f17048a.setCheckable(z10);
    }

    public void h0(boolean z10) {
        this.f17048a.setChecked(z10);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f17048a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public int i() {
        return this.f17048a.getActions();
    }

    public void i0(CharSequence charSequence) {
        this.f17048a.setClassName(charSequence);
    }

    public void j0(boolean z10) {
        this.f17048a.setClickable(z10);
    }

    public void k(Rect rect) {
        this.f17048a.getBoundsInParent(rect);
    }

    public void k0(Object obj) {
        this.f17048a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f17077a);
    }

    public void l(Rect rect) {
        this.f17048a.getBoundsInScreen(rect);
    }

    public void l0(Object obj) {
        this.f17048a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f17078a);
    }

    public void m(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f17048a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f17048a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void m0(CharSequence charSequence) {
        this.f17048a.setContentDescription(charSequence);
    }

    public int n() {
        return this.f17048a.getChildCount();
    }

    public void n0(boolean z10) {
        this.f17048a.setDismissable(z10);
    }

    public CharSequence o() {
        return this.f17048a.getClassName();
    }

    public void o0(boolean z10) {
        this.f17048a.setEnabled(z10);
    }

    public void p0(CharSequence charSequence) {
        this.f17048a.setError(charSequence);
    }

    public CharSequence q() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f17048a) : this.f17048a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void q0(boolean z10) {
        this.f17048a.setFocusable(z10);
    }

    public CharSequence r() {
        return this.f17048a.getContentDescription();
    }

    public void r0(boolean z10) {
        this.f17048a.setFocused(z10);
    }

    public CharSequence s() {
        return this.f17048a.getError();
    }

    public void s0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f17048a.setHeading(z10);
        } else {
            c0(2, z10);
        }
    }

    public Bundle t() {
        return this.f17048a.getExtras();
    }

    public void t0(CharSequence charSequence) {
        this.f17048a.setHintText(charSequence);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        k(rect);
        sb.append("; boundsInParent: " + rect);
        l(rect);
        sb.append("; boundsInScreen: " + rect);
        m(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(w());
        sb.append("; className: ");
        sb.append(o());
        sb.append("; text: ");
        sb.append(y());
        sb.append("; error: ");
        sb.append(s());
        sb.append("; maxTextLength: ");
        sb.append(u());
        sb.append("; stateDescription: ");
        sb.append(x());
        sb.append("; contentDescription: ");
        sb.append(r());
        sb.append("; tooltipText: ");
        sb.append(z());
        sb.append("; viewIdResName: ");
        sb.append(B());
        sb.append("; uniqueId: ");
        sb.append(A());
        sb.append("; checkable: ");
        sb.append(F());
        sb.append("; checked: ");
        sb.append(G());
        sb.append("; focusable: ");
        sb.append(K());
        sb.append("; focused: ");
        sb.append(L());
        sb.append("; selected: ");
        sb.append(R());
        sb.append("; clickable: ");
        sb.append(H());
        sb.append("; longClickable: ");
        sb.append(O());
        sb.append("; contextClickable: ");
        sb.append(I());
        sb.append("; enabled: ");
        sb.append(J());
        sb.append("; password: ");
        sb.append(P());
        sb.append("; scrollable: " + Q());
        sb.append("; containerTitle: ");
        sb.append(q());
        sb.append("; granularScrollingSupported: ");
        sb.append(M());
        sb.append("; importantForAccessibility: ");
        sb.append(N());
        sb.append("; visible: ");
        sb.append(U());
        sb.append("; isTextSelectable: ");
        sb.append(T());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(D());
        sb.append("; [");
        List listG = g();
        for (int i10 = 0; i10 < listG.size(); i10++) {
            a aVar = (a) listG.get(i10);
            String strH = h(aVar.b());
            if (strH.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                strH = aVar.c().toString();
            }
            sb.append(strH);
            if (i10 != listG.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public int u() {
        return this.f17048a.getMaxTextLength();
    }

    public void u0(View view) {
        this.f17048a.setLabelFor(view);
    }

    public int v() {
        return this.f17048a.getMovementGranularities();
    }

    public void v0(boolean z10) {
        this.f17048a.setLongClickable(z10);
    }

    public CharSequence w() {
        return this.f17048a.getPackageName();
    }

    public void w0(int i10) {
        this.f17048a.setMaxTextLength(i10);
    }

    public CharSequence x() {
        return Build.VERSION.SDK_INT >= 30 ? b.a(this.f17048a) : this.f17048a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void x0(int i10) {
        this.f17048a.setMovementGranularities(i10);
    }

    public CharSequence y() {
        if (!C()) {
            return this.f17048a.getText();
        }
        List listF = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listF2 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listF3 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listF4 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f17048a.getText(), 0, this.f17048a.getText().length()));
        for (int i10 = 0; i10 < listF.size(); i10++) {
            spannableString.setSpan(new r0.a(((Integer) listF4.get(i10)).intValue(), this, t().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listF.get(i10)).intValue(), ((Integer) listF2.get(i10)).intValue(), ((Integer) listF3.get(i10)).intValue());
        }
        return spannableString;
    }

    public void y0(CharSequence charSequence) {
        this.f17048a.setPackageName(charSequence);
    }

    public CharSequence z() {
        return Build.VERSION.SDK_INT >= 28 ? this.f17048a.getTooltipText() : this.f17048a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void z0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f17048a.setPaneTitle(charSequence);
        } else {
            this.f17048a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public void Z() {
    }

    public void e(CharSequence charSequence, View view) {
    }
}
