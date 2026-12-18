package i3;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f13722a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.b f13723b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class b implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FragmentManager f13726a;

        b(FragmentManager fragmentManager) {
            this.f13726a = fragmentManager;
        }

        private void b(FragmentManager fragmentManager, Set set) {
            List listT0 = fragmentManager.t0();
            int size = listT0.size();
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = (Fragment) listT0.get(i10);
                b(fragment.getChildFragmentManager(), set);
                com.bumptech.glide.h hVarA = m.this.a(fragment.getLifecycle());
                if (hVarA != null) {
                    set.add(hVarA);
                }
            }
        }

        @Override // i3.p
        public Set a() {
            HashSet hashSet = new HashSet();
            b(this.f13726a, hashSet);
            return hashSet;
        }
    }

    m(o.b bVar) {
        this.f13723b = bVar;
    }

    com.bumptech.glide.h a(Lifecycle lifecycle) {
        p3.l.b();
        return (com.bumptech.glide.h) this.f13722a.get(lifecycle);
    }

    com.bumptech.glide.h b(Context context, com.bumptech.glide.b bVar, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z10) {
        p3.l.b();
        com.bumptech.glide.h hVarA = a(lifecycle);
        if (hVarA != null) {
            return hVarA;
        }
        k kVar = new k(lifecycle);
        com.bumptech.glide.h hVarA2 = this.f13723b.a(bVar, kVar, new b(fragmentManager), context);
        this.f13722a.put(lifecycle, hVarA2);
        kVar.c(new a(lifecycle));
        if (z10) {
            hVarA2.onStart();
        }
        return hVarA2;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lifecycle f13724a;

        a(Lifecycle lifecycle) {
            this.f13724a = lifecycle;
        }

        @Override // i3.l
        public void onDestroy() {
            m.this.f13722a.remove(this.f13724a);
        }

        @Override // i3.l
        public void onStart() {
        }

        @Override // i3.l
        public void onStop() {
        }
    }
}
