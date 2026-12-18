package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
interface e {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void a(u2.b bVar, Exception exc, com.bumptech.glide.load.data.d dVar, DataSource dataSource);

        void c(u2.b bVar, Object obj, com.bumptech.glide.load.data.d dVar, DataSource dataSource, u2.b bVar2);

        void d();
    }

    boolean b();

    void cancel();
}
