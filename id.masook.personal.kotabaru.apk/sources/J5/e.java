package J5;

import B8.g;
import H0.J;
import O0.p;
import O0.q;
import O0.r;
import O0.s;
import R0.a;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.masookpersonal.data.local.db.MasookDB_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public final class e extends J {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MasookDB_Impl f3176d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(MasookDB_Impl masookDB_Impl) {
        super(16, "f6702ebad59585d180b6c7e840d40eea", "65235c3a935accb9211d9c53b25438b9");
        this.f3176d = masookDB_Impl;
    }

    public final void a(a aVar) {
        A1.h(aVar, "CREATE TABLE IF NOT EXISTS `aktivitas_manual` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `user_id` TEXT, `aktivitas` TEXT, `waktu` TEXT, `lokasi_presensi_id` TEXT, `presensi_id` TEXT, `presensi_manual_id` TEXT, `is_manual` TEXT, FOREIGN KEY(`presensi_manual_id`) REFERENCES `presensi_manual`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        A1.h(aVar, "CREATE INDEX IF NOT EXISTS `index_aktivitas_manual_presensi_manual_id` ON `aktivitas_manual` (`presensi_manual_id`)");
        A1.h(aVar, "CREATE TABLE IF NOT EXISTS `daftar_cuti` (`cutiId` INTEGER, `tglAkhir` TEXT, `tglAwal` TEXT, `keterangan` TEXT, `fileLampiran` TEXT, `nama` TEXT, `lampiran` TEXT, `kStatus` INTEGER, `status` TEXT, `tingkat` TEXT, PRIMARY KEY(`cutiId`))");
        A1.h(aVar, "CREATE TABLE IF NOT EXISTS `history_presensi` (`id` INTEGER, `presensi_id` INTEGER, `waktu_scan` TEXT, `kode` TEXT, `label` TEXT, `latitude` TEXT, `longitude` TEXT, `nama_perangkat` TEXT, `nama_lokasi` TEXT, `alamat` TEXT, `is_manual` INTEGER, PRIMARY KEY(`id`))");
        A1.h(aVar, "CREATE TABLE IF NOT EXISTS `jadwal` (`id` INTEGER, `jadwal_detail_id` INTEGER, `version` TEXT, `hari` TEXT, `jam_datang` TEXT, `jam_pulang` TEXT, `jam_istirahat_mulai` TEXT, `jam_istirahat_selesai` TEXT, `jam_toleransi_datang` TEXT, `jam_toleransi_pulang` TEXT, `toleransi_datang` INTEGER, `toleransi_pulang` INTEGER, `toleransi_istirahat_mulai` INTEGER, `toleransi_istirahat_selesai` INTEGER, `batas_jam_datang_mulai` TEXT, `batas_jam_datang_akhir` TEXT, `batas_jam_pulang_mulai` TEXT, `batas_jam_pulang_akhir` TEXT, `batas_awal_jam_istirahat_mulai` TEXT, `batas_awal_jam_istirahat_selesai` TEXT, `batas_akhir_jam_istirahat_mulai` TEXT, `batas_akhir_jam_istirahat_selesai` TEXT, `konfigurasi_jadwal_id` INTEGER, `k_tipe_jadwal` INTEGER, `user_id` INTEGER, `latitude` REAL, `longitude` REAL, `is_radius` INTEGER, `radius` REAL, `jam_toleransi_istirahat_mulai` TEXT, `jam_toleransi_istirahat_selesai` TEXT, `k_jenis_presensi` INTEGER, `is_jadwal_disable` INTEGER, PRIMARY KEY(`id`))");
        A1.h(aVar, "CREATE TABLE IF NOT EXISTS `kuesioner` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `wkt_selesai` TEXT, `periode_id` INTEGER, `nama` TEXT, `deskripsi` TEXT, `persentase` TEXT, `url` TEXT, `mode_kuesioner` TEXT, `is_required` INTEGER, `is_sebelum_presensi` INTEGER)");
        A1.h(aVar, "CREATE TABLE IF NOT EXISTS `lokasi` (`id` INTEGER, `lokasi_presensi_id` INTEGER, `nama` TEXT, `alamat` TEXT, `organisasi_id` TEXT, `radius` TEXT, `latitude` TEXT, `longitude` TEXT, `area` TEXT, PRIMARY KEY(`id`))");
        A1.h(aVar, "CREATE TABLE IF NOT EXISTS `presensi_manual` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `user_id` INTEGER, `lokasi_presensi_id` TEXT, `kode` TEXT, `latitude` REAL, `longitude` REAL, `nama_perangkat` TEXT, `nama` TEXT, `waktu_scan` TEXT, `photo_path` TEXT)");
        A1.h(aVar, "CREATE TABLE IF NOT EXISTS `presensi_non_biometrik` (`id` INTEGER, `user_id` TEXT, `waktu_scan` TEXT, `kode` TEXT, `latitude` REAL, `longitude` REAL, `nama_perangkat` TEXT, `percobaan_ke` TEXT, PRIMARY KEY(`id`))");
        A1.h(aVar, "CREATE TABLE IF NOT EXISTS `saldo_cuti` (`cutiKategoriId` INTEGER, `sisa` INTEGER, `total` INTEGER, `nama` TEXT, `singkat` TEXT, `tglMulai` TEXT, `tglSelesai` TEXT, `digunakan` INTEGER, `maksAjuan` INTEGER, `isSaldo` INTEGER, PRIMARY KEY(`cutiKategoriId`))");
        A1.h(aVar, "CREATE TABLE IF NOT EXISTS `stat_presensi_today` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `user_id` TEXT, `organisasi_id` TEXT, `tanggal` TEXT, `status` TEXT)");
        A1.h(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        A1.h(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f6702ebad59585d180b6c7e840d40eea')");
    }

    public final void c(a aVar) {
        A1.h(aVar, "DROP TABLE IF EXISTS `aktivitas_manual`");
        A1.h(aVar, "DROP TABLE IF EXISTS `daftar_cuti`");
        A1.h(aVar, "DROP TABLE IF EXISTS `history_presensi`");
        A1.h(aVar, "DROP TABLE IF EXISTS `jadwal`");
        A1.h(aVar, "DROP TABLE IF EXISTS `kuesioner`");
        A1.h(aVar, "DROP TABLE IF EXISTS `lokasi`");
        A1.h(aVar, "DROP TABLE IF EXISTS `presensi_manual`");
        A1.h(aVar, "DROP TABLE IF EXISTS `presensi_non_biometrik`");
        A1.h(aVar, "DROP TABLE IF EXISTS `saldo_cuti`");
        A1.h(aVar, "DROP TABLE IF EXISTS `stat_presensi_today`");
    }

    public final void t(a aVar) {
        A1.h(aVar, "PRAGMA foreign_keys = ON");
        this.f3176d.q(aVar);
    }

    public final void v(a aVar) {
        C0540e2.l(aVar);
    }

    public final B2.a w(a aVar) {
        a aVar2 = aVar;
        HashMap hashMap = new HashMap(8);
        hashMap.put("id", new p("id", "INTEGER", false, 1, (String) null, 1));
        hashMap.put("user_id", new p("user_id", "TEXT", false, 0, (String) null, 1));
        hashMap.put("aktivitas", new p("aktivitas", "TEXT", false, 0, (String) null, 1));
        hashMap.put("waktu", new p("waktu", "TEXT", false, 0, (String) null, 1));
        hashMap.put("lokasi_presensi_id", new p("lokasi_presensi_id", "TEXT", false, 0, (String) null, 1));
        hashMap.put("presensi_id", new p("presensi_id", "TEXT", false, 0, (String) null, 1));
        hashMap.put("presensi_manual_id", new p("presensi_manual_id", "TEXT", false, 0, (String) null, 1));
        hashMap.put("is_manual", new p("is_manual", "TEXT", false, 0, (String) null, 1));
        HashSet hashSet = new HashSet(1);
        q qVar = r11;
        q qVar2 = new q("presensi_manual", "CASCADE", "NO ACTION", Arrays.asList(new String[]{"presensi_manual_id"}), Arrays.asList(new String[]{"id"}));
        hashSet.add(qVar);
        HashSet hashSet2 = new HashSet(1);
        hashSet2.add(new r("index_aktivitas_manual_presensi_manual_id", false, Arrays.asList(new String[]{"presensi_manual_id"}), Arrays.asList(new String[]{"ASC"})));
        s sVar = new s("aktivitas_manual", hashMap, hashSet, hashSet2);
        s p5 = g.p(aVar2, "aktivitas_manual");
        if (!sVar.equals(p5)) {
            return new B2.a(false, "aktivitas_manual(id.masook.masookpersonal.data.local.db.entites.AktivitasManual).\n Expected:\n" + sVar + "\n Found:\n" + p5, 1);
        }
        HashMap hashMap2 = new HashMap(10);
        hashMap2.put("cutiId", new p("cutiId", "INTEGER", false, 1, (String) null, 1));
        hashMap2.put("tglAkhir", new p("tglAkhir", "TEXT", false, 0, (String) null, 1));
        hashMap2.put("tglAwal", new p("tglAwal", "TEXT", false, 0, (String) null, 1));
        hashMap2.put("keterangan", new p("keterangan", "TEXT", false, 0, (String) null, 1));
        hashMap2.put("fileLampiran", new p("fileLampiran", "TEXT", false, 0, (String) null, 1));
        hashMap2.put("nama", new p("nama", "TEXT", false, 0, (String) null, 1));
        hashMap2.put("lampiran", new p("lampiran", "TEXT", false, 0, (String) null, 1));
        hashMap2.put("kStatus", new p("kStatus", "INTEGER", false, 0, (String) null, 1));
        hashMap2.put("status", new p("status", "TEXT", false, 0, (String) null, 1));
        hashMap2.put("tingkat", new p("tingkat", "TEXT", false, 0, (String) null, 1));
        s sVar2 = new s("daftar_cuti", hashMap2, new HashSet(0), new HashSet(0));
        s p7 = g.p(aVar2, "daftar_cuti");
        if (!sVar2.equals(p7)) {
            return new B2.a(false, "daftar_cuti(id.masook.masookpersonal.data.local.db.entites.DaftarCuti).\n Expected:\n" + sVar2 + "\n Found:\n" + p7, 1);
        }
        HashMap hashMap3 = new HashMap(11);
        hashMap3.put("id", new p("id", "INTEGER", false, 1, (String) null, 1));
        hashMap3.put("presensi_id", new p("presensi_id", "INTEGER", false, 0, (String) null, 1));
        hashMap3.put("waktu_scan", new p("waktu_scan", "TEXT", false, 0, (String) null, 1));
        hashMap3.put("kode", new p("kode", "TEXT", false, 0, (String) null, 1));
        hashMap3.put("label", new p("label", "TEXT", false, 0, (String) null, 1));
        hashMap3.put("latitude", new p("latitude", "TEXT", false, 0, (String) null, 1));
        hashMap3.put("longitude", new p("longitude", "TEXT", false, 0, (String) null, 1));
        hashMap3.put("nama_perangkat", new p("nama_perangkat", "TEXT", false, 0, (String) null, 1));
        hashMap3.put("nama_lokasi", new p("nama_lokasi", "TEXT", false, 0, (String) null, 1));
        hashMap3.put("alamat", new p("alamat", "TEXT", false, 0, (String) null, 1));
        hashMap3.put("is_manual", new p("is_manual", "INTEGER", false, 0, (String) null, 1));
        Object obj = "status";
        Object obj2 = "waktu_scan";
        s sVar3 = new s("history_presensi", hashMap3, new HashSet(0), new HashSet(0));
        s p9 = g.p(aVar2, "history_presensi");
        if (!sVar3.equals(p9)) {
            return new B2.a(false, "history_presensi(id.masook.masookpersonal.data.local.db.entites.HistoryPresensi).\n Expected:\n" + sVar3 + "\n Found:\n" + p9, 1);
        }
        HashMap hashMap4 = new HashMap(33);
        hashMap4.put("id", new p("id", "INTEGER", false, 1, (String) null, 1));
        hashMap4.put("jadwal_detail_id", new p("jadwal_detail_id", "INTEGER", false, 0, (String) null, 1));
        hashMap4.put("version", new p("version", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("hari", new p("hari", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("jam_datang", new p("jam_datang", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("jam_pulang", new p("jam_pulang", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("jam_istirahat_mulai", new p("jam_istirahat_mulai", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("jam_istirahat_selesai", new p("jam_istirahat_selesai", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("jam_toleransi_datang", new p("jam_toleransi_datang", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("jam_toleransi_pulang", new p("jam_toleransi_pulang", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("toleransi_datang", new p("toleransi_datang", "INTEGER", false, 0, (String) null, 1));
        hashMap4.put("toleransi_pulang", new p("toleransi_pulang", "INTEGER", false, 0, (String) null, 1));
        hashMap4.put("toleransi_istirahat_mulai", new p("toleransi_istirahat_mulai", "INTEGER", false, 0, (String) null, 1));
        hashMap4.put("toleransi_istirahat_selesai", new p("toleransi_istirahat_selesai", "INTEGER", false, 0, (String) null, 1));
        hashMap4.put("batas_jam_datang_mulai", new p("batas_jam_datang_mulai", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("batas_jam_datang_akhir", new p("batas_jam_datang_akhir", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("batas_jam_pulang_mulai", new p("batas_jam_pulang_mulai", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("batas_jam_pulang_akhir", new p("batas_jam_pulang_akhir", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("batas_awal_jam_istirahat_mulai", new p("batas_awal_jam_istirahat_mulai", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("batas_awal_jam_istirahat_selesai", new p("batas_awal_jam_istirahat_selesai", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("batas_akhir_jam_istirahat_mulai", new p("batas_akhir_jam_istirahat_mulai", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("batas_akhir_jam_istirahat_selesai", new p("batas_akhir_jam_istirahat_selesai", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("konfigurasi_jadwal_id", new p("konfigurasi_jadwal_id", "INTEGER", false, 0, (String) null, 1));
        hashMap4.put("k_tipe_jadwal", new p("k_tipe_jadwal", "INTEGER", false, 0, (String) null, 1));
        hashMap4.put("user_id", new p("user_id", "INTEGER", false, 0, (String) null, 1));
        hashMap4.put("latitude", new p("latitude", "REAL", false, 0, (String) null, 1));
        hashMap4.put("longitude", new p("longitude", "REAL", false, 0, (String) null, 1));
        hashMap4.put("is_radius", new p("is_radius", "INTEGER", false, 0, (String) null, 1));
        hashMap4.put("radius", new p("radius", "REAL", false, 0, (String) null, 1));
        hashMap4.put("jam_toleransi_istirahat_mulai", new p("jam_toleransi_istirahat_mulai", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("jam_toleransi_istirahat_selesai", new p("jam_toleransi_istirahat_selesai", "TEXT", false, 0, (String) null, 1));
        hashMap4.put("k_jenis_presensi", new p("k_jenis_presensi", "INTEGER", false, 0, (String) null, 1));
        hashMap4.put("is_jadwal_disable", new p("is_jadwal_disable", "INTEGER", false, 0, (String) null, 1));
        Object obj3 = "nama_perangkat";
        s sVar4 = new s("jadwal", hashMap4, new HashSet(0), new HashSet(0));
        s p10 = g.p(aVar2, "jadwal");
        if (!sVar4.equals(p10)) {
            return new B2.a(false, "jadwal(id.masook.masookpersonal.data.local.db.entites.Jadwal).\n Expected:\n" + sVar4 + "\n Found:\n" + p10, 1);
        }
        HashMap hashMap5 = new HashMap(10);
        hashMap5.put("id", new p("id", "INTEGER", false, 1, (String) null, 1));
        hashMap5.put("wkt_selesai", new p("wkt_selesai", "TEXT", false, 0, (String) null, 1));
        hashMap5.put("periode_id", new p("periode_id", "INTEGER", false, 0, (String) null, 1));
        hashMap5.put("nama", new p("nama", "TEXT", false, 0, (String) null, 1));
        hashMap5.put("deskripsi", new p("deskripsi", "TEXT", false, 0, (String) null, 1));
        hashMap5.put("persentase", new p("persentase", "TEXT", false, 0, (String) null, 1));
        hashMap5.put("url", new p("url", "TEXT", false, 0, (String) null, 1));
        hashMap5.put("mode_kuesioner", new p("mode_kuesioner", "TEXT", false, 0, (String) null, 1));
        hashMap5.put("is_required", new p("is_required", "INTEGER", false, 0, (String) null, 1));
        hashMap5.put("is_sebelum_presensi", new p("is_sebelum_presensi", "INTEGER", false, 0, (String) null, 1));
        s sVar5 = new s("kuesioner", hashMap5, new HashSet(0), new HashSet(0));
        s p11 = g.p(aVar2, "kuesioner");
        if (!sVar5.equals(p11)) {
            return new B2.a(false, "kuesioner(id.masook.masookpersonal.data.local.db.entites.KuesionerVo).\n Expected:\n" + sVar5 + "\n Found:\n" + p11, 1);
        }
        HashMap hashMap6 = new HashMap(9);
        hashMap6.put("id", new p("id", "INTEGER", false, 1, (String) null, 1));
        hashMap6.put("lokasi_presensi_id", new p("lokasi_presensi_id", "INTEGER", false, 0, (String) null, 1));
        hashMap6.put("nama", new p("nama", "TEXT", false, 0, (String) null, 1));
        hashMap6.put("alamat", new p("alamat", "TEXT", false, 0, (String) null, 1));
        hashMap6.put("organisasi_id", new p("organisasi_id", "TEXT", false, 0, (String) null, 1));
        hashMap6.put("radius", new p("radius", "TEXT", false, 0, (String) null, 1));
        hashMap6.put("latitude", new p("latitude", "TEXT", false, 0, (String) null, 1));
        hashMap6.put("longitude", new p("longitude", "TEXT", false, 0, (String) null, 1));
        hashMap6.put("area", new p("area", "TEXT", false, 0, (String) null, 1));
        s sVar6 = new s("lokasi", hashMap6, new HashSet(0), new HashSet(0));
        s p12 = g.p(aVar2, "lokasi");
        if (!sVar6.equals(p12)) {
            return new B2.a(false, "lokasi(id.masook.masookpersonal.data.local.db.entites.Lokasi).\n Expected:\n" + sVar6 + "\n Found:\n" + p12, 1);
        }
        HashMap hashMap7 = new HashMap(10);
        hashMap7.put("id", new p("id", "INTEGER", false, 1, (String) null, 1));
        hashMap7.put("user_id", new p("user_id", "INTEGER", false, 0, (String) null, 1));
        hashMap7.put("lokasi_presensi_id", new p("lokasi_presensi_id", "TEXT", false, 0, (String) null, 1));
        hashMap7.put("kode", new p("kode", "TEXT", false, 0, (String) null, 1));
        hashMap7.put("latitude", new p("latitude", "REAL", false, 0, (String) null, 1));
        hashMap7.put("longitude", new p("longitude", "REAL", false, 0, (String) null, 1));
        Object obj4 = obj3;
        hashMap7.put(obj4, new p("nama_perangkat", "TEXT", false, 0, (String) null, 1));
        hashMap7.put("nama", new p("nama", "TEXT", false, 0, (String) null, 1));
        Object obj5 = obj2;
        hashMap7.put(obj5, new p("waktu_scan", "TEXT", false, 0, (String) null, 1));
        hashMap7.put("photo_path", new p("photo_path", "TEXT", false, 0, (String) null, 1));
        s sVar7 = new s("presensi_manual", hashMap7, new HashSet(0), new HashSet(0));
        s p13 = g.p(aVar2, "presensi_manual");
        if (!sVar7.equals(p13)) {
            return new B2.a(false, "presensi_manual(id.masook.masookpersonal.data.local.db.entites.PresensiManual).\n Expected:\n" + sVar7 + "\n Found:\n" + p13, 1);
        }
        HashMap hashMap8 = new HashMap(8);
        hashMap8.put("id", new p("id", "INTEGER", false, 1, (String) null, 1));
        hashMap8.put("user_id", new p("user_id", "TEXT", false, 0, (String) null, 1));
        hashMap8.put(obj5, new p("waktu_scan", "TEXT", false, 0, (String) null, 1));
        hashMap8.put("kode", new p("kode", "TEXT", false, 0, (String) null, 1));
        hashMap8.put("latitude", new p("latitude", "REAL", false, 0, (String) null, 1));
        hashMap8.put("longitude", new p("longitude", "REAL", false, 0, (String) null, 1));
        hashMap8.put(obj4, new p("nama_perangkat", "TEXT", false, 0, (String) null, 1));
        hashMap8.put("percobaan_ke", new p("percobaan_ke", "TEXT", false, 0, (String) null, 1));
        s sVar8 = new s("presensi_non_biometrik", hashMap8, new HashSet(0), new HashSet(0));
        s p14 = g.p(aVar2, "presensi_non_biometrik");
        if (!sVar8.equals(p14)) {
            return new B2.a(false, "presensi_non_biometrik(id.masook.masookpersonal.data.local.db.entites.PresensiNonBiometrik).\n Expected:\n" + sVar8 + "\n Found:\n" + p14, 1);
        }
        HashMap hashMap9 = new HashMap(10);
        hashMap9.put("cutiKategoriId", new p("cutiKategoriId", "INTEGER", false, 1, (String) null, 1));
        hashMap9.put("sisa", new p("sisa", "INTEGER", false, 0, (String) null, 1));
        hashMap9.put("total", new p("total", "INTEGER", false, 0, (String) null, 1));
        hashMap9.put("nama", new p("nama", "TEXT", false, 0, (String) null, 1));
        hashMap9.put("singkat", new p("singkat", "TEXT", false, 0, (String) null, 1));
        hashMap9.put("tglMulai", new p("tglMulai", "TEXT", false, 0, (String) null, 1));
        hashMap9.put("tglSelesai", new p("tglSelesai", "TEXT", false, 0, (String) null, 1));
        hashMap9.put("digunakan", new p("digunakan", "INTEGER", false, 0, (String) null, 1));
        hashMap9.put("maksAjuan", new p("maksAjuan", "INTEGER", false, 0, (String) null, 1));
        hashMap9.put("isSaldo", new p("isSaldo", "INTEGER", false, 0, (String) null, 1));
        s sVar9 = new s("saldo_cuti", hashMap9, new HashSet(0), new HashSet(0));
        s p15 = g.p(aVar2, "saldo_cuti");
        if (!sVar9.equals(p15)) {
            return new B2.a(false, "saldo_cuti(id.masook.masookpersonal.data.local.db.entites.SaldoCutiVo).\n Expected:\n" + sVar9 + "\n Found:\n" + p15, 1);
        }
        HashMap hashMap10 = new HashMap(5);
        hashMap10.put("id", new p("id", "INTEGER", false, 1, (String) null, 1));
        hashMap10.put("user_id", new p("user_id", "TEXT", false, 0, (String) null, 1));
        hashMap10.put("organisasi_id", new p("organisasi_id", "TEXT", false, 0, (String) null, 1));
        hashMap10.put("tanggal", new p("tanggal", "TEXT", false, 0, (String) null, 1));
        hashMap10.put(obj, new p("status", "TEXT", false, 0, (String) null, 1));
        s sVar10 = new s("stat_presensi_today", hashMap10, new HashSet(0), new HashSet(0));
        s p16 = g.p(aVar2, "stat_presensi_today");
        if (sVar10.equals(p16)) {
            return new B2.a(true, (String) null, 1);
        }
        return new B2.a(false, "stat_presensi_today(id.masook.masookpersonal.data.local.db.entites.StatPresensiToday).\n Expected:\n" + sVar10 + "\n Found:\n" + p16, 1);
    }

    public final void s(a aVar) {
    }

    public final void u(a aVar) {
    }
}
