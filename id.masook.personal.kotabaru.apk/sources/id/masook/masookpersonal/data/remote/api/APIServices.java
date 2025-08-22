package id.masook.masookpersonal.data.remote.api;

import L7.d;
import R8.P;
import T8.c;
import T8.e;
import T8.f;
import T8.l;
import T8.o;
import T8.q;
import T8.r;
import T8.s;
import T8.t;
import T8.u;
import id.masook.masookpersonal.data.remote.responses.AktivasiUserResponse;
import id.masook.masookpersonal.data.remote.responses.CheckTokenAktivasiResponse;
import id.masook.masookpersonal.data.remote.responses.CheckVersiApiResponse;
import id.masook.masookpersonal.data.remote.responses.DefaultAPIResponse;
import id.masook.masookpersonal.data.remote.responses.FetchJadwalResponse;
import id.masook.masookpersonal.data.remote.responses.GetAktivitasResponse;
import id.masook.masookpersonal.data.remote.responses.GetAllKuesionerResponse;
import id.masook.masookpersonal.data.remote.responses.GetDaftarAjuanResponse;
import id.masook.masookpersonal.data.remote.responses.GetDaftarCutiResponse;
import id.masook.masookpersonal.data.remote.responses.GetDetailCutiResponse;
import id.masook.masookpersonal.data.remote.responses.GetKategoriCutiResponse;
import id.masook.masookpersonal.data.remote.responses.GetKuesionerResponse;
import id.masook.masookpersonal.data.remote.responses.GetLicenseTextResponse;
import id.masook.masookpersonal.data.remote.responses.GetNotifikasiJumlahPresensiPegawaiResponse;
import id.masook.masookpersonal.data.remote.responses.GetPresensiDitolakResponse;
import id.masook.masookpersonal.data.remote.responses.GetPresensiTodayResponse;
import id.masook.masookpersonal.data.remote.responses.GetSaldoCuitResponse;
import id.masook.masookpersonal.data.remote.responses.GetSessionTokenResponse;
import id.masook.masookpersonal.data.remote.responses.GetStatistikCutiResponse;
import id.masook.masookpersonal.data.remote.responses.GetVerifikasiOtpResponse;
import id.masook.masookpersonal.data.remote.responses.ListOrganisasiResponse;
import id.masook.masookpersonal.data.remote.responses.LoginResponse;
import id.masook.masookpersonal.data.remote.responses.PostAjukanCutiResponse;
import id.masook.masookpersonal.data.remote.responses.PostAktivitasResponse;
import id.masook.masookpersonal.data.remote.responses.PostApprovResponse;
import id.masook.masookpersonal.data.remote.responses.PostAuthenticate2DResponse;
import id.masook.masookpersonal.data.remote.responses.PostDeleteFCMTokenResponse;
import id.masook.masookpersonal.data.remote.responses.PostEditAjuanCutiResponse;
import id.masook.masookpersonal.data.remote.responses.PostEnroll2DResponse;
import id.masook.masookpersonal.data.remote.responses.PostKirimEmailOtpResponse;
import id.masook.masookpersonal.data.remote.responses.PostKuesionerResponse;
import id.masook.masookpersonal.data.remote.responses.PostPresensiManualResponse;
import id.masook.masookpersonal.data.remote.responses.PostPresensiResponse;
import id.masook.masookpersonal.data.remote.responses.PostStoreFCMTokenResponse;
import id.masook.masookpersonal.data.remote.responses.PostUpdatePasswordResponse;
import id.masook.masookpersonal.data.remote.responses.RiwayatPresensiByDateResponse;
import id.masook.masookpersonal.data.remote.responses.RiwayatPresensiResponse;
import id.masook.masookpersonal.data.remote.responses.ServerInfoResponse;
import id.masook.masookpersonal.data.remote.responses.UserResponse;
import java.util.HashMap;
import java.util.Map;
import q8.C1625I;
import q8.C1660z;

public interface APIServices {
    @f("/api/orgs/{kodeOrg}/cuti/saldo")
    Object A(@s("kodeOrg") String str, d<? super P<GetSaldoCuitResponse>> dVar);

