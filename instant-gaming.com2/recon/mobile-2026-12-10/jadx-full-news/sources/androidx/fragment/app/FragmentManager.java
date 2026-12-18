package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.r0;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentManager {
    private static boolean S = false;
    private h.b D;
    private h.b E;
    private h.b F;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private ArrayList M;
    private ArrayList N;
    private ArrayList O;
    private d0 P;
    private FragmentStrictMode.b Q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3606b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f3608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f3609e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OnBackPressedDispatcher f3611g;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList f3617m;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private u f3626v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r f3627w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Fragment f3628x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Fragment f3629y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f3605a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g0 f3607c = new g0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f3610f = new v(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.activity.e0 f3612h = new b(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f3613i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f3614j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map f3615k = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f3616l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final w f3618n = new w(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CopyOnWriteArrayList f3619o = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p0.a f3620p = new p0.a() { // from class: androidx.fragment.app.x
        @Override // p0.a
        public final void accept(Object obj) {
            FragmentManager.e(this.f3865a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p0.a f3621q = new p0.a() { // from class: androidx.fragment.app.y
        @Override // p0.a
        public final void accept(Object obj) {
            FragmentManager.a(this.f3866a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p0.a f3622r = new p0.a() { // from class: androidx.fragment.app.z
        @Override // p0.a
        public final void accept(Object obj) {
            FragmentManager.d(this.f3867a, (androidx.core.app.j) obj);
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p0.a f3623s = new p0.a() { // from class: androidx.fragment.app.a0
        @Override // p0.a
        public final void accept(Object obj) {
            FragmentManager.c(this.f3706a, (androidx.core.app.t) obj);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final q0.a0 f3624t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f3625u = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private t f3630z = null;
    private t A = new d();
    private q0 B = null;
    private q0 C = new e();
    ArrayDeque G = new ArrayDeque();
    private Runnable R = new f();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements h.a {
        a() {
        }

        @Override // h.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.G.pollFirst();
            if (launchedFragmentInfo == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfo.f3631a;
            int i11 = launchedFragmentInfo.f3632c;
            Fragment fragmentI = FragmentManager.this.f3607c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onRequestPermissionsResult(i11, strArr, iArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends androidx.activity.e0 {
        b(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.e0
        public void d() {
            FragmentManager.this.D0();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c implements q0.a0 {
        c() {
        }

        @Override // q0.a0
        public boolean a(MenuItem menuItem) {
            return FragmentManager.this.I(menuItem);
        }

        @Override // q0.a0
        public void b(Menu menu) {
            FragmentManager.this.J(menu);
        }

        @Override // q0.a0
        public void c(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.B(menu, menuInflater);
        }

        @Override // q0.a0
        public void d(Menu menu) {
            FragmentManager.this.N(menu);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d extends t {
        d() {
        }

        @Override // androidx.fragment.app.t
        public Fragment a(ClassLoader classLoader, String str) {
            return FragmentManager.this.u0().b(FragmentManager.this.u0().f(), str, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class e implements q0 {
        e() {
        }

        @Override // androidx.fragment.app.q0
        public SpecialEffectsController a(ViewGroup viewGroup) {
            return new DefaultSpecialEffectsController(viewGroup);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.Z(true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class g implements e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f3639a;

        g(Fragment fragment) {
            this.f3639a = fragment;
        }

        @Override // androidx.fragment.app.e0
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            this.f3639a.onAttachFragment(fragment);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class h implements h.a {
        h() {
        }

        @Override // h.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.G.pollLast();
            if (launchedFragmentInfo == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfo.f3631a;
            int i10 = launchedFragmentInfo.f3632c;
            Fragment fragmentI = FragmentManager.this.f3607c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onActivityResult(i10, activityResult.b(), activityResult.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class i implements h.a {
        i() {
        }

        @Override // h.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.G.pollFirst();
            if (launchedFragmentInfo == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfo.f3631a;
            int i10 = launchedFragmentInfo.f3632c;
            Fragment fragmentI = FragmentManager.this.f3607c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onActivityResult(i10, activityResult.b(), activityResult.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class j extends i.a {
        j() {
        }

        @Override // i.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentA = intentSenderRequest.a();
            if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.a(intentSenderRequest.d()).b(null).c(intentSenderRequest.c(), intentSenderRequest.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.H0(2)) {
                intent.toString();
            }
            return intent;
        }

        @Override // i.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult c(int i10, Intent intent) {
            return new ActivityResult(i10, intent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface l {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class m implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f3643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f3644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f3645c;

        m(String str, int i10, int i11) {
            this.f3643a = str;
            this.f3644b = i10;
            this.f3645c = i11;
        }

        @Override // androidx.fragment.app.FragmentManager.l
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = FragmentManager.this.f3629y;
            if (fragment == null || this.f3644b >= 0 || this.f3643a != null || !fragment.getChildFragmentManager().X0()) {
                return FragmentManager.this.a1(arrayList, arrayList2, this.f3643a, this.f3644b, this.f3645c);
            }
            return false;
        }
    }

    static Fragment B0(View view) {
        Object tag = view.getTag(i1.b.f13636a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean H0(int i10) {
        return S || Log.isLoggable("FragmentManager", i10);
    }

    private boolean I0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.o();
    }

    private boolean J0() {
        Fragment fragment = this.f3628x;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f3628x.getParentFragmentManager().J0();
    }

    private void K(Fragment fragment) {
        if (fragment == null || !fragment.equals(e0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    private void R(int i10) {
        try {
            this.f3606b = true;
            this.f3607c.d(i10);
            S0(i10, false);
            Iterator it = s().iterator();
            while (it.hasNext()) {
                ((SpecialEffectsController) it.next()).n();
            }
            this.f3606b = false;
            Z(true);
        } catch (Throwable th) {
            this.f3606b = false;
            throw th;
        }
    }

    private void U() {
        if (this.L) {
            this.L = false;
            p1();
        }
    }

    private void W() {
        Iterator it = s().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).n();
        }
    }

    private void Y(boolean z10) {
        if (this.f3606b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f3626v == null) {
            if (!this.K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f3626v.g().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10) {
            p();
        }
        if (this.M == null) {
            this.M = new ArrayList();
            this.N = new ArrayList();
        }
    }

    private boolean Z0(String str, int i10, int i11) {
        Z(false);
        Y(true);
        Fragment fragment = this.f3629y;
        if (fragment != null && i10 < 0 && str == null && fragment.getChildFragmentManager().X0()) {
            return true;
        }
        boolean zA1 = a1(this.M, this.N, str, i10, i11);
        if (zA1) {
            this.f3606b = true;
            try {
                d1(this.M, this.N);
                q();
            } catch (Throwable th) {
                q();
                throw th;
            }
        }
        s1();
        U();
        this.f3607c.b();
        return zA1;
    }

    public static /* synthetic */ void a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.J0() && num.intValue() == 80) {
            fragmentManager.E(false);
        }
    }

    private static void b0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        while (i10 < i11) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                aVar.r(-1);
                aVar.w();
            } else {
                aVar.r(1);
                aVar.v();
            }
            i10++;
        }
    }

    public static /* synthetic */ void c(FragmentManager fragmentManager, androidx.core.app.t tVar) {
        if (fragmentManager.J0()) {
            fragmentManager.M(tVar.a(), false);
        }
    }

    private void c0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        ArrayList arrayList3;
        boolean z10 = ((androidx.fragment.app.a) arrayList.get(i10)).f3764r;
        ArrayList arrayList4 = this.O;
        if (arrayList4 == null) {
            this.O = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.O.addAll(this.f3607c.o());
        Fragment fragmentY0 = y0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i12);
            fragmentY0 = !((Boolean) arrayList2.get(i12)).booleanValue() ? aVar.x(this.O, fragmentY0) : aVar.A(this.O, fragmentY0);
            z11 = z11 || aVar.f3755i;
        }
        this.O.clear();
        if (!z10 && this.f3625u >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                ArrayList arrayList5 = ((androidx.fragment.app.a) arrayList.get(i13)).f3749c;
                int size = arrayList5.size();
                int i14 = 0;
                while (i14 < size) {
                    Object obj = arrayList5.get(i14);
                    i14++;
                    Fragment fragment = ((h0.a) obj).f3767b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f3607c.r(u(fragment));
                    }
                }
            }
        }
        b0(arrayList, arrayList2, i10, i11);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i11 - 1)).booleanValue();
        if (z11 && (arrayList3 = this.f3617m) != null && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i15 = 0;
            while (i15 < size2) {
                Object obj2 = arrayList.get(i15);
                i15++;
                linkedHashSet.addAll(m0((androidx.fragment.app.a) obj2));
            }
            ArrayList arrayList6 = this.f3617m;
            int size3 = arrayList6.size();
            int i16 = 0;
            while (i16 < size3) {
                Object obj3 = arrayList6.get(i16);
                i16++;
                android.support.v4.media.a.a(obj3);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
            ArrayList arrayList7 = this.f3617m;
            int size4 = arrayList7.size();
            int i17 = 0;
            while (i17 < size4) {
                Object obj4 = arrayList7.get(i17);
                i17++;
                android.support.v4.media.a.a(obj4);
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    throw null;
                }
            }
        }
        for (int i18 = i10; i18 < i11; i18++) {
            androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) arrayList.get(i18);
            if (zBooleanValue) {
                for (int size5 = aVar2.f3749c.size() - 1; size5 >= 0; size5--) {
                    Fragment fragment2 = ((h0.a) aVar2.f3749c.get(size5)).f3767b;
                    if (fragment2 != null) {
                        u(fragment2).m();
                    }
                }
            } else {
                ArrayList arrayList8 = aVar2.f3749c;
                int size6 = arrayList8.size();
                int i19 = 0;
                while (i19 < size6) {
                    Object obj5 = arrayList8.get(i19);
                    i19++;
                    Fragment fragment3 = ((h0.a) obj5).f3767b;
                    if (fragment3 != null) {
                        u(fragment3).m();
                    }
                }
            }
        }
        S0(this.f3625u, true);
        for (SpecialEffectsController specialEffectsController : t(arrayList, i10, i11)) {
            specialEffectsController.v(zBooleanValue);
            specialEffectsController.t();
            specialEffectsController.k();
        }
        while (i10 < i11) {
            androidx.fragment.app.a aVar3 = (androidx.fragment.app.a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue() && aVar3.f3704v >= 0) {
                aVar3.f3704v = -1;
            }
            aVar3.z();
            i10++;
        }
        if (z11) {
            f1();
        }
    }

    public static /* synthetic */ void d(FragmentManager fragmentManager, androidx.core.app.j jVar) {
        if (fragmentManager.J0()) {
            fragmentManager.F(jVar.a(), false);
        }
    }

    private void d1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!((androidx.fragment.app.a) arrayList.get(i10)).f3764r) {
                if (i11 != i10) {
                    c0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                    while (i11 < size && ((Boolean) arrayList2.get(i11)).booleanValue() && !((androidx.fragment.app.a) arrayList.get(i11)).f3764r) {
                        i11++;
                    }
                }
                c0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            c0(arrayList, arrayList2, i11, size);
        }
    }

    public static /* synthetic */ void e(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.J0()) {
            fragmentManager.y(configuration, false);
        }
    }

    private int f0(String str, int i10, boolean z10) {
        ArrayList arrayList = this.f3608d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f3608d.size() - 1;
        }
        int size = this.f3608d.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.f3608d.get(size);
            if ((str != null && str.equals(aVar.y())) || (i10 >= 0 && i10 == aVar.f3704v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f3608d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) this.f3608d.get(size - 1);
            if ((str == null || !str.equals(aVar2.y())) && (i10 < 0 || i10 != aVar2.f3704v)) {
                break;
            }
            size--;
        }
        return size;
    }

    private void f1() {
        ArrayList arrayList = this.f3617m;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        android.support.v4.media.a.a(this.f3617m.get(0));
        throw null;
    }

    static int h1(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 == 8194) {
            return 4097;
        }
        if (i10 == 8197) {
            return 4100;
        }
        if (i10 != 4099) {
            return i10 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    static FragmentManager j0(View view) {
        p pVar;
        Fragment fragmentK0 = k0(view);
        if (fragmentK0 != null) {
            if (fragmentK0.isAdded()) {
                return fragmentK0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentK0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                pVar = null;
                break;
            }
            if (context instanceof p) {
                pVar = (p) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (pVar != null) {
            return pVar.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    static Fragment k0(View view) {
        while (view != null) {
            Fragment fragmentB0 = B0(view);
            if (fragmentB0 != null) {
                return fragmentB0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void l0() {
        Iterator it = s().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).o();
        }
    }

    private Set m0(androidx.fragment.app.a aVar) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < aVar.f3749c.size(); i10++) {
            Fragment fragment = ((h0.a) aVar.f3749c.get(i10)).f3767b;
            if (fragment != null && aVar.f3755i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    private boolean n0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f3605a) {
            if (this.f3605a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f3605a.size();
                boolean zA = false;
                for (int i10 = 0; i10 < size; i10++) {
                    zA |= ((l) this.f3605a.get(i10)).a(arrayList, arrayList2);
                }
                this.f3605a.clear();
                this.f3626v.g().removeCallbacks(this.R);
                return zA;
            } catch (Throwable th) {
                this.f3605a.clear();
                this.f3626v.g().removeCallbacks(this.R);
                throw th;
            }
        }
    }

    private void n1(Fragment fragment) {
        ViewGroup viewGroupR0 = r0(fragment);
        if (viewGroupR0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        int i10 = i1.b.f13638c;
        if (viewGroupR0.getTag(i10) == null) {
            viewGroupR0.setTag(i10, fragment);
        }
        ((Fragment) viewGroupR0.getTag(i10)).setPopDirection(fragment.getPopDirection());
    }

    private void p() {
        if (O0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private d0 p0(Fragment fragment) {
        return this.P.j(fragment);
    }

    private void p1() {
        Iterator it = this.f3607c.k().iterator();
        while (it.hasNext()) {
            V0((f0) it.next());
        }
    }

    private void q() {
        this.f3606b = false;
        this.N.clear();
        this.M.clear();
    }

    private void q1(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new m0("FragmentManager"));
        u uVar = this.f3626v;
        try {
            if (uVar != null) {
                uVar.h("  ", null, printWriter, new String[0]);
            } else {
                V("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    private void r() {
        boolean zN;
        u uVar = this.f3626v;
        if (uVar instanceof r0) {
            zN = this.f3607c.p().n();
        } else {
            zN = uVar.f() instanceof Activity ? !((Activity) this.f3626v.f()).isChangingConfigurations() : true;
        }
        if (zN) {
            Iterator it = this.f3614j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).f3546a.iterator();
                while (it2.hasNext()) {
                    this.f3607c.p().g((String) it2.next(), false);
                }
            }
        }
    }

    private ViewGroup r0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f3627w.d()) {
            View viewC = this.f3627w.c(fragment.mContainerId);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    private Set s() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f3607c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((f0) it.next()).k().mContainer;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.s(viewGroup, z0()));
            }
        }
        return hashSet;
    }

    private void s1() {
        synchronized (this.f3605a) {
            try {
                if (this.f3605a.isEmpty()) {
                    this.f3612h.j(o0() > 0 && M0(this.f3628x));
                } else {
                    this.f3612h.j(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Set t(ArrayList arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            ArrayList arrayList2 = ((androidx.fragment.app.a) arrayList.get(i10)).f3749c;
            int size = arrayList2.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList2.get(i12);
                i12++;
                Fragment fragment = ((h0.a) obj).f3767b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(SpecialEffectsController.r(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    void A() {
        this.I = false;
        this.J = false;
        this.P.p(false);
        R(1);
    }

    public FragmentStrictMode.b A0() {
        return this.Q;
    }

    boolean B(Menu menu, MenuInflater menuInflater) {
        if (this.f3625u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z10 = false;
        for (Fragment fragment : this.f3607c.o()) {
            if (fragment != null && L0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z10 = true;
            }
        }
        if (this.f3609e != null) {
            for (int i10 = 0; i10 < this.f3609e.size(); i10++) {
                Fragment fragment2 = (Fragment) this.f3609e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f3609e = arrayList;
        return z10;
    }

    void C() {
        this.K = true;
        Z(true);
        W();
        r();
        R(-1);
        Object obj = this.f3626v;
        if (obj instanceof d0.c) {
            ((d0.c) obj).removeOnTrimMemoryListener(this.f3621q);
        }
        Object obj2 = this.f3626v;
        if (obj2 instanceof d0.b) {
            ((d0.b) obj2).removeOnConfigurationChangedListener(this.f3620p);
        }
        Object obj3 = this.f3626v;
        if (obj3 instanceof androidx.core.app.q) {
            ((androidx.core.app.q) obj3).removeOnMultiWindowModeChangedListener(this.f3622r);
        }
        Object obj4 = this.f3626v;
        if (obj4 instanceof androidx.core.app.r) {
            ((androidx.core.app.r) obj4).removeOnPictureInPictureModeChangedListener(this.f3623s);
        }
        Object obj5 = this.f3626v;
        if ((obj5 instanceof q0.v) && this.f3628x == null) {
            ((q0.v) obj5).removeMenuProvider(this.f3624t);
        }
        this.f3626v = null;
        this.f3627w = null;
        this.f3628x = null;
        if (this.f3611g != null) {
            this.f3612h.h();
            this.f3611g = null;
        }
        h.b bVar = this.D;
        if (bVar != null) {
            bVar.d();
            this.E.d();
            this.F.d();
        }
    }

    androidx.lifecycle.q0 C0(Fragment fragment) {
        return this.P.m(fragment);
    }

    void D() {
        R(1);
    }

    void D0() {
        Z(true);
        if (this.f3612h.g()) {
            X0();
        } else {
            this.f3611g.k();
        }
    }

    void E(boolean z10) {
        if (z10 && (this.f3626v instanceof d0.c)) {
            q1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f3607c.o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z10) {
                    fragment.mChildFragmentManager.E(true);
                }
            }
        }
    }

    void E0(Fragment fragment) {
        if (H0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        n1(fragment);
    }

    void F(boolean z10, boolean z11) {
        if (z11 && (this.f3626v instanceof androidx.core.app.q)) {
            q1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f3607c.o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.F(z10, true);
                }
            }
        }
    }

    void F0(Fragment fragment) {
        if (fragment.mAdded && I0(fragment)) {
            this.H = true;
        }
    }

    void G(Fragment fragment) {
        Iterator it = this.f3619o.iterator();
        while (it.hasNext()) {
            ((e0) it.next()).a(this, fragment);
        }
    }

    public boolean G0() {
        return this.K;
    }

    void H() {
        for (Fragment fragment : this.f3607c.l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.H();
            }
        }
    }

    boolean I(MenuItem menuItem) {
        if (this.f3625u < 1) {
            return false;
        }
        for (Fragment fragment : this.f3607c.o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void J(Menu menu) {
        if (this.f3625u < 1) {
            return;
        }
        for (Fragment fragment : this.f3607c.o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    boolean K0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    void L() {
        R(5);
    }

    boolean L0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    void M(boolean z10, boolean z11) {
        if (z11 && (this.f3626v instanceof androidx.core.app.r)) {
            q1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f3607c.o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.M(z10, true);
                }
            }
        }
    }

    boolean M0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.y0()) && M0(fragmentManager.f3628x);
    }

    boolean N(Menu menu) {
        boolean z10 = false;
        if (this.f3625u < 1) {
            return false;
        }
        for (Fragment fragment : this.f3607c.o()) {
            if (fragment != null && L0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    boolean N0(int i10) {
        return this.f3625u >= i10;
    }

    void O() {
        s1();
        K(this.f3629y);
    }

    public boolean O0() {
        return this.I || this.J;
    }

    void P() {
        this.I = false;
        this.J = false;
        this.P.p(false);
        R(7);
    }

    void P0(Fragment fragment, String[] strArr, int i10) {
        if (this.F == null) {
            this.f3626v.k(fragment, strArr, i10);
            return;
        }
        this.G.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        this.F.b(strArr);
    }

    void Q() {
        this.I = false;
        this.J = false;
        this.P.p(false);
        R(5);
    }

    void Q0(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (this.D == null) {
            this.f3626v.m(fragment, intent, i10, bundle);
            return;
        }
        this.G.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.D.b(intent);
    }

    void R0(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        if (this.E == null) {
            this.f3626v.n(fragment, intentSender, i10, intent, i11, i12, i13, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (H0(2)) {
                bundle.toString();
                intent.toString();
                Objects.toString(fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        IntentSenderRequest intentSenderRequestA = new IntentSenderRequest.a(intentSender).b(intent).c(i12, i11).a();
        this.G.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        if (H0(2)) {
            fragment.toString();
        }
        this.E.b(intentSenderRequestA);
    }

    void S() {
        this.J = true;
        this.P.p(true);
        R(4);
    }

    void S0(int i10, boolean z10) {
        u uVar;
        if (this.f3626v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f3625u) {
            this.f3625u = i10;
            this.f3607c.t();
            p1();
            if (this.H && (uVar = this.f3626v) != null && this.f3625u == 7) {
                uVar.o();
                this.H = false;
            }
        }
    }

    void T() {
        R(2);
    }

    void T0() {
        if (this.f3626v == null) {
            return;
        }
        this.I = false;
        this.J = false;
        this.P.p(false);
        for (Fragment fragment : this.f3607c.o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    void U0(FragmentContainerView fragmentContainerView) {
        View view;
        for (f0 f0Var : this.f3607c.k()) {
            Fragment fragmentK = f0Var.k();
            if (fragmentK.mContainerId == fragmentContainerView.getId() && (view = fragmentK.mView) != null && view.getParent() == null) {
                fragmentK.mContainer = fragmentContainerView;
                f0Var.b();
            }
        }
    }

    public void V(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f3607c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f3609e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                Fragment fragment = (Fragment) this.f3609e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList arrayList2 = this.f3608d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.f3608d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.t(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f3613i.get());
        synchronized (this.f3605a) {
            try {
                int size3 = this.f3605a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        l lVar = (l) this.f3605a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(lVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f3626v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f3627w);
        if (this.f3628x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f3628x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f3625u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.I);
        printWriter.print(" mStopped=");
        printWriter.print(this.J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.K);
        if (this.H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.H);
        }
    }

    void V0(f0 f0Var) {
        Fragment fragmentK = f0Var.k();
        if (fragmentK.mDeferStart) {
            if (this.f3606b) {
                this.L = true;
            } else {
                fragmentK.mDeferStart = false;
                f0Var.m();
            }
        }
    }

    void W0(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            X(new m(null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    void X(l lVar, boolean z10) {
        if (!z10) {
            if (this.f3626v == null) {
                if (!this.K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            p();
        }
        synchronized (this.f3605a) {
            try {
                if (this.f3626v == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f3605a.add(lVar);
                    j1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean X0() {
        return Z0(null, -1, 0);
    }

    public boolean Y0(int i10, int i11) {
        if (i10 >= 0) {
            return Z0(null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    boolean Z(boolean z10) {
        Y(z10);
        boolean z11 = false;
        while (n0(this.M, this.N)) {
            z11 = true;
            this.f3606b = true;
            try {
                d1(this.M, this.N);
                q();
            } catch (Throwable th) {
                q();
                throw th;
            }
        }
        s1();
        U();
        this.f3607c.b();
        return z11;
    }

    void a0(l lVar, boolean z10) {
        if (z10 && (this.f3626v == null || this.K)) {
            return;
        }
        Y(z10);
        if (lVar.a(this.M, this.N)) {
            this.f3606b = true;
            try {
                d1(this.M, this.N);
                q();
            } catch (Throwable th) {
                q();
                throw th;
            }
        }
        s1();
        U();
        this.f3607c.b();
    }

    boolean a1(ArrayList arrayList, ArrayList arrayList2, String str, int i10, int i11) {
        int iF0 = f0(str, i10, (i11 & 1) != 0);
        if (iF0 < 0) {
            return false;
        }
        for (int size = this.f3608d.size() - 1; size >= iF0; size--) {
            arrayList.add((androidx.fragment.app.a) this.f3608d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public void b1(k kVar, boolean z10) {
        this.f3618n.o(kVar, z10);
    }

    void c1(Fragment fragment) {
        if (H0(2)) {
            Objects.toString(fragment);
            int i10 = fragment.mBackStackNesting;
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.f3607c.u(fragment);
        if (I0(fragment)) {
            this.H = true;
        }
        fragment.mRemoving = true;
        n1(fragment);
    }

    public boolean d0() {
        boolean Z = Z(true);
        l0();
        return Z;
    }

    Fragment e0(String str) {
        return this.f3607c.f(str);
    }

    void e1(Fragment fragment) {
        this.P.o(fragment);
    }

    void g(androidx.fragment.app.a aVar) {
        if (this.f3608d == null) {
            this.f3608d = new ArrayList();
        }
        this.f3608d.add(aVar);
    }

    public Fragment g0(int i10) {
        return this.f3607c.g(i10);
    }

    void g1(Parcelable parcelable) {
        f0 f0Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f3626v.f().getClassLoader());
                this.f3615k.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f3626v.f().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f3607c.x(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE);
        if (fragmentManagerState == null) {
            return;
        }
        this.f3607c.v();
        ArrayList arrayList = fragmentManagerState.f3647a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Bundle bundleB = this.f3607c.B((String) obj, null);
            if (bundleB != null) {
                Fragment fragmentI = this.P.i(((FragmentState) bundleB.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE)).f3656c);
                if (fragmentI != null) {
                    if (H0(2)) {
                        fragmentI.toString();
                    }
                    f0Var = new f0(this.f3618n, this.f3607c, fragmentI, bundleB);
                } else {
                    f0Var = new f0(this.f3618n, this.f3607c, this.f3626v.f().getClassLoader(), s0(), bundleB);
                }
                Fragment fragmentK = f0Var.k();
                fragmentK.mSavedFragmentState = bundleB;
                fragmentK.mFragmentManager = this;
                if (H0(2)) {
                    fragmentK.toString();
                }
                f0Var.o(this.f3626v.f().getClassLoader());
                this.f3607c.r(f0Var);
                f0Var.s(this.f3625u);
            }
        }
        for (Fragment fragment : this.P.l()) {
            if (!this.f3607c.c(fragment.mWho)) {
                if (H0(2)) {
                    fragment.toString();
                    Objects.toString(fragmentManagerState.f3647a);
                }
                this.P.o(fragment);
                fragment.mFragmentManager = this;
                f0 f0Var2 = new f0(this.f3618n, this.f3607c, fragment);
                f0Var2.s(1);
                f0Var2.m();
                fragment.mRemoving = true;
                f0Var2.m();
            }
        }
        this.f3607c.w(fragmentManagerState.f3648c);
        if (fragmentManagerState.f3649e != null) {
            this.f3608d = new ArrayList(fragmentManagerState.f3649e.length);
            int i11 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f3649e;
                if (i11 >= backStackRecordStateArr.length) {
                    break;
                }
                androidx.fragment.app.a aVarB = backStackRecordStateArr[i11].b(this);
                if (H0(2)) {
                    int i12 = aVarB.f3704v;
                    aVarB.toString();
                    PrintWriter printWriter = new PrintWriter(new m0("FragmentManager"));
                    aVarB.u("  ", printWriter, false);
                    printWriter.close();
                }
                this.f3608d.add(aVarB);
                i11++;
            }
        } else {
            this.f3608d = null;
        }
        this.f3613i.set(fragmentManagerState.f3650h);
        String str3 = fragmentManagerState.f3651i;
        if (str3 != null) {
            Fragment fragmentE0 = e0(str3);
            this.f3629y = fragmentE0;
            K(fragmentE0);
        }
        ArrayList arrayList2 = fragmentManagerState.f3652j;
        if (arrayList2 != null) {
            for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                this.f3614j.put((String) arrayList2.get(i13), (BackStackState) fragmentManagerState.f3653k.get(i13));
            }
        }
        this.G = new ArrayDeque(fragmentManagerState.f3654l);
    }

    f0 h(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            FragmentStrictMode.f(fragment, str);
        }
        if (H0(2)) {
            fragment.toString();
        }
        f0 f0VarU = u(fragment);
        fragment.mFragmentManager = this;
        this.f3607c.r(f0VarU);
        if (!fragment.mDetached) {
            this.f3607c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (I0(fragment)) {
                this.H = true;
            }
        }
        return f0VarU;
    }

    public Fragment h0(String str) {
        return this.f3607c.h(str);
    }

    public void i(e0 e0Var) {
        this.f3619o.add(e0Var);
    }

    Fragment i0(String str) {
        return this.f3607c.i(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle i1() {
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle = new Bundle();
        l0();
        W();
        Z(true);
        this.I = true;
        this.P.p(true);
        ArrayList arrayListY = this.f3607c.y();
        HashMap mapM = this.f3607c.m();
        if (mapM.isEmpty()) {
            H0(2);
            return bundle;
        }
        ArrayList arrayListZ = this.f3607c.z();
        ArrayList arrayList = this.f3608d;
        if (arrayList == null || (size = arrayList.size()) <= 0) {
            backStackRecordStateArr = null;
        } else {
            backStackRecordStateArr = new BackStackRecordState[size];
            for (int i10 = 0; i10 < size; i10++) {
                backStackRecordStateArr[i10] = new BackStackRecordState((androidx.fragment.app.a) this.f3608d.get(i10));
                if (H0(2)) {
                    Objects.toString(this.f3608d.get(i10));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f3647a = arrayListY;
        fragmentManagerState.f3648c = arrayListZ;
        fragmentManagerState.f3649e = backStackRecordStateArr;
        fragmentManagerState.f3650h = this.f3613i.get();
        Fragment fragment = this.f3629y;
        if (fragment != null) {
            fragmentManagerState.f3651i = fragment.mWho;
        }
        fragmentManagerState.f3652j.addAll(this.f3614j.keySet());
        fragmentManagerState.f3653k.addAll(this.f3614j.values());
        fragmentManagerState.f3654l = new ArrayList(this.G);
        bundle.putParcelable(RemoteConfigConstants.ResponseFieldKey.STATE, fragmentManagerState);
        for (String str : this.f3615k.keySet()) {
            bundle.putBundle("result_" + str, (Bundle) this.f3615k.get(str));
        }
        for (String str2 : mapM.keySet()) {
            bundle.putBundle("fragment_" + str2, (Bundle) mapM.get(str2));
        }
        return bundle;
    }

    void j(Fragment fragment) {
        this.P.e(fragment);
    }

    void j1() {
        synchronized (this.f3605a) {
            try {
                if (this.f3605a.size() == 1) {
                    this.f3626v.g().removeCallbacks(this.R);
                    this.f3626v.g().post(this.R);
                    s1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    int k() {
        return this.f3613i.getAndIncrement();
    }

    void k1(Fragment fragment, boolean z10) {
        ViewGroup viewGroupR0 = r0(fragment);
        if (viewGroupR0 == null || !(viewGroupR0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupR0).setDrawDisappearingViewsLast(!z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void l(u uVar, r rVar, Fragment fragment) {
        String str;
        if (this.f3626v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f3626v = uVar;
        this.f3627w = rVar;
        this.f3628x = fragment;
        if (fragment != null) {
            i(new g(fragment));
        } else if (uVar instanceof e0) {
            i((e0) uVar);
        }
        if (this.f3628x != null) {
            s1();
        }
        if (uVar instanceof androidx.activity.g0) {
            androidx.activity.g0 g0Var = (androidx.activity.g0) uVar;
            OnBackPressedDispatcher onBackPressedDispatcher = g0Var.getOnBackPressedDispatcher();
            this.f3611g = onBackPressedDispatcher;
            androidx.lifecycle.n nVar = g0Var;
            if (fragment != null) {
                nVar = fragment;
            }
            onBackPressedDispatcher.h(nVar, this.f3612h);
        }
        if (fragment != null) {
            this.P = fragment.mFragmentManager.p0(fragment);
        } else if (uVar instanceof r0) {
            this.P = d0.k(((r0) uVar).getViewModelStore());
        } else {
            this.P = new d0(false);
        }
        this.P.p(O0());
        this.f3607c.A(this.P);
        Object obj = this.f3626v;
        if ((obj instanceof w1.i) && fragment == null) {
            w1.f savedStateRegistry = ((w1.i) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new w1.f.b() { // from class: androidx.fragment.app.b0
                @Override // w1.f.b
                public final Bundle a() {
                    return this.f3710a.i1();
                }
            });
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                g1(bundleA);
            }
        }
        Object obj2 = this.f3626v;
        if (obj2 instanceof h.d) {
            ActivityResultRegistry activityResultRegistry = ((h.d) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.D = activityResultRegistry.m(str2 + "StartActivityForResult", new i.e(), new h());
            this.E = activityResultRegistry.m(str2 + "StartIntentSenderForResult", new j(), new i());
            this.F = activityResultRegistry.m(str2 + "RequestPermissions", new i.c(), new a());
        }
        Object obj3 = this.f3626v;
        if (obj3 instanceof d0.b) {
            ((d0.b) obj3).addOnConfigurationChangedListener(this.f3620p);
        }
        Object obj4 = this.f3626v;
        if (obj4 instanceof d0.c) {
            ((d0.c) obj4).addOnTrimMemoryListener(this.f3621q);
        }
        Object obj5 = this.f3626v;
        if (obj5 instanceof androidx.core.app.q) {
            ((androidx.core.app.q) obj5).addOnMultiWindowModeChangedListener(this.f3622r);
        }
        Object obj6 = this.f3626v;
        if (obj6 instanceof androidx.core.app.r) {
            ((androidx.core.app.r) obj6).addOnPictureInPictureModeChangedListener(this.f3623s);
        }
        Object obj7 = this.f3626v;
        if ((obj7 instanceof q0.v) && fragment == null) {
            ((q0.v) obj7).addMenuProvider(this.f3624t);
        }
    }

    void l1(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(e0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void m(Fragment fragment) {
        if (H0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f3607c.a(fragment);
            if (H0(2)) {
                fragment.toString();
            }
            if (I0(fragment)) {
                this.H = true;
            }
        }
    }

    void m1(Fragment fragment) {
        if (fragment == null || (fragment.equals(e0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f3629y;
            this.f3629y = fragment;
            K(fragment2);
            K(this.f3629y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public h0 n() {
        return new androidx.fragment.app.a(this);
    }

    boolean o() {
        boolean zI0 = false;
        for (Fragment fragment : this.f3607c.l()) {
            if (fragment != null) {
                zI0 = I0(fragment);
            }
            if (zI0) {
                return true;
            }
        }
        return false;
    }

    public int o0() {
        ArrayList arrayList = this.f3608d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    void o1(Fragment fragment) {
        if (H0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    r q0() {
        return this.f3627w;
    }

    public void r1(k kVar) {
        this.f3618n.p(kVar);
    }

    public t s0() {
        t tVar = this.f3630z;
        if (tVar != null) {
            return tVar;
        }
        Fragment fragment = this.f3628x;
        return fragment != null ? fragment.mFragmentManager.s0() : this.A;
    }

    public List t0() {
        return this.f3607c.o();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f3628x;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f3628x)));
            sb.append("}");
        } else {
            u uVar = this.f3626v;
            if (uVar != null) {
                sb.append(uVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f3626v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    f0 u(Fragment fragment) {
        f0 f0VarN = this.f3607c.n(fragment.mWho);
        if (f0VarN != null) {
            return f0VarN;
        }
        f0 f0Var = new f0(this.f3618n, this.f3607c, fragment);
        f0Var.o(this.f3626v.f().getClassLoader());
        f0Var.s(this.f3625u);
        return f0Var;
    }

    public u u0() {
        return this.f3626v;
    }

    void v(Fragment fragment) {
        if (H0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (H0(2)) {
                fragment.toString();
            }
            this.f3607c.u(fragment);
            if (I0(fragment)) {
                this.H = true;
            }
            n1(fragment);
        }
    }

    LayoutInflater.Factory2 v0() {
        return this.f3610f;
    }

    void w() {
        this.I = false;
        this.J = false;
        this.P.p(false);
        R(4);
    }

    w w0() {
        return this.f3618n;
    }

    void x() {
        this.I = false;
        this.J = false;
        this.P.p(false);
        R(0);
    }

    Fragment x0() {
        return this.f3628x;
    }

    void y(Configuration configuration, boolean z10) {
        if (z10 && (this.f3626v instanceof d0.b)) {
            q1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f3607c.o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z10) {
                    fragment.mChildFragmentManager.y(configuration, true);
                }
            }
        }
    }

    public Fragment y0() {
        return this.f3629y;
    }

    boolean z(MenuItem menuItem) {
        if (this.f3625u < 1) {
            return false;
        }
        for (Fragment fragment : this.f3607c.o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    q0 z0() {
        q0 q0Var = this.B;
        if (q0Var != null) {
            return q0Var;
        }
        Fragment fragment = this.f3628x;
        return fragment != null ? fragment.mFragmentManager.z0() : this.C;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f3631a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3632c;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i10) {
                return new LaunchedFragmentInfo[i10];
            }
        }

        LaunchedFragmentInfo(String str, int i10) {
            this.f3631a = str;
            this.f3632c = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f3631a);
            parcel.writeInt(this.f3632c);
        }

        LaunchedFragmentInfo(Parcel parcel) {
            this.f3631a = parcel.readString();
            this.f3632c = parcel.readInt();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class k {
        public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        }

        @Deprecated
        public void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void onFragmentPreCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        }
    }
}
