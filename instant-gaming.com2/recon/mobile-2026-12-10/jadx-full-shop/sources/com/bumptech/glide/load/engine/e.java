package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
interface e {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void a(u2.b bVar, Exception exc, com.bumptech.glide.load.data.d dVar, DataSource dataSource);

        void c(u2.b bVar, Object obj, com.bumptech.glide.load.data.d dVar, DataSource dataSource, u2.b bVar2);

        void d();
    }

    boolean b();

    void cancel();
}