    @l
    @o("/api/orgs/{kodeOrg}/cuti/{cutiId}/update")
    Object B(@s("kodeOrg") String str, @s("cutiId") String str2, @q("cuti_kategori_id") C1625I i6, @q("tgl_awal") C1625I i9, @q("tgl_akhir") C1625I i10, @q("keterangan") C1625I i11, @q C1660z zVar, d<? super P<PostEditAjuanCutiResponse>> dVar);

    @f("/api/fetch-jadwal")
    Object C(@t("kode_organisasi") String str, @t("tanggal") String str2, @t("user_id") String str3, d<? super P<FetchJadwalResponse>> dVar);

    @o("/api/orgs/{kodeOrg}/cuti/{cutiId}/konfirmasi")
    Object D(@s("kodeOrg") String str, @s("cutiId") String str2, @t("k_status") String str3, @t("alasan") String str4, d<? super P<PostApprovResponse>> dVar);

    @f("/api/orgs/{kodeOrg}/kuesioner")
    Object E(@s("kodeOrg") String str, d<? super P<GetAllKuesionerResponse>> dVar);

    @f("/api/orgs")
    Object F(d<? super P<ListOrganisasiResponse>> dVar);

    @f("/api/aktivitas/{userId}")
    Object G(@s("userId") int i6, @t("tgl") String str, @t("k_status") int i9, d<? super P<GetAktivitasResponse>> dVar);

    @f("/api/orgs/{kodeOrg}/cuti/daftar-ajuan")
    Object H(@s("kodeOrg") String str, @t("k_status[0]") String str2, @t("k_status[1]") String str3, @t("page") String str4, @t("count") String str5, d<? super P<GetDaftarAjuanResponse>> dVar);

    @o("/api/aktivitas/{userId}")
    Object I(@s("userId") String str, @t("waktu") String str2, @t("aktivitas") String str3, @t("lokasi_presensi_id") String str4, @t("presensi_id") String str5, @t("presensi_manual_id") String str6, @t("is_manual") String str7, d<? super P<PostAktivitasResponse>> dVar);

    @e
    @o("user/akun")
    Object J(@c("username") String str, @c("password") String str2, @c("password_confirm") String str3, @c("token") String str4, d<? super P<AktivasiUserResponse>> dVar);

    @e
    @o("api/survei")
    Object K(@T8.d Map<String, String> map, d<? super P<PostKuesionerResponse>> dVar);

    @e
    @o("/api/refresh")
    Object L(@c("grant_type") String str, @c("refresh_token") String str2, @c("client_id") String str3, @c("client_secret") String str4, d<? super P<LoginResponse>> dVar);

    @e
    @o("/api/token-delete")
    Object M(@c("token") String str, d<? super P<PostDeleteFCMTokenResponse>> dVar);

    @f("/api/v2/session-token")
    Object N(d<? super P<GetSessionTokenResponse>> dVar);

    @f("/api/cek-otp")
    Object O(@t("otp") String str, d<? super P<GetVerifikasiOtpResponse>> dVar);

    @o("/api/orgs/{kodeOrg}/cuti/{cutiId}/batal")
    Object P(@s("kodeOrg") String str, @s("cutiId") String str2, @t("alasan") String str3, d<? super P<PostApprovResponse>> dVar);

    @e
    @o("/api/login")
    Object Q(@c("grant_type") String str, @c("client_id") String str2, @c("client_secret") String str3, @c("username") String str4, @c("password") String str5, @c("kode") String str6, d<? super P<LoginResponse>> dVar);

    @f("/api/orgs/{kodeOrg}/cuti/statistik/ajuan")
    Object R(@s("kodeOrg") String str, d<? super P<GetStatistikCutiResponse>> dVar);

    @l
    @o("/api/authenticate-2d")
    Object a(@r Map<String, C1625I> map, @q C1660z zVar, d<? super P<PostAuthenticate2DResponse>> dVar);

    @f("/api/kuesioner/periode/{id}/status")
    Object b(@s("id") String str, d<? super P<GetKuesionerResponse>> dVar);

    @f("/")
    Object c(d<? super P<ServerInfoResponse>> dVar);

    @f("/api/orgs/{kodeOrg}/cuti/{cutiId}")
    Object d(@s("kodeOrg") String str, @s("cutiId") String str2, d<? super P<GetDetailCutiResponse>> dVar);

    @e
    @o("/api/orgs/{kodeOrg}/presensi/non-biometrik")
    Object e(@s("kodeOrg") String str, @T8.d HashMap<String, String> hashMap, d<? super P<PostPresensiResponse>> dVar);

