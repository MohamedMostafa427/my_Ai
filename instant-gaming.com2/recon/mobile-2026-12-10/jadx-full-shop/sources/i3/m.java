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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f13739a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.b f13740b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class b implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FragmentManager f13743a;

        b(FragmentManager fragmentManager) {
            this.f13743a = fragmentManager;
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
            b(this.f13743a, hashSet);
            return hashSet;
        }
    }

    m(o.b bVar) {
        this.f13740b = bVar;
    }

    com.bumptech.glide.h a(Lifecycle lifecycle) {
        p3.l.b();
        return (com.bumptech.glide.h) this.f13739a.get(lifecycle);
    }

    com.bumptech.glide.h b(Context context, com.bumptech.glide.b bVar, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z10) {
        p3.l.b();
        com.bumptech.glide.h hVarA = a(lifecycle);
        if (hVarA != null) {
            return hVarA;
        }
        k kVar = new k(lifecycle);
        com.bumptech.glide.h hVarA2 = this.f13740b.a(bVar, kVar, new b(fragmentManager), context);
        this.f13739a.put(lifecycle, hVarA2);
        kVar.c(new a(lifecycle));
        if (z10) {
            hVarA2.onStart();
        }
        return hVarA2;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lifecycle f13741a;

        a(Lifecycle lifecycle) {
            this.f13741a = lifecycle;
        }

        @Override // i3.l
        public void onDestroy() {
            m.this.f13739a.remove(this.f13741a);
        }

        @Override // i3.l
        public void onStart() {
        }

        @Override // i3.l
        public void onStop() {
        }
    }
}
