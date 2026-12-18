package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static b a(Bundle bundle, z1 z1Var, k3 k3Var) {
        return b(bundle, z1Var, k3Var, new d0() { // from class: com.google.android.play.core.assetpacks.i0
            @Override // com.google.android.play.core.assetpacks.d0
            public final int a(int i10, String str) {
                return i10;
            }
        });
    }

    public static b b(Bundle bundle, z1 z1Var, k3 k3Var, d0 d0Var) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        HashMap map = new HashMap();
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            map.put(str, AssetPackState.e(bundle, str, z1Var, k3Var, d0Var));
        }
        return new q0(bundle.getLong("total_bytes_to_download"), map);
    }

    public abstract Map c();

    public abstract long d();
}