    @l
    @o("/api/users/{userId}/upload")
    Object f(@s("userId") int i6, @q C1660z zVar, d<? super P<DefaultAPIResponse>> dVar);

    @f("/api/orgs/{kodeOrg}/cuti/statistik")
    Object g(@s("kodeOrg") String str, d<? super P<GetStatistikCutiResponse>> dVar);

    @f("/api/lisensi")
    Object h(d<? super P<GetLicenseTextResponse>> dVar);

    @f("/api/orgs/{kode_organisasi}/pop-up")
    Object i(@s("kode_organisasi") String str, d<? super P<GetNotifikasiJumlahPresensiPegawaiResponse>> dVar);

    @l
    @o("/api/enrollment-2d")
    Object j(@r Map<String, C1625I> map, @q C1660z zVar, d<? super P<PostEnroll2DResponse>> dVar);

    @f("/api/orgs/{kodeOrg}/cuti")
    Object k(@s("kodeOrg") String str, @u HashMap<String, String> hashMap, @t("page") String str2, @t("count") String str3, d<? super P<GetDaftarCutiResponse>> dVar);

    @f("/api/orgs/{kodeOrg}/cuti/kategori")
    Object l(@s("kodeOrg") String str, d<? super P<GetKategoriCutiResponse>> dVar);

    @f("/api/presensi/manual/{userId}")
    Object m(@s("userId") int i6, @t("tgl") String str, @t("page") int i9, @t("k_status") int i10, d<? super P<GetPresensiDitolakResponse>> dVar);

    @f("/api/presensi/riwayat/{user_id}")
    Object n(@s("user_id") int i6, d<? super P<RiwayatPresensiResponse>> dVar);

    @e
    @o("/api/token")
    Object o(@c("token") String str, d<? super P<PostStoreFCMTokenResponse>> dVar);

    @e
    @o("aktivasi-user")
    Object p(@c("token") String str, d<? super P<CheckTokenAktivasiResponse>> dVar);

    @f("/api/presensi/riwayat/{user_id}")
    Object q(@s("user_id") int i6, @t("is_paginate") String str, @t("format") String str2, @t("tgl_mulai") String str3, @t("tgl_selesai") String str4, @t("is_aktivitas") String str5, @t("kategori[0]") String str6, @t("kategori[1]") String str7, @t("kategori[2]") String str8, @t("kategori[3]") String str9, d<? super P<RiwayatPresensiByDateResponse>> dVar);

    @e
    @o("/api/orgs/{kodeOrg}/presensi/personal")
    Object r(@s("kodeOrg") String str, @T8.d HashMap<String, String> hashMap, d<? super P<PostPresensiResponse>> dVar);

    @l
    @o("/api/orgs/{kodeOrg}/presensi/manual")
    Object s(@s("kodeOrg") String str, @r Map<String, C1625I> map, @q C1660z zVar, d<? super P<PostPresensiManualResponse>> dVar);

    @e
    @o("/api/kirim-otp")
    Object t(@c("email") String str, d<? super P<PostKirimEmailOtpResponse>> dVar);

    @f("/api/orgs/{kodeOrg}/user")
    Object u(@s("kodeOrg") String str, d<? super P<UserResponse>> dVar);

    @l
    @o("/api/orgs/{kodeOrg}/cuti")
    Object v(@s("kodeOrg") String str, @q("cuti_kategori_id") C1625I i6, @q("tgl_awal") C1625I i9, @q("tgl_akhir") C1625I i10, @q("keterangan") C1625I i11, @q C1660z zVar, d<? super P<PostAjukanCutiResponse>> dVar);

    @f("/api/versi")
    Object w(d<? super P<CheckVersiApiResponse>> dVar);

    @l
    @o("/api/liveness-2d")
    Object x(@r Map<String, C1625I> map, @q C1660z zVar, d<? super P<PostEnroll2DResponse>> dVar);

    @f("api/presensi/today")
    Object y(@t("user_id") String str, @t("organisasi_id") String str2, d<? super P<GetPresensiTodayResponse>> dVar);

    @e
    @o("/api/update-password")
    Object z(@c("otp") String str, @c("user_id") String str2, @c("password") String str3, @c("password_confirmation") String str4, d<? super P<PostUpdatePasswordResponse>> dVar);
}
