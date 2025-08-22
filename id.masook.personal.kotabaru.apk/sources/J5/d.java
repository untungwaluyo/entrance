package J5;

import M0.a;
import kotlin.jvm.internal.k;

public final class d extends a {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3175c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i6, int i9, int i10) {
        super(i6, i9);
        this.f3175c = i10;
    }

    public final void a(S0.a aVar) {
        switch (this.f3175c) {
            case 0:
                k.f(aVar, "db");
                aVar.K("CREATE TABLE IF NOT EXISTS aktivitas_manual (`id` INTEGER, `user_id` INTEGER, `aktivitas` TEXT, `waktu` TEXT, `lokasi_presensi_id` TEXT, `presensi_id` TEXT, `presensi_manual_id` INTEGER, `is_manual` INTEGER, PRIMARY KEY(`id`))");
                return;
            case 1:
                k.f(aVar, "db");
                aVar.K("PRAGMA foreign_keys=off");
                aVar.K("BEGIN TRANSACTION");
                aVar.K("ALTER TABLE aktivitas_manual RENAME TO aktivitas_manual_old");
                aVar.K("CREATE TABLE IF NOT EXISTS aktivitas_manual (`id` INTEGER, `user_id` INTEGER, `aktivitas` TEXT, `waktu` TEXT, `lokasi_presensi_id` TEXT, `presensi_id` TEXT, `presensi_manual_id` INTEGER, `is_manual` INTEGER, PRIMARY KEY(`id`), CONSTRAINT `fk_presensi_manual` FOREIGN KEY(`presensi_manual_id`) REFERENCES `presensi_manual`(`id`) ON DELETE CASCADE)");
                aVar.K("CREATE INDEX index_aktivitas_manual_presensi_manual_id ON aktivitas_manual(presensi_manual_id)");
                aVar.K("INSERT INTO aktivitas_manual SELECT * FROM aktivitas_manual_old");
                aVar.K("DROP TABLE aktivitas_manual_old");
                aVar.K("COMMIT");
                aVar.K("PRAGMA foreign_keys=on");
                return;
            case 2:
                k.f(aVar, "db");
                aVar.K("ALTER TABLE history_presensi ADD COLUMN is_manual INTEGER");
                return;
            case 3:
                k.f(aVar, "db");
                aVar.K("DROP TABLE recent_presensi");
                return;
            case 4:
                k.f(aVar, "db");
                aVar.K("ALTER TABLE jadwal ADD COLUMN toleransi_istirahat_mulai INTEGER");
                aVar.K("ALTER TABLE jadwal ADD COLUMN toleransi_istirahat_selesai INTEGER");
                aVar.K("ALTER TABLE jadwal ADD COLUMN batas_awal_jam_istirahat_mulai TEXT");
                aVar.K("ALTER TABLE jadwal ADD COLUMN batas_awal_jam_istirahat_selesai TEXT");
                aVar.K("ALTER TABLE jadwal ADD COLUMN batas_akhir_jam_istirahat_mulai TEXT");
                aVar.K("ALTER TABLE jadwal ADD COLUMN batas_akhir_jam_istirahat_selesai TEXT");
                aVar.K("ALTER TABLE jadwal ADD COLUMN jam_toleransi_istirahat_mulai TEXT");
                aVar.K("ALTER TABLE jadwal ADD COLUMN jam_toleransi_istirahat_selesai TEXT");
                aVar.K("ALTER TABLE jadwal ADD COLUMN k_jenis_presensi INTEGER");
                return;
            default:
                k.f(aVar, "db");
                aVar.K("CREATE TABLE IF NOT EXISTS presensi_non_biometrik (`id` INTEGER, `user_id` TEXT, `waktu_scan` TEXT, `kode` TEXT, `latitude` REAL, `longitude` REAL, `nama_perangkat` TEXT, `percobaan_ke` TEXT, PRIMARY KEY(`id`))");
                return;
        }
    }
}
