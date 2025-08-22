package q0;

import android.content.res.AssetManager;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import kotlin.jvm.internal.j;
import w.C1807a;

public final class h {

    /* renamed from: A  reason: collision with root package name */
    public static final byte[] f22266A = {109, 105, 102, Framer.STDOUT_FRAME_PREFIX};

    /* renamed from: B  reason: collision with root package name */
    public static final byte[] f22267B = {104, 101, 105, 99};

    /* renamed from: C  reason: collision with root package name */
    public static final byte[] f22268C = {79, 76, 89, 77, 80, 0};

    /* renamed from: D  reason: collision with root package name */
    public static final byte[] f22269D = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: E  reason: collision with root package name */
    public static final byte[] f22270E = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: F  reason: collision with root package name */
    public static final byte[] f22271F = {101, 88, 73, 102};

    /* renamed from: G  reason: collision with root package name */
    public static final byte[] f22272G = {73, 72, 68, 82};

    /* renamed from: H  reason: collision with root package name */
    public static final byte[] f22273H = {73, 69, 78, 68};

    /* renamed from: I  reason: collision with root package name */
    public static final byte[] f22274I = {82, 73, 70, 70};

    /* renamed from: J  reason: collision with root package name */
    public static final byte[] f22275J = {87, 69, 66, 80};

    /* renamed from: K  reason: collision with root package name */
    public static final byte[] f22276K = {69, 88, 73, 70};

    /* renamed from: L  reason: collision with root package name */
    public static final byte[] f22277L = {-99, 1, 42};

    /* renamed from: M  reason: collision with root package name */
    public static final byte[] f22278M = "VP8X".getBytes(Charset.defaultCharset());

    /* renamed from: N  reason: collision with root package name */
    public static final byte[] f22279N = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: O  reason: collision with root package name */
    public static final byte[] f22280O = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: P  reason: collision with root package name */
    public static final byte[] f22281P = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] Q = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: R  reason: collision with root package name */
    public static final String[] f22282R = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: S  reason: collision with root package name */
    public static final int[] f22283S = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: T  reason: collision with root package name */
    public static final byte[] f22284T = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: U  reason: collision with root package name */
    public static final e f22285U;

    /* renamed from: V  reason: collision with root package name */
    public static final e[][] f22286V;

    /* renamed from: W  reason: collision with root package name */
    public static final e[] f22287W;

    /* renamed from: X  reason: collision with root package name */
    public static final HashMap[] f22288X = new HashMap[10];

    /* renamed from: Y  reason: collision with root package name */
    public static final HashMap[] f22289Y = new HashMap[10];

    /* renamed from: Z  reason: collision with root package name */
    public static final HashSet f22290Z = new HashSet(Arrays.asList(new String[]{"FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"}));

    /* renamed from: a0  reason: collision with root package name */
    public static final HashMap f22291a0 = new HashMap();

    /* renamed from: b0  reason: collision with root package name */
    public static final Charset f22292b0;

    /* renamed from: c0  reason: collision with root package name */
    public static final byte[] f22293c0;

    /* renamed from: d0  reason: collision with root package name */
    public static final byte[] f22294d0;
    public static final Pattern e0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

    /* renamed from: t  reason: collision with root package name */
    public static final boolean f22295t = Log.isLoggable("ExifInterface", 3);

    /* renamed from: u  reason: collision with root package name */
    public static final List f22296u = Arrays.asList(new Integer[]{1, 6, 3, 8});

    /* renamed from: v  reason: collision with root package name */
    public static final List f22297v = Arrays.asList(new Integer[]{2, 7, 4, 5});

    /* renamed from: w  reason: collision with root package name */
    public static final int[] f22298w = {8, 8, 8};
    public static final int[] x = {8};

    /* renamed from: y  reason: collision with root package name */
    public static final byte[] f22299y = {-1, -40, -1};

    /* renamed from: z  reason: collision with root package name */
    public static final byte[] f22300z = {102, 116, 121, 112};

    /* renamed from: a  reason: collision with root package name */
    public final String f22301a;

    /* renamed from: b  reason: collision with root package name */
    public final FileDescriptor f22302b;

    /* renamed from: c  reason: collision with root package name */
    public final AssetManager.AssetInputStream f22303c;

    /* renamed from: d  reason: collision with root package name */
    public int f22304d;

    /* renamed from: e  reason: collision with root package name */
    public final HashMap[] f22305e;

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f22306f;

    /* renamed from: g  reason: collision with root package name */
    public ByteOrder f22307g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f22308h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f22309i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public int f22310k;

    /* renamed from: l  reason: collision with root package name */
    public int f22311l;

    /* renamed from: m  reason: collision with root package name */
    public byte[] f22312m;

    /* renamed from: n  reason: collision with root package name */
    public int f22313n;

    /* renamed from: o  reason: collision with root package name */
    public int f22314o;

    /* renamed from: p  reason: collision with root package name */
    public int f22315p;

    /* renamed from: q  reason: collision with root package name */
    public int f22316q;

    /* renamed from: r  reason: collision with root package name */
    public int f22317r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f22318s;

    static {
        String str = "StripOffsets";
        String str2 = "SubIFDPointer";
        String str3 = "ExifIFDPointer";
        String str4 = "GPSInfoIFDPointer";
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", 700, 1)};
        e[] eVarArr2 = eVarArr;
        e[] eVarArr3 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        e[] eVarArr4 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        e[] eVarArr5 = {new e("InteroperabilityIndex", 1, 2)};
        e[] eVarArr6 = eVarArr5;
        e[] eVarArr7 = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e(str, 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e(str2, 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e(str3, 34665, 4), new e(str4, 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f22285U = new e(str, 273, 3);
        f22286V = new e[][]{eVarArr2, eVarArr3, eVarArr4, eVarArr6, eVarArr7, eVarArr2, new e[]{new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)}, new e[]{new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)}, new e[]{new e("AspectFrame", 4371, 3)}, new e[]{new e("ColorSpace", 55, 3)}};
        f22287W = new e[]{new e(str2, 330, 4), new e(str3, 34665, 4), new e(str4, 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        Charset forName = Charset.forName("US-ASCII");
        f22292b0 = forName;
        f22293c0 = "Exif\u0000\u0000".getBytes(forName);
        f22294d0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i6 = 0;
        while (true) {
            e[][] eVarArr8 = f22286V;
            if (i6 < eVarArr8.length) {
                f22288X[i6] = new HashMap();
                f22289Y[i6] = new HashMap();
                for (e eVar : eVarArr8[i6]) {
                    f22288X[i6].put(Integer.valueOf(eVar.f22260a), eVar);
                    f22289Y[i6].put(eVar.f22261b, eVar);
                }
                i6++;
            } else {
                HashMap hashMap = f22291a0;
                e[] eVarArr9 = f22287W;
                hashMap.put(Integer.valueOf(eVarArr9[0].f22260a), 5);
                hashMap.put(Integer.valueOf(eVarArr9[1].f22260a), 1);
                hashMap.put(Integer.valueOf(eVarArr9[2].f22260a), 2);
                hashMap.put(Integer.valueOf(eVarArr9[3].f22260a), 3);
                hashMap.put(Integer.valueOf(eVarArr9[4].f22260a), 7);
                hashMap.put(Integer.valueOf(eVarArr9[5].f22260a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
        }
    }

    public h(String str) {
        boolean z9;
        e[][] eVarArr = f22286V;
        this.f22305e = new HashMap[eVarArr.length];
        this.f22306f = new HashSet(eVarArr.length);
        this.f22307g = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            FileInputStream fileInputStream = null;
            this.f22303c = null;
            this.f22301a = str;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    try {
                        i.c(fileInputStream2.getFD(), 0, OsConstants.SEEK_CUR);
                        z9 = true;
                    } catch (Exception unused) {
                        z9 = false;
                    }
                    if (z9) {
                        this.f22302b = fileInputStream2.getFD();
                    } else {
                        this.f22302b = null;
                    }
                    s(fileInputStream2);
                    C1807a.e(fileInputStream2);
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    C1807a.e(fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                C1807a.e(fileInputStream);
                throw th;
            }
        } else {
            throw new NullPointerException("filename cannot be null");
        }
    }

    public static void b(b bVar, c cVar, byte[] bArr, byte[] bArr2) {
        String str;
        while (true) {
            byte[] bArr3 = new byte[4];
            if (bVar.read(bArr3) != 4) {
                StringBuilder sb = new StringBuilder("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = f22292b0;
                sb.append(new String(bArr, charset));
                if (bArr2 == null) {
                    str = "";
                } else {
                    str = " or ".concat(new String(bArr2, charset));
                }
                sb.append(str);
                throw new IOException(sb.toString());
            }
            int readInt = bVar.readInt();
            cVar.write(bArr3);
            cVar.b(readInt);
            if (readInt % 2 == 1) {
                readInt++;
            }
            C1807a.i(bVar, cVar, readInt);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:67|68|69) */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        java.lang.Double.parseDouble(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x014a, code lost:
        return new android.util.Pair(12, -1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0150, code lost:
        return new android.util.Pair(2, -1);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x013c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair p(java.lang.String r10) {
        /*
            java.lang.String r0 = ","
            boolean r1 = r10.contains(r0)
            r2 = 0
            r3 = 1
            r4 = 2
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r6 = -1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            if (r1 == 0) goto L_0x00a6
            java.lang.String[] r10 = r10.split(r0, r6)
            r0 = r10[r2]
            android.util.Pair r0 = p(r0)
            java.lang.Object r1 = r0.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r1 != r4) goto L_0x0029
            return r0
        L_0x0029:
            int r1 = r10.length
            if (r3 >= r1) goto L_0x00a5
            r1 = r10[r3]
            android.util.Pair r1 = p(r1)
            java.lang.Object r2 = r1.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r4 = r0.first
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x004d
            java.lang.Object r2 = r1.second
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r4 = r0.first
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L_0x004b
            goto L_0x004d
        L_0x004b:
            r2 = -1
            goto L_0x0055
        L_0x004d:
            java.lang.Object r2 = r0.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
        L_0x0055:
            java.lang.Object r4 = r0.second
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            if (r4 == r6) goto L_0x0080
            java.lang.Object r4 = r1.first
            java.lang.Integer r4 = (java.lang.Integer) r4
            java.lang.Object r8 = r0.second
            boolean r4 = r4.equals(r8)
            if (r4 != 0) goto L_0x0077
            java.lang.Object r1 = r1.second
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r4 = r0.second
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x0080
        L_0x0077:
            java.lang.Object r1 = r0.second
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            goto L_0x0081
        L_0x0080:
            r1 = -1
        L_0x0081:
            if (r2 != r6) goto L_0x008b
            if (r1 != r6) goto L_0x008b
            android.util.Pair r10 = new android.util.Pair
            r10.<init>(r5, r7)
            return r10
        L_0x008b:
            if (r2 != r6) goto L_0x0097
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1, r7)
            goto L_0x00a2
        L_0x0097:
            if (r1 != r6) goto L_0x00a2
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r0.<init>(r1, r7)
        L_0x00a2:
            int r3 = r3 + 1
            goto L_0x0029
        L_0x00a5:
            return r0
        L_0x00a6:
            java.lang.String r0 = "/"
            boolean r1 = r10.contains(r0)
            r8 = 0
            if (r1 == 0) goto L_0x0105
            java.lang.String[] r10 = r10.split(r0, r6)
            int r0 = r10.length
            if (r0 != r4) goto L_0x00ff
            r0 = r10[r2]     // Catch:{ NumberFormatException -> 0x00ff }
            double r0 = java.lang.Double.parseDouble(r0)     // Catch:{ NumberFormatException -> 0x00ff }
            long r0 = (long) r0     // Catch:{ NumberFormatException -> 0x00ff }
            r10 = r10[r3]     // Catch:{ NumberFormatException -> 0x00ff }
            double r2 = java.lang.Double.parseDouble(r10)     // Catch:{ NumberFormatException -> 0x00ff }
            long r2 = (long) r2     // Catch:{ NumberFormatException -> 0x00ff }
            r10 = 10
            int r4 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r4 < 0) goto L_0x00f5
            int r4 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r4 >= 0) goto L_0x00d0
            goto L_0x00f5
        L_0x00d0:
            r4 = 5
            r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r6 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r6 > 0) goto L_0x00eb
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 <= 0) goto L_0x00dd
            goto L_0x00eb
        L_0x00dd:
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x00ff }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ NumberFormatException -> 0x00ff }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch:{ NumberFormatException -> 0x00ff }
            r0.<init>(r10, r1)     // Catch:{ NumberFormatException -> 0x00ff }
            return r0
        L_0x00eb:
            android.util.Pair r10 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x00ff }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch:{ NumberFormatException -> 0x00ff }
            r10.<init>(r0, r7)     // Catch:{ NumberFormatException -> 0x00ff }
            return r10
        L_0x00f5:
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x00ff }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ NumberFormatException -> 0x00ff }
            r0.<init>(r10, r7)     // Catch:{ NumberFormatException -> 0x00ff }
            return r0
        L_0x00ff:
            android.util.Pair r10 = new android.util.Pair
            r10.<init>(r5, r7)
            return r10
        L_0x0105:
            long r0 = java.lang.Long.parseLong(r10)     // Catch:{ NumberFormatException -> 0x013c }
            r2 = 4
            int r3 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x0124
            r8 = 65535(0xffff, double:3.23786E-319)
            int r4 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r4 > 0) goto L_0x0124
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x013c }
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x013c }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ NumberFormatException -> 0x013c }
            r0.<init>(r1, r2)     // Catch:{ NumberFormatException -> 0x013c }
            return r0
        L_0x0124:
            if (r3 >= 0) goto L_0x0132
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x013c }
            r1 = 9
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x013c }
            r0.<init>(r1, r7)     // Catch:{ NumberFormatException -> 0x013c }
            return r0
        L_0x0132:
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x013c }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)     // Catch:{ NumberFormatException -> 0x013c }
            r0.<init>(r1, r7)     // Catch:{ NumberFormatException -> 0x013c }
            return r0
        L_0x013c:
            java.lang.Double.parseDouble(r10)     // Catch:{ NumberFormatException -> 0x014b }
            android.util.Pair r10 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x014b }
            r0 = 12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NumberFormatException -> 0x014b }
            r10.<init>(r0, r7)     // Catch:{ NumberFormatException -> 0x014b }
            return r10
        L_0x014b:
            android.util.Pair r10 = new android.util.Pair
            r10.<init>(r5, r7)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.h.p(java.lang.String):android.util.Pair");
    }

    public static ByteOrder v(b bVar) {
        short readShort = bVar.readShort();
        if (readShort == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v4, resolved type: java.io.BufferedInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: java.io.BufferedInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v7, resolved type: java.io.BufferedInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: java.io.BufferedOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v13, resolved type: java.io.BufferedInputStream} */
    /* JADX WARNING: type inference failed for: r9v8, types: [java.io.OutputStream, java.io.Closeable, java.io.FileOutputStream] */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x009c, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x009d, code lost:
        r12 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00ea, code lost:
        r2 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00eb, code lost:
        r11 = null;
        r9 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x00ed, code lost:
        r2 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00ee, code lost:
        r10 = null;
        r11 = null;
        r12 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x00fa, code lost:
        q0.i.c(r14.f22302b, 0, android.system.OsConstants.SEEK_SET);
        r4 = new java.io.FileOutputStream(r14.f22302b);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0110, code lost:
        r4 = new java.io.FileOutputStream(r14.f22301a);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x009c A[Catch:{ Exception -> 0x00a0, all -> 0x009c }, ExcHandler: all (th java.lang.Throwable), Splitter:B:41:0x008b] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x00fa A[Catch:{ Exception -> 0x010d, all -> 0x010a }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0110 A[Catch:{ Exception -> 0x010d, all -> 0x010a }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A() {
        /*
            r14 = this;
            java.lang.String r0 = "Failed to save new file. Original file is stored in "
            int r1 = r14.f22304d
            r2 = 14
            r3 = 13
            r4 = 4
            if (r1 == r4) goto L_0x0018
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            goto L_0x0018
        L_0x0010:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats."
            r0.<init>(r1)
            throw r0
        L_0x0018:
            java.io.FileDescriptor r1 = r14.f22302b
            if (r1 != 0) goto L_0x0029
            java.lang.String r1 = r14.f22301a
            if (r1 == 0) goto L_0x0021
            goto L_0x0029
        L_0x0021:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "ExifInterface does not support saving attributes for the current input."
            r0.<init>(r1)
            throw r0
        L_0x0029:
            boolean r1 = r14.f22308h
            if (r1 == 0) goto L_0x003e
            boolean r1 = r14.f22309i
            if (r1 == 0) goto L_0x003e
            boolean r1 = r14.j
            if (r1 == 0) goto L_0x0036
            goto L_0x003e
        L_0x0036:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips"
            r0.<init>(r1)
            throw r0
        L_0x003e:
            int r1 = r14.f22313n
            r5 = 6
            r6 = 0
            if (r1 == r5) goto L_0x004a
            r5 = 7
            if (r1 != r5) goto L_0x0048
            goto L_0x004a
        L_0x0048:
            r1 = r6
            goto L_0x004e
        L_0x004a:
            byte[] r1 = r14.n()
        L_0x004e:
            r14.f22312m = r1
            java.lang.String r1 = "temp"
            java.lang.String r5 = "tmp"
            java.io.File r1 = java.io.File.createTempFile(r1, r5)     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            java.lang.String r5 = r14.f22301a     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            r7 = 0
            if (r5 == 0) goto L_0x006e
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            java.lang.String r9 = r14.f22301a     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            r5.<init>(r9)     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            goto L_0x007c
        L_0x0066:
            r0 = move-exception
            r9 = r6
            goto L_0x016b
        L_0x006a:
            r0 = move-exception
            r9 = r6
            goto L_0x0162
        L_0x006e:
            java.io.FileDescriptor r5 = r14.f22302b     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            int r9 = android.system.OsConstants.SEEK_SET     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            q0.i.c(r5, r7, r9)     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            java.io.FileDescriptor r9 = r14.f22302b     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            r5.<init>(r9)     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
        L_0x007c:
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x015f, all -> 0x015c }
            r9.<init>(r1)     // Catch:{ Exception -> 0x015f, all -> 0x015c }
            w.C1807a.h(r5, r9)     // Catch:{ Exception -> 0x0159, all -> 0x0156 }
            w.C1807a.e(r5)
            w.C1807a.e(r9)
            r5 = 0
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch:{ Exception -> 0x00ed, all -> 0x009c }
            r9.<init>(r1)     // Catch:{ Exception -> 0x00ed, all -> 0x009c }
            java.lang.String r10 = r14.f22301a     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            if (r10 == 0) goto L_0x00a6
            java.io.FileOutputStream r10 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            java.lang.String r11 = r14.f22301a     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            r10.<init>(r11)     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            goto L_0x00b4
        L_0x009c:
            r0 = move-exception
            r12 = r6
            goto L_0x014a
        L_0x00a0:
            r2 = move-exception
            r10 = r6
            r11 = r10
        L_0x00a3:
            r12 = r11
        L_0x00a4:
            r6 = r9
            goto L_0x00f1
        L_0x00a6:
            java.io.FileDescriptor r10 = r14.f22302b     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            int r11 = android.system.OsConstants.SEEK_SET     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            q0.i.c(r10, r7, r11)     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            java.io.FileOutputStream r10 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            java.io.FileDescriptor r11 = r14.f22302b     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            r10.<init>(r11)     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
        L_0x00b4:
            java.io.BufferedInputStream r11 = new java.io.BufferedInputStream     // Catch:{ Exception -> 0x00ea, all -> 0x009c }
            r11.<init>(r9)     // Catch:{ Exception -> 0x00ea, all -> 0x009c }
            java.io.BufferedOutputStream r12 = new java.io.BufferedOutputStream     // Catch:{ Exception -> 0x00e7, all -> 0x00e4 }
            r12.<init>(r10)     // Catch:{ Exception -> 0x00e7, all -> 0x00e4 }
            int r13 = r14.f22304d     // Catch:{ Exception -> 0x00e2 }
            if (r13 != r4) goto L_0x00c9
            r14.B(r11, r12)     // Catch:{ Exception -> 0x00e2 }
            goto L_0x00d4
        L_0x00c6:
            r6 = r11
            goto L_0x014a
        L_0x00c9:
            if (r13 != r3) goto L_0x00cf
            r14.C(r11, r12)     // Catch:{ Exception -> 0x00e2 }
            goto L_0x00d4
        L_0x00cf:
            if (r13 != r2) goto L_0x00d4
            r14.D(r11, r12)     // Catch:{ Exception -> 0x00e2 }
        L_0x00d4:
            w.C1807a.e(r11)
            w.C1807a.e(r12)
            r1.delete()
            r14.f22312m = r6
            return
        L_0x00e0:
            r0 = move-exception
            goto L_0x00c6
        L_0x00e2:
            r2 = move-exception
            goto L_0x00a4
        L_0x00e4:
            r0 = move-exception
            r12 = r6
            goto L_0x00c6
        L_0x00e7:
            r2 = move-exception
            r12 = r6
            goto L_0x00a4
        L_0x00ea:
            r2 = move-exception
            r11 = r6
            goto L_0x00a3
        L_0x00ed:
            r2 = move-exception
            r10 = r6
            r11 = r10
            r12 = r11
        L_0x00f1:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ Exception -> 0x012b }
            r3.<init>(r1)     // Catch:{ Exception -> 0x012b }
            java.lang.String r4 = r14.f22301a     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            if (r4 != 0) goto L_0x0110
            java.io.FileDescriptor r4 = r14.f22302b     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            int r6 = android.system.OsConstants.SEEK_SET     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            q0.i.c(r4, r7, r6)     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            java.io.FileDescriptor r6 = r14.f22302b     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            r4.<init>(r6)     // Catch:{ Exception -> 0x010d, all -> 0x010a }
        L_0x0108:
            r10 = r4
            goto L_0x0118
        L_0x010a:
            r0 = move-exception
            r6 = r3
            goto L_0x0143
        L_0x010d:
            r2 = move-exception
            r6 = r3
            goto L_0x012c
        L_0x0110:
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            java.lang.String r6 = r14.f22301a     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            r4.<init>(r6)     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            goto L_0x0108
        L_0x0118:
            w.C1807a.h(r3, r10)     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            w.C1807a.e(r3)     // Catch:{ all -> 0x00e0 }
            w.C1807a.e(r10)     // Catch:{ all -> 0x00e0 }
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x00e0 }
            java.lang.String r3 = "Failed to save new file"
            r0.<init>(r3, r2)     // Catch:{ all -> 0x00e0 }
            throw r0     // Catch:{ all -> 0x00e0 }
        L_0x0129:
            r0 = move-exception
            goto L_0x0143
        L_0x012b:
            r2 = move-exception
        L_0x012c:
            r5 = 1
            java.io.IOException r3 = new java.io.IOException     // Catch:{ all -> 0x0129 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0129 }
            r4.<init>(r0)     // Catch:{ all -> 0x0129 }
            java.lang.String r0 = r1.getAbsolutePath()     // Catch:{ all -> 0x0129 }
            r4.append(r0)     // Catch:{ all -> 0x0129 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0129 }
            r3.<init>(r0, r2)     // Catch:{ all -> 0x0129 }
            throw r3     // Catch:{ all -> 0x0129 }
        L_0x0143:
            w.C1807a.e(r6)     // Catch:{ all -> 0x00e0 }
            w.C1807a.e(r10)     // Catch:{ all -> 0x00e0 }
            throw r0     // Catch:{ all -> 0x00e0 }
        L_0x014a:
            w.C1807a.e(r6)
            w.C1807a.e(r12)
            if (r5 != 0) goto L_0x0155
            r1.delete()
        L_0x0155:
            throw r0
        L_0x0156:
            r0 = move-exception
        L_0x0157:
            r6 = r5
            goto L_0x016b
        L_0x0159:
            r0 = move-exception
        L_0x015a:
            r6 = r5
            goto L_0x0162
        L_0x015c:
            r0 = move-exception
            r9 = r6
            goto L_0x0157
        L_0x015f:
            r0 = move-exception
            r9 = r6
            goto L_0x015a
        L_0x0162:
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x016a }
            java.lang.String r2 = "Failed to copy original file to temp file"
            r1.<init>(r2, r0)     // Catch:{ all -> 0x016a }
            throw r1     // Catch:{ all -> 0x016a }
        L_0x016a:
            r0 = move-exception
        L_0x016b:
            w.C1807a.e(r6)
            w.C1807a.e(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.h.A():void");
    }

    public final void B(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        d dVar;
        if (f22295t) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        b bVar = new b((InputStream) bufferedInputStream);
        c cVar = new c(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() == -1) {
            cVar.a(-1);
            if (bVar.readByte() == -40) {
                cVar.a(-40);
                String c9 = c("Xmp");
                HashMap[] hashMapArr = this.f22305e;
                if (c9 == null || !this.f22318s) {
                    dVar = null;
                } else {
                    dVar = (d) hashMapArr[0].remove("Xmp");
                }
                cVar.a(-1);
                cVar.a(-31);
                J(cVar);
                if (dVar != null) {
                    hashMapArr[0].put("Xmp", dVar);
                }
                byte[] bArr = new byte[4096];
                while (bVar.readByte() == -1) {
                    byte readByte = bVar.readByte();
                    if (readByte == -39 || readByte == -38) {
                        cVar.a(-1);
                        cVar.a(readByte);
                        C1807a.h(bVar, cVar);
                        return;
                    } else if (readByte != -31) {
                        cVar.a(-1);
                        cVar.a(readByte);
                        int readUnsignedShort = bVar.readUnsignedShort();
                        cVar.c((short) readUnsignedShort);
                        int i6 = readUnsignedShort - 2;
                        if (i6 >= 0) {
                            while (i6 > 0) {
                                int read = bVar.read(bArr, 0, Math.min(i6, 4096));
                                if (read < 0) {
                                    break;
                                }
                                cVar.write(bArr, 0, read);
                                i6 -= read;
                            }
                        } else {
                            throw new IOException("Invalid length");
                        }
                    } else {
                        int readUnsignedShort2 = bVar.readUnsignedShort();
                        int i9 = readUnsignedShort2 - 2;
                        if (i9 >= 0) {
                            byte[] bArr2 = new byte[6];
                            if (i9 >= 6) {
                                if (bVar.read(bArr2) != 6) {
                                    throw new IOException("Invalid exif");
                                } else if (Arrays.equals(bArr2, f22293c0)) {
                                    bVar.a(readUnsignedShort2 - 8);
                                }
                            }
                            cVar.a(-1);
                            cVar.a(readByte);
                            cVar.c((short) readUnsignedShort2);
                            if (i9 >= 6) {
                                i9 = readUnsignedShort2 - 8;
                                cVar.write(bArr2);
                            }
                            while (i9 > 0) {
                                int read2 = bVar.read(bArr, 0, Math.min(i9, 4096));
                                if (read2 < 0) {
                                    break;
                                }
                                cVar.write(bArr, 0, read2);
                                i9 -= read2;
                            }
                        } else {
                            throw new IOException("Invalid length");
                        }
                    }
                }
                throw new IOException("Invalid marker");
            }
            throw new IOException("Invalid marker");
        }
        throw new IOException("Invalid marker");
    }

    public final void C(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        if (f22295t) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        b bVar = new b((InputStream) bufferedInputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        c cVar = new c(bufferedOutputStream, byteOrder);
        byte[] bArr = f22270E;
        C1807a.i(bVar, cVar, bArr.length);
        int i6 = this.f22314o;
        if (i6 == 0) {
            int readInt = bVar.readInt();
            cVar.b(readInt);
            C1807a.i(bVar, cVar, readInt + 8);
        } else {
            C1807a.i(bVar, cVar, (i6 - bArr.length) - 8);
            bVar.a(bVar.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                J(cVar2);
                byte[] byteArray = ((ByteArrayOutputStream) cVar2.f22254a).toByteArray();
                cVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                cVar.b((int) crc32.getValue());
                C1807a.e(byteArrayOutputStream2);
                C1807a.h(bVar, cVar);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                C1807a.e(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            C1807a.e(byteArrayOutputStream);
            throw th;
        }
    }

    public final void D(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        c cVar;
        byte[] bArr;
        int i6;
        int i9;
        boolean z9;
        int i10;
        int i11;
        int i12;
        BufferedInputStream bufferedInputStream2 = bufferedInputStream;
        if (f22295t) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(bufferedInputStream2, byteOrder);
        c cVar2 = new c(bufferedOutputStream, byteOrder);
        byte[] bArr2 = f22274I;
        C1807a.i(bVar, cVar2, bArr2.length);
        byte[] bArr3 = f22275J;
        bVar.a(bArr3.length + 4);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                c cVar3 = new c(byteArrayOutputStream2, byteOrder);
                int i13 = this.f22314o;
                if (i13 != 0) {
                    C1807a.i(bVar, cVar3, (i13 - ((bArr2.length + 4) + bArr3.length)) - 8);
                    bVar.a(4);
                    int readInt = bVar.readInt();
                    if (readInt % 2 != 0) {
                        readInt++;
                    }
                    bVar.a(readInt);
                    J(cVar3);
                } else {
                    byte[] bArr4 = new byte[4];
                    if (bVar.read(bArr4) == 4) {
                        byte[] bArr5 = f22278M;
                        boolean equals = Arrays.equals(bArr4, bArr5);
                        byte[] bArr6 = f22280O;
                        byte[] bArr7 = f22279N;
                        boolean z10 = false;
                        if (equals) {
                            int readInt2 = bVar.readInt();
                            if (readInt2 % 2 == 1) {
                                i12 = readInt2 + 1;
                            } else {
                                i12 = readInt2;
                            }
                            byte[] bArr8 = new byte[i12];
                            bVar.read(bArr8);
                            byte b9 = (byte) (bArr8[0] | 8);
                            bArr8[0] = b9;
                            if (((b9 >> 1) & 1) == 1) {
                                z10 = true;
                            }
                            cVar3.write(bArr5);
                            cVar3.b(readInt2);
                            cVar3.write(bArr8);
                            if (z10) {
                                b(bVar, cVar3, f22281P, (byte[]) null);
                                while (true) {
                                    byte[] bArr9 = new byte[4];
                                    bufferedInputStream2.read(bArr9);
                                    if (!Arrays.equals(bArr9, Q)) {
                                        break;
                                    }
                                    int readInt3 = bVar.readInt();
                                    cVar3.write(bArr9);
                                    cVar3.b(readInt3);
                                    if (readInt3 % 2 == 1) {
                                        readInt3++;
                                    }
                                    C1807a.i(bVar, cVar3, readInt3);
                                }
                                J(cVar3);
                            } else {
                                b(bVar, cVar3, bArr6, bArr7);
                                J(cVar3);
                            }
                        } else if (Arrays.equals(bArr4, bArr6) || Arrays.equals(bArr4, bArr7)) {
                            int readInt4 = bVar.readInt();
                            if (readInt4 % 2 == 1) {
                                i6 = readInt4 + 1;
                            } else {
                                i6 = readInt4;
                            }
                            byte[] bArr10 = new byte[3];
                            boolean equals2 = Arrays.equals(bArr4, bArr6);
                            byte[] bArr11 = f22277L;
                            if (equals2) {
                                bVar.read(bArr10);
                                byte[] bArr12 = new byte[3];
                                cVar = cVar2;
                                if (bVar.read(bArr12) != 3 || !Arrays.equals(bArr11, bArr12)) {
                                    throw new IOException("Encountered error while checking VP8 signature");
                                }
                                i11 = bVar.readInt();
                                i10 = (i11 << 18) >> 18;
                                i6 -= 10;
                                i9 = (i11 << 2) >> 18;
                                z9 = false;
                            } else {
                                cVar = cVar2;
                                if (!Arrays.equals(bArr4, bArr7)) {
                                    i11 = 0;
                                    i10 = 0;
                                    z9 = false;
                                    i9 = 0;
                                } else if (bVar.readByte() == 47) {
                                    i11 = bVar.readInt();
                                    z9 = true;
                                    i10 = (i11 & 16383) + 1;
                                    i9 = ((i11 & 268419072) >>> 14) + 1;
                                    if ((i11 & 268435456) == 0) {
                                        z9 = false;
                                    }
                                    i6 -= 5;
                                } else {
                                    throw new IOException("Encountered error while checking VP8L signature");
                                }
                            }
                            cVar3.write(bArr5);
                            cVar3.b(10);
                            byte[] bArr13 = new byte[10];
                            if (z9) {
                                bArr13[0] = (byte) (bArr13[0] | 16);
                            }
                            bArr13[0] = (byte) (bArr13[0] | 8);
                            int i14 = i10 - 1;
                            int i15 = i9 - 1;
                            bArr = bArr3;
                            bArr13[4] = (byte) i14;
                            bArr13[5] = (byte) (i14 >> 8);
                            bArr13[6] = (byte) (i14 >> 16);
                            bArr13[7] = (byte) i15;
                            bArr13[8] = (byte) (i15 >> 8);
                            bArr13[9] = (byte) (i15 >> 16);
                            cVar3.write(bArr13);
                            cVar3.write(bArr4);
                            cVar3.b(readInt4);
                            if (Arrays.equals(bArr4, bArr6)) {
                                cVar3.write(bArr10);
                                cVar3.write(bArr11);
                                cVar3.b(i11);
                            } else if (Arrays.equals(bArr4, bArr7)) {
                                cVar3.write(47);
                                cVar3.b(i11);
                            }
                            C1807a.i(bVar, cVar3, i6);
                            J(cVar3);
                            C1807a.h(bVar, cVar3);
                            byte[] bArr14 = bArr;
                            c cVar4 = cVar;
                            cVar4.b(byteArrayOutputStream2.size() + bArr14.length);
                            cVar4.write(bArr14);
                            byteArrayOutputStream2.writeTo(cVar4);
                            C1807a.e(byteArrayOutputStream2);
                        }
                    } else {
                        throw new IOException("Encountered invalid length while parsing WebP chunk type");
                    }
                }
                cVar = cVar2;
                bArr = bArr3;
                C1807a.h(bVar, cVar3);
                byte[] bArr142 = bArr;
                c cVar42 = cVar;
                cVar42.b(byteArrayOutputStream2.size() + bArr142.length);
                cVar42.write(bArr142);
                byteArrayOutputStream2.writeTo(cVar42);
                C1807a.e(byteArrayOutputStream2);
            } catch (Exception e9) {
                e = e9;
                byteArrayOutputStream = byteArrayOutputStream2;
                try {
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    C1807a.e(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
                C1807a.e(byteArrayOutputStream);
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            throw new IOException("Failed to save WebP file", e);
        }
    }

    public final void E(String str) {
        int i6;
        e eVar;
        d dVar;
        String str2 = str;
        char c9 = 0;
        int i9 = 1;
        int i10 = 2;
        if (str2 != null && f22290Z.contains("Orientation")) {
            if ("Orientation".equals("GPSTimeStamp")) {
                Matcher matcher = e0.matcher(str2);
                if (matcher.find()) {
                    str2 = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                } else {
                    return;
                }
            } else {
                try {
                    str2 = ((long) (Double.parseDouble(str) * 10000.0d)) + "/" + 10000;
                } catch (NumberFormatException unused) {
                    return;
                }
            }
        }
        int i11 = 0;
        while (i11 < f22286V.length) {
            if ((i11 != 4 || this.f22308h) && (eVar = (e) f22289Y[i11].get("Orientation")) != null) {
                HashMap[] hashMapArr = this.f22305e;
                if (str2 != null) {
                    Pair p5 = p(str2);
                    int intValue = ((Integer) p5.first).intValue();
                    int i12 = -1;
                    int i13 = eVar.f22262c;
                    if (!(i13 == intValue || i13 == ((Integer) p5.second).intValue())) {
                        int i14 = eVar.f22263d;
                        if (i14 != -1 && (i14 == ((Integer) p5.first).intValue() || i14 == ((Integer) p5.second).intValue())) {
                            i13 = i14;
                        } else if (!(i13 == i9 || i13 == 7 || i13 == i10)) {
                            if (f22295t) {
                                String[] strArr = f22282R;
                                String str3 = strArr[i13];
                                if (i14 != -1) {
                                    String str4 = strArr[i14];
                                }
                                String str5 = strArr[((Integer) p5.first).intValue()];
                                if (((Integer) p5.second).intValue() != -1) {
                                    String str6 = strArr[((Integer) p5.second).intValue()];
                                }
                            }
                        }
                    }
                    int[] iArr = f22283S;
                    switch (i13) {
                        case 1:
                            HashMap hashMap = hashMapArr[i11];
                            i6 = 1;
                            if (str2.length() == 1) {
                                if (str2.charAt(0) >= '0' && str2.charAt(0) <= '1') {
                                    dVar = new d(new byte[]{(byte) (str2.charAt(0) - '0')}, 1, 1);
                                    hashMap.put("Orientation", dVar);
                                    continue;
                                }
                            }
                            byte[] bytes = str2.getBytes(f22292b0);
                            dVar = new d(bytes, 1, bytes.length);
                            hashMap.put("Orientation", dVar);
                            continue;
                        case 2:
                        case 7:
                            hashMapArr[i11].put("Orientation", d.a(str2));
                            break;
                        case 3:
                            String[] split = str2.split(",", -1);
                            int[] iArr2 = new int[split.length];
                            for (int i15 = 0; i15 < split.length; i15++) {
                                iArr2[i15] = Integer.parseInt(split[i15]);
                            }
                            hashMapArr[i11].put("Orientation", d.f(iArr2, this.f22307g));
                            break;
                        case 4:
                            String[] split2 = str2.split(",", -1);
                            long[] jArr = new long[split2.length];
                            for (int i16 = 0; i16 < split2.length; i16++) {
                                jArr[i16] = Long.parseLong(split2[i16]);
                            }
                            hashMapArr[i11].put("Orientation", d.c(jArr, this.f22307g));
                            break;
                        case 5:
                            int i17 = -1;
                            String[] split3 = str2.split(",", -1);
                            f[] fVarArr = new f[split3.length];
                            int i18 = 0;
                            while (i18 < split3.length) {
                                String[] split4 = split3[i18].split("/", i17);
                                fVarArr[i18] = new f((long) Double.parseDouble(split4[0]), (long) Double.parseDouble(split4[1]));
                                i18++;
                                i17 = -1;
                            }
                            hashMapArr[i11].put("Orientation", d.d(fVarArr, this.f22307g));
                            break;
                        case 9:
                            String[] split5 = str2.split(",", -1);
                            int length = split5.length;
                            int[] iArr3 = new int[length];
                            for (int i19 = 0; i19 < split5.length; i19++) {
                                iArr3[i19] = Integer.parseInt(split5[i19]);
                            }
                            HashMap hashMap2 = hashMapArr[i11];
                            ByteOrder byteOrder = this.f22307g;
                            ByteBuffer wrap = ByteBuffer.wrap(new byte[(iArr[9] * length)]);
                            wrap.order(byteOrder);
                            for (int i20 = 0; i20 < length; i20++) {
                                wrap.putInt(iArr3[i20]);
                            }
                            hashMap2.put("Orientation", new d(wrap.array(), 9, length));
                            break;
                        case 10:
                            String[] split6 = str2.split(",", -1);
                            int length2 = split6.length;
                            f[] fVarArr2 = new f[length2];
                            int i21 = 0;
                            while (i21 < split6.length) {
                                String[] split7 = split6[i21].split("/", i12);
                                f[] fVarArr3 = fVarArr2;
                                fVarArr3[i21] = new f((long) Double.parseDouble(split7[c9]), (long) Double.parseDouble(split7[i9]));
                                i21++;
                                fVarArr2 = fVarArr3;
                                c9 = 0;
                                i9 = 1;
                                i12 = -1;
                            }
                            f[] fVarArr4 = fVarArr2;
                            HashMap hashMap3 = hashMapArr[i11];
                            ByteOrder byteOrder2 = this.f22307g;
                            ByteBuffer wrap2 = ByteBuffer.wrap(new byte[(iArr[10] * length2)]);
                            wrap2.order(byteOrder2);
                            for (int i22 = 0; i22 < length2; i22++) {
                                f fVar = fVarArr4[i22];
                                wrap2.putInt((int) fVar.f22264a);
                                wrap2.putInt((int) fVar.f22265b);
                            }
                            hashMap3.put("Orientation", new d(wrap2.array(), 10, length2));
                            break;
                        case 12:
                            String[] split8 = str2.split(",", -1);
                            int length3 = split8.length;
                            double[] dArr = new double[length3];
                            for (int i23 = 0; i23 < split8.length; i23 += i9) {
                                dArr[i23] = Double.parseDouble(split8[i23]);
                            }
                            HashMap hashMap4 = hashMapArr[i11];
                            ByteOrder byteOrder3 = this.f22307g;
                            ByteBuffer wrap3 = ByteBuffer.wrap(new byte[(iArr[12] * length3)]);
                            wrap3.order(byteOrder3);
                            for (int i24 = 0; i24 < length3; i24 += i9) {
                                wrap3.putDouble(dArr[i24]);
                            }
                            hashMap4.put("Orientation", new d(wrap3.array(), 12, length3));
                            break;
                    }
                } else {
                    hashMapArr[i11].remove("Orientation");
                }
            }
            i6 = 1;
            i11 += i6;
            c9 = 0;
            i9 = 1;
            i10 = 2;
        }
    }

    public final void F(b bVar) {
        d dVar;
        b bVar2 = bVar;
        HashMap hashMap = this.f22305e[4];
        d dVar2 = (d) hashMap.get("Compression");
        if (dVar2 != null) {
            int h5 = dVar2.h(this.f22307g);
            this.f22313n = h5;
            if (h5 != 1) {
                if (h5 == 6) {
                    q(bVar2, hashMap);
                    return;
                } else if (h5 != 7) {
                    return;
                }
            }
            d dVar3 = (d) hashMap.get("BitsPerSample");
            if (dVar3 != null) {
                int[] iArr = (int[]) dVar3.j(this.f22307g);
                int[] iArr2 = f22298w;
                if (!Arrays.equals(iArr2, iArr)) {
                    if (this.f22304d == 3 && (dVar = (d) hashMap.get("PhotometricInterpretation")) != null) {
                        int h9 = dVar.h(this.f22307g);
                        if ((h9 != 1 || !Arrays.equals(iArr, x)) && (h9 != 6 || !Arrays.equals(iArr, iArr2))) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                d dVar4 = (d) hashMap.get("StripOffsets");
                d dVar5 = (d) hashMap.get("StripByteCounts");
                if (dVar4 != null && dVar5 != null) {
                    long[] g5 = C1807a.g(dVar4.j(this.f22307g));
                    long[] g9 = C1807a.g(dVar5.j(this.f22307g));
                    if (g5 != null && g5.length != 0 && g9 != null && g9.length != 0 && g5.length == g9.length) {
                        long j5 = 0;
                        for (long j9 : g9) {
                            j5 += j9;
                        }
                        int i6 = (int) j5;
                        byte[] bArr = new byte[i6];
                        this.j = true;
                        this.f22309i = true;
                        this.f22308h = true;
                        int i9 = 0;
                        int i10 = 0;
                        int i11 = 0;
                        while (i9 < g5.length) {
                            int i12 = (int) g5[i9];
                            int i13 = (int) g9[i9];
                            if (i9 < g5.length - 1 && ((long) (i12 + i13)) != g5[i9 + 1]) {
                                this.j = false;
                            }
                            int i14 = i12 - i10;
                            if (i14 >= 0) {
                                long j10 = (long) i14;
                                if (bVar2.skip(j10) == j10) {
                                    int i15 = i10 + i14;
                                    byte[] bArr2 = new byte[i13];
                                    if (bVar2.read(bArr2) == i13) {
                                        i10 = i15 + i13;
                                        System.arraycopy(bArr2, 0, bArr, i11, i13);
                                        i11 += i13;
                                        i9++;
                                    } else {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        this.f22312m = bArr;
                        if (this.j) {
                            this.f22310k = (int) g5[0];
                            this.f22311l = i6;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.f22313n = 6;
        q(bVar2, hashMap);
    }

    public final void G(int i6, int i9) {
        HashMap[] hashMapArr = this.f22305e;
        if (!hashMapArr[i6].isEmpty() && !hashMapArr[i9].isEmpty()) {
            d dVar = (d) hashMapArr[i6].get("ImageLength");
            d dVar2 = (d) hashMapArr[i6].get("ImageWidth");
            d dVar3 = (d) hashMapArr[i9].get("ImageLength");
            d dVar4 = (d) hashMapArr[i9].get("ImageWidth");
            if (dVar != null && dVar2 != null && dVar3 != null && dVar4 != null) {
                int h5 = dVar.h(this.f22307g);
                int h9 = dVar2.h(this.f22307g);
                int h10 = dVar3.h(this.f22307g);
                int h11 = dVar4.h(this.f22307g);
                if (h5 < h10 && h9 < h11) {
                    HashMap hashMap = hashMapArr[i6];
                    hashMapArr[i6] = hashMapArr[i9];
                    hashMapArr[i9] = hashMap;
                }
            }
        }
    }

    public final void H(g gVar, int i6) {
        d dVar;
        d dVar2;
        HashMap[] hashMapArr = this.f22305e;
        d dVar3 = (d) hashMapArr[i6].get("DefaultCropSize");
        d dVar4 = (d) hashMapArr[i6].get("SensorTopBorder");
        d dVar5 = (d) hashMapArr[i6].get("SensorLeftBorder");
        d dVar6 = (d) hashMapArr[i6].get("SensorBottomBorder");
        d dVar7 = (d) hashMapArr[i6].get("SensorRightBorder");
        if (dVar3 != null) {
            if (dVar3.f22256a == 5) {
                f[] fVarArr = (f[]) dVar3.j(this.f22307g);
                if (fVarArr == null || fVarArr.length != 2) {
                    Arrays.toString(fVarArr);
                    return;
                }
                f fVar = fVarArr[0];
                f[] fVarArr2 = {fVar};
                dVar2 = d.d(fVarArr2, this.f22307g);
                f fVar2 = fVarArr[1];
                f[] fVarArr3 = {fVar2};
                dVar = d.d(fVarArr3, this.f22307g);
            } else {
                int[] iArr = (int[]) dVar3.j(this.f22307g);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    dVar2 = d.e(iArr[0], this.f22307g);
                    dVar = d.e(iArr[1], this.f22307g);
                }
            }
            hashMapArr[i6].put("ImageWidth", dVar2);
            hashMapArr[i6].put("ImageLength", dVar);
        } else if (dVar4 == null || dVar5 == null || dVar6 == null || dVar7 == null) {
            d dVar8 = (d) hashMapArr[i6].get("ImageLength");
            d dVar9 = (d) hashMapArr[i6].get("ImageWidth");
            if (dVar8 == null || dVar9 == null) {
                d dVar10 = (d) hashMapArr[i6].get("JPEGInterchangeFormat");
                d dVar11 = (d) hashMapArr[i6].get("JPEGInterchangeFormatLength");
                if (dVar10 != null && dVar11 != null) {
                    int h5 = dVar10.h(this.f22307g);
                    int h9 = dVar10.h(this.f22307g);
                    gVar.b((long) h5);
                    byte[] bArr = new byte[h9];
                    gVar.read(bArr);
                    g(new b(bArr), h5, i6);
                }
            }
        } else {
            int h10 = dVar4.h(this.f22307g);
            int h11 = dVar6.h(this.f22307g);
            int h12 = dVar7.h(this.f22307g);
            int h13 = dVar5.h(this.f22307g);
            if (h11 > h10 && h12 > h13) {
                d e9 = d.e(h11 - h10, this.f22307g);
                d e10 = d.e(h12 - h13, this.f22307g);
                hashMapArr[i6].put("ImageLength", e9);
                hashMapArr[i6].put("ImageWidth", e10);
            }
        }
    }

    public final void I() {
        G(0, 5);
        G(0, 4);
        G(5, 4);
        HashMap[] hashMapArr = this.f22305e;
        d dVar = (d) hashMapArr[1].get("PixelXDimension");
        d dVar2 = (d) hashMapArr[1].get("PixelYDimension");
        if (!(dVar == null || dVar2 == null)) {
            hashMapArr[0].put("ImageWidth", dVar);
            hashMapArr[0].put("ImageLength", dVar2);
        }
        if (hashMapArr[4].isEmpty() && r(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        r(hashMapArr[4]);
        z(0, "ThumbnailOrientation", "Orientation");
        z(0, "ThumbnailImageLength", "ImageLength");
        z(0, "ThumbnailImageWidth", "ImageWidth");
        z(5, "ThumbnailOrientation", "Orientation");
        z(5, "ThumbnailImageLength", "ImageLength");
        z(5, "ThumbnailImageWidth", "ImageWidth");
        z(4, "Orientation", "ThumbnailOrientation");
        z(4, "ImageLength", "ThumbnailImageLength");
        z(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final void J(c cVar) {
        HashMap[] hashMapArr;
        int[] iArr;
        short s3;
        HashMap[] hashMapArr2;
        HashMap[] hashMapArr3;
        Object[] objArr;
        c cVar2 = cVar;
        e[][] eVarArr = f22286V;
        int[] iArr2 = new int[eVarArr.length];
        int[] iArr3 = new int[eVarArr.length];
        e[] eVarArr2 = f22287W;
        for (e eVar : eVarArr2) {
            y(eVar.f22261b);
        }
        if (this.f22308h) {
            if (this.f22309i) {
                y("StripOffsets");
                y("StripByteCounts");
            } else {
                y("JPEGInterchangeFormat");
                y("JPEGInterchangeFormatLength");
            }
        }
        int i6 = 0;
        while (true) {
            int length = eVarArr.length;
            hashMapArr = this.f22305e;
            if (i6 >= length) {
                break;
            }
            Object[] array = hashMapArr[i6].entrySet().toArray();
            int length2 = array.length;
            int i9 = 0;
            while (i9 < length2) {
                Map.Entry entry = (Map.Entry) array[i9];
                if (entry.getValue() == null) {
                    objArr = array;
                    hashMapArr[i6].remove(entry.getKey());
                } else {
                    objArr = array;
                }
                i9++;
                array = objArr;
            }
            i6++;
        }
        if (!hashMapArr[1].isEmpty()) {
            hashMapArr[0].put(eVarArr2[1].f22261b, d.b(0, this.f22307g));
        }
        if (!hashMapArr[2].isEmpty()) {
            hashMapArr[0].put(eVarArr2[2].f22261b, d.b(0, this.f22307g));
        }
        if (!hashMapArr[3].isEmpty()) {
            hashMapArr[1].put(eVarArr2[3].f22261b, d.b(0, this.f22307g));
        }
        if (this.f22308h) {
            if (this.f22309i) {
                hashMapArr[4].put("StripOffsets", d.e(0, this.f22307g));
                hashMapArr[4].put("StripByteCounts", d.e(this.f22311l, this.f22307g));
            } else {
                hashMapArr[4].put("JPEGInterchangeFormat", d.b(0, this.f22307g));
                hashMapArr[4].put("JPEGInterchangeFormatLength", d.b((long) this.f22311l, this.f22307g));
            }
        }
        int i10 = 0;
        while (true) {
            int length3 = eVarArr.length;
            iArr = f22283S;
            if (i10 >= length3) {
                break;
            }
            int i11 = 0;
            for (Map.Entry value : hashMapArr[i10].entrySet()) {
                d dVar = (d) value.getValue();
                dVar.getClass();
                int i12 = iArr[dVar.f22256a] * dVar.f22257b;
                if (i12 > 4) {
                    i11 += i12;
                }
            }
            iArr3[i10] = iArr3[i10] + i11;
            i10++;
        }
        int i13 = 8;
        for (int i14 = 0; i14 < eVarArr.length; i14++) {
            if (!hashMapArr[i14].isEmpty()) {
                iArr2[i14] = i13;
                i13 += (hashMapArr[i14].size() * 12) + 6 + iArr3[i14];
            }
        }
        if (this.f22308h) {
            if (this.f22309i) {
                hashMapArr[4].put("StripOffsets", d.e(i13, this.f22307g));
            } else {
                hashMapArr[4].put("JPEGInterchangeFormat", d.b((long) i13, this.f22307g));
            }
            this.f22310k = i13;
            i13 += this.f22311l;
        }
        if (this.f22304d == 4) {
            i13 += 8;
        }
        if (f22295t) {
            for (int i15 = 0; i15 < eVarArr.length; i15++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", new Object[]{Integer.valueOf(i15), Integer.valueOf(iArr2[i15]), Integer.valueOf(hashMapArr[i15].size()), Integer.valueOf(iArr3[i15]), Integer.valueOf(i13)});
            }
        }
        if (!hashMapArr[1].isEmpty()) {
            hashMapArr[0].put(eVarArr2[1].f22261b, d.b((long) iArr2[1], this.f22307g));
        }
        if (!hashMapArr[2].isEmpty()) {
            hashMapArr[0].put(eVarArr2[2].f22261b, d.b((long) iArr2[2], this.f22307g));
        }
        if (!hashMapArr[3].isEmpty()) {
            hashMapArr[1].put(eVarArr2[3].f22261b, d.b((long) iArr2[3], this.f22307g));
        }
        int i16 = this.f22304d;
        if (i16 == 4) {
            cVar2.c((short) i13);
            cVar2.write(f22293c0);
        } else if (i16 == 13) {
            cVar2.b(i13);
            cVar2.write(f22271F);
        } else if (i16 == 14) {
            cVar2.write(f22276K);
            cVar2.b(i13);
        }
        if (this.f22307g == ByteOrder.BIG_ENDIAN) {
            s3 = 19789;
        } else {
            s3 = 18761;
        }
        cVar2.c(s3);
        cVar2.f22255b = this.f22307g;
        cVar2.c((short) 42);
        cVar2.b((int) 8);
        int i17 = 0;
        while (i17 < eVarArr.length) {
            if (!hashMapArr[i17].isEmpty()) {
                cVar2.c((short) hashMapArr[i17].size());
                int size = (hashMapArr[i17].size() * 12) + iArr2[i17] + 2 + 4;
                for (Map.Entry entry2 : hashMapArr[i17].entrySet()) {
                    int i18 = ((e) f22289Y[i17].get(entry2.getKey())).f22260a;
                    d dVar2 = (d) entry2.getValue();
                    dVar2.getClass();
                    int i19 = dVar2.f22256a;
                    int i20 = iArr[i19];
                    int i21 = dVar2.f22257b;
                    int i22 = i20 * i21;
                    cVar2.c((short) i18);
                    cVar2.c((short) i19);
                    cVar2.b(i21);
                    if (i22 > 4) {
                        hashMapArr3 = hashMapArr;
                        cVar2.b((int) ((long) size));
                        size += i22;
                    } else {
                        hashMapArr3 = hashMapArr;
                        cVar2.write(dVar2.f22259d);
                        if (i22 < 4) {
                            while (i22 < 4) {
                                cVar2.a(0);
                                i22++;
                            }
                        }
                    }
                    hashMapArr = hashMapArr3;
                }
                hashMapArr2 = hashMapArr;
                if (i17 != 0 || hashMapArr2[4].isEmpty()) {
                    cVar2.b((int) 0);
                } else {
                    cVar2.b((int) ((long) iArr2[4]));
                }
                for (Map.Entry value2 : hashMapArr2[i17].entrySet()) {
                    byte[] bArr = ((d) value2.getValue()).f22259d;
                    if (bArr.length > 4) {
                        cVar2.write(bArr, 0, bArr.length);
                    }
                }
            } else {
                hashMapArr2 = hashMapArr;
            }
            i17++;
            hashMapArr = hashMapArr2;
        }
        if (this.f22308h) {
            cVar2.write(n());
        }
        if (this.f22304d == 14 && i13 % 2 == 1) {
            cVar2.a(0);
        }
        cVar2.f22255b = ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String c9 = c("DateTimeOriginal");
        HashMap[] hashMapArr = this.f22305e;
        if (c9 != null && c("DateTime") == null) {
            hashMapArr[0].put("DateTime", d.a(c9));
        }
        if (c("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", d.b(0, this.f22307g));
        }
        if (c("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", d.b(0, this.f22307g));
        }
        if (c("Orientation") == null) {
            hashMapArr[0].put("Orientation", d.b(0, this.f22307g));
        }
        if (c("LightSource") == null) {
            hashMapArr[1].put("LightSource", d.b(0, this.f22307g));
        }
    }

    public final String c(String str) {
        d e9 = e(str);
        if (e9 != null) {
            if (!f22290Z.contains(str)) {
                return e9.i(this.f22307g);
            }
            if (str.equals("GPSTimeStamp")) {
                int i6 = e9.f22256a;
                if (i6 != 5 && i6 != 10) {
                    return null;
                }
                f[] fVarArr = (f[]) e9.j(this.f22307g);
                if (fVarArr == null || fVarArr.length != 3) {
                    Arrays.toString(fVarArr);
                    return null;
                }
                f fVar = fVarArr[0];
                Integer valueOf = Integer.valueOf((int) (((float) fVar.f22264a) / ((float) fVar.f22265b)));
                f fVar2 = fVarArr[1];
                Integer valueOf2 = Integer.valueOf((int) (((float) fVar2.f22264a) / ((float) fVar2.f22265b)));
                f fVar3 = fVarArr[2];
                return String.format("%02d:%02d:%02d", new Object[]{valueOf, valueOf2, Integer.valueOf((int) (((float) fVar3.f22264a) / ((float) fVar3.f22265b)))});
            }
            try {
                return Double.toString(e9.g(this.f22307g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int d() {
        d e9 = e("Orientation");
        if (e9 == null) {
            return 1;
        }
        try {
            return e9.h(this.f22307g);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    public final d e(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i6 = 0; i6 < f22286V.length; i6++) {
            d dVar = (d) this.f22305e[i6].get(str);
            if (dVar != null) {
                return dVar;
            }
        }
        return null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:53|54|55) */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0114, code lost:
        throw new java.lang.UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0115, code lost:
        r1.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0118, code lost:
        throw r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0046, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x010d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(q0.g r12) {
        /*
            r11 = this;
            java.lang.String r0 = "yes"
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 < r2) goto L_0x0119
            android.media.MediaMetadataRetriever r1 = new android.media.MediaMetadataRetriever
            r1.<init>()
            q0.a r2 = new q0.a     // Catch:{ RuntimeException -> 0x010d }
            r2.<init>(r12)     // Catch:{ RuntimeException -> 0x010d }
            q0.j.a(r1, r2)     // Catch:{ RuntimeException -> 0x010d }
            r2 = 33
            java.lang.String r2 = r1.extractMetadata(r2)     // Catch:{ RuntimeException -> 0x010d }
            r3 = 34
            java.lang.String r3 = r1.extractMetadata(r3)     // Catch:{ RuntimeException -> 0x010d }
            r4 = 26
            java.lang.String r4 = r1.extractMetadata(r4)     // Catch:{ RuntimeException -> 0x010d }
            r5 = 17
            java.lang.String r5 = r1.extractMetadata(r5)     // Catch:{ RuntimeException -> 0x010d }
            boolean r4 = r0.equals(r4)     // Catch:{ RuntimeException -> 0x010d }
            if (r4 == 0) goto L_0x0049
            r0 = 29
            java.lang.String r0 = r1.extractMetadata(r0)     // Catch:{ RuntimeException -> 0x010d }
            r4 = 30
            java.lang.String r4 = r1.extractMetadata(r4)     // Catch:{ RuntimeException -> 0x010d }
            r5 = 31
            java.lang.String r5 = r1.extractMetadata(r5)     // Catch:{ RuntimeException -> 0x010d }
            goto L_0x0065
        L_0x0046:
            r12 = move-exception
            goto L_0x0115
        L_0x0049:
            boolean r0 = r0.equals(r5)     // Catch:{ RuntimeException -> 0x010d }
            if (r0 == 0) goto L_0x0062
            r0 = 18
            java.lang.String r0 = r1.extractMetadata(r0)     // Catch:{ RuntimeException -> 0x010d }
            r4 = 19
            java.lang.String r4 = r1.extractMetadata(r4)     // Catch:{ RuntimeException -> 0x010d }
            r5 = 24
            java.lang.String r5 = r1.extractMetadata(r5)     // Catch:{ RuntimeException -> 0x010d }
            goto L_0x0065
        L_0x0062:
            r0 = 0
            r4 = r0
            r5 = r4
        L_0x0065:
            java.util.HashMap[] r6 = r11.f22305e
            r7 = 0
            if (r0 == 0) goto L_0x007b
            r8 = r6[r7]     // Catch:{ RuntimeException -> 0x010d }
            java.lang.String r9 = "ImageWidth"
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ RuntimeException -> 0x010d }
            java.nio.ByteOrder r10 = r11.f22307g     // Catch:{ RuntimeException -> 0x010d }
            q0.d r0 = q0.d.e(r0, r10)     // Catch:{ RuntimeException -> 0x010d }
            r8.put(r9, r0)     // Catch:{ RuntimeException -> 0x010d }
        L_0x007b:
            if (r4 == 0) goto L_0x008e
            r0 = r6[r7]     // Catch:{ RuntimeException -> 0x010d }
            java.lang.String r8 = "ImageLength"
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ RuntimeException -> 0x010d }
            java.nio.ByteOrder r9 = r11.f22307g     // Catch:{ RuntimeException -> 0x010d }
            q0.d r4 = q0.d.e(r4, r9)     // Catch:{ RuntimeException -> 0x010d }
            r0.put(r8, r4)     // Catch:{ RuntimeException -> 0x010d }
        L_0x008e:
            r0 = 6
            if (r5 == 0) goto L_0x00b6
            int r4 = java.lang.Integer.parseInt(r5)     // Catch:{ RuntimeException -> 0x010d }
            r5 = 90
            if (r4 == r5) goto L_0x00a8
            r5 = 180(0xb4, float:2.52E-43)
            if (r4 == r5) goto L_0x00a6
            r5 = 270(0x10e, float:3.78E-43)
            if (r4 == r5) goto L_0x00a3
            r4 = 1
            goto L_0x00a9
        L_0x00a3:
            r4 = 8
            goto L_0x00a9
        L_0x00a6:
            r4 = 3
            goto L_0x00a9
        L_0x00a8:
            r4 = 6
        L_0x00a9:
            r5 = r6[r7]     // Catch:{ RuntimeException -> 0x010d }
            java.lang.String r6 = "Orientation"
            java.nio.ByteOrder r8 = r11.f22307g     // Catch:{ RuntimeException -> 0x010d }
            q0.d r4 = q0.d.e(r4, r8)     // Catch:{ RuntimeException -> 0x010d }
            r5.put(r6, r4)     // Catch:{ RuntimeException -> 0x010d }
        L_0x00b6:
            if (r2 == 0) goto L_0x0109
            if (r3 == 0) goto L_0x0109
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ RuntimeException -> 0x010d }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ RuntimeException -> 0x010d }
            if (r3 <= r0) goto L_0x0101
            long r4 = (long) r2     // Catch:{ RuntimeException -> 0x010d }
            r12.b(r4)     // Catch:{ RuntimeException -> 0x010d }
            byte[] r4 = new byte[r0]     // Catch:{ RuntimeException -> 0x010d }
            int r5 = r12.read(r4)     // Catch:{ RuntimeException -> 0x010d }
            if (r5 != r0) goto L_0x00f9
            int r2 = r2 + r0
            int r3 = r3 + -6
            byte[] r0 = f22293c0     // Catch:{ RuntimeException -> 0x010d }
            boolean r0 = java.util.Arrays.equals(r4, r0)     // Catch:{ RuntimeException -> 0x010d }
            if (r0 == 0) goto L_0x00f1
            byte[] r0 = new byte[r3]     // Catch:{ RuntimeException -> 0x010d }
            int r12 = r12.read(r0)     // Catch:{ RuntimeException -> 0x010d }
            if (r12 != r3) goto L_0x00e9
            r11.f22314o = r2     // Catch:{ RuntimeException -> 0x010d }
            r11.w(r0, r7)     // Catch:{ RuntimeException -> 0x010d }
            goto L_0x0109
        L_0x00e9:
            java.io.IOException r12 = new java.io.IOException     // Catch:{ RuntimeException -> 0x010d }
            java.lang.String r0 = "Can't read exif"
            r12.<init>(r0)     // Catch:{ RuntimeException -> 0x010d }
            throw r12     // Catch:{ RuntimeException -> 0x010d }
        L_0x00f1:
            java.io.IOException r12 = new java.io.IOException     // Catch:{ RuntimeException -> 0x010d }
            java.lang.String r0 = "Invalid identifier"
            r12.<init>(r0)     // Catch:{ RuntimeException -> 0x010d }
            throw r12     // Catch:{ RuntimeException -> 0x010d }
        L_0x00f9:
            java.io.IOException r12 = new java.io.IOException     // Catch:{ RuntimeException -> 0x010d }
            java.lang.String r0 = "Can't read identifier"
            r12.<init>(r0)     // Catch:{ RuntimeException -> 0x010d }
            throw r12     // Catch:{ RuntimeException -> 0x010d }
        L_0x0101:
            java.io.IOException r12 = new java.io.IOException     // Catch:{ RuntimeException -> 0x010d }
            java.lang.String r0 = "Invalid exif length"
            r12.<init>(r0)     // Catch:{ RuntimeException -> 0x010d }
            throw r12     // Catch:{ RuntimeException -> 0x010d }
        L_0x0109:
            r1.release()
            return
        L_0x010d:
            java.lang.UnsupportedOperationException r12 = new java.lang.UnsupportedOperationException     // Catch:{ all -> 0x0046 }
            java.lang.String r0 = "Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported."
            r12.<init>(r0)     // Catch:{ all -> 0x0046 }
            throw r12     // Catch:{ all -> 0x0046 }
        L_0x0115:
            r1.release()
            throw r12
        L_0x0119:
            java.lang.UnsupportedOperationException r12 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Reading EXIF from HEIF files is supported from SDK 28 and above"
            r12.<init>(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.h.f(q0.g):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0141 A[LOOP:0: B:8:0x0023->B:73:0x0141, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0148 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(q0.b r23, int r24, int r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r25
            boolean r3 = f22295t
            if (r3 == 0) goto L_0x000d
            java.util.Objects.toString(r23)
        L_0x000d:
            java.nio.ByteOrder r4 = java.nio.ByteOrder.BIG_ENDIAN
            r1.f22251b = r4
            byte r4 = r23.readByte()
            java.lang.String r5 = "Invalid marker: "
            r6 = -1
            if (r4 != r6) goto L_0x018b
            byte r7 = r23.readByte()
            r8 = -40
            if (r7 != r8) goto L_0x0173
            r4 = 2
        L_0x0023:
            byte r5 = r23.readByte()
            if (r5 != r6) goto L_0x0159
            byte r5 = r23.readByte()
            if (r3 == 0) goto L_0x0034
            r7 = r5 & 255(0xff, float:3.57E-43)
            java.lang.Integer.toHexString(r7)
        L_0x0034:
            r7 = -39
            if (r5 == r7) goto L_0x0154
            r7 = -38
            if (r5 != r7) goto L_0x003e
            goto L_0x0154
        L_0x003e:
            int r7 = r23.readUnsignedShort()
            int r8 = r7 + -2
            r9 = 4
            int r4 = r4 + r9
            if (r3 == 0) goto L_0x004d
            r10 = r5 & 255(0xff, float:3.57E-43)
            java.lang.Integer.toHexString(r10)
        L_0x004d:
            java.lang.String r10 = "Invalid length"
            if (r8 < 0) goto L_0x014e
            java.util.HashMap[] r11 = r0.f22305e
            r12 = 0
            r13 = 1
            r14 = -31
            if (r5 == r14) goto L_0x00ca
            r14 = -2
            if (r5 == r14) goto L_0x009f
            switch(r5) {
                case -64: goto L_0x006a;
                case -63: goto L_0x006a;
                case -62: goto L_0x006a;
                case -61: goto L_0x006a;
                default: goto L_0x005f;
            }
        L_0x005f:
            switch(r5) {
                case -59: goto L_0x006a;
                case -58: goto L_0x006a;
                case -57: goto L_0x006a;
                default: goto L_0x0062;
            }
        L_0x0062:
            switch(r5) {
                case -55: goto L_0x006a;
                case -54: goto L_0x006a;
                case -53: goto L_0x006a;
                default: goto L_0x0065;
            }
        L_0x0065:
            switch(r5) {
                case -51: goto L_0x006a;
                case -50: goto L_0x006a;
                case -49: goto L_0x006a;
                default: goto L_0x0068;
            }
        L_0x0068:
            goto L_0x013f
        L_0x006a:
            r1.a(r13)
            r5 = r11[r2]
            if (r2 == r9) goto L_0x0074
            java.lang.String r8 = "ImageLength"
            goto L_0x0076
        L_0x0074:
            java.lang.String r8 = "ThumbnailImageLength"
        L_0x0076:
            int r12 = r23.readUnsignedShort()
            long r12 = (long) r12
            java.nio.ByteOrder r14 = r0.f22307g
            q0.d r12 = q0.d.b(r12, r14)
            r5.put(r8, r12)
            r5 = r11[r2]
            if (r2 == r9) goto L_0x008b
            java.lang.String r8 = "ImageWidth"
            goto L_0x008d
        L_0x008b:
            java.lang.String r8 = "ThumbnailImageWidth"
        L_0x008d:
            int r9 = r23.readUnsignedShort()
            long r11 = (long) r9
            java.nio.ByteOrder r9 = r0.f22307g
            q0.d r9 = q0.d.b(r11, r9)
            r5.put(r8, r9)
            int r8 = r7 + -7
            goto L_0x013f
        L_0x009f:
            byte[] r5 = new byte[r8]
            int r7 = r1.read(r5)
            if (r7 != r8) goto L_0x00c2
            java.lang.String r7 = "UserComment"
            java.lang.String r8 = r0.c(r7)
            if (r8 != 0) goto L_0x00bf
            r8 = r11[r13]
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r11 = f22292b0
            r9.<init>(r5, r11)
            q0.d r5 = q0.d.a(r9)
            r8.put(r7, r5)
        L_0x00bf:
            r8 = 0
            goto L_0x013f
        L_0x00c2:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Invalid exif"
            r1.<init>(r2)
            throw r1
        L_0x00ca:
            byte[] r5 = new byte[r8]
            r1.readFully(r5)
            int r7 = r4 + r8
            byte[] r9 = f22293c0
            if (r9 != 0) goto L_0x00d6
            goto L_0x00e4
        L_0x00d6:
            int r14 = r9.length
            if (r8 >= r14) goto L_0x00da
            goto L_0x00e4
        L_0x00da:
            r14 = 0
        L_0x00db:
            int r15 = r9.length
            if (r14 >= r15) goto L_0x0127
            byte r15 = r5[r14]
            byte r6 = r9[r14]
            if (r15 == r6) goto L_0x0123
        L_0x00e4:
            byte[] r6 = f22294d0
            if (r6 != 0) goto L_0x00e9
            goto L_0x013d
        L_0x00e9:
            int r9 = r6.length
            if (r8 >= r9) goto L_0x00ed
            goto L_0x013d
        L_0x00ed:
            r9 = 0
        L_0x00ee:
            int r14 = r6.length
            if (r9 >= r14) goto L_0x00fb
            byte r14 = r5[r9]
            byte r15 = r6[r9]
            if (r14 == r15) goto L_0x00f8
            goto L_0x013d
        L_0x00f8:
            int r9 = r9 + 1
            goto L_0x00ee
        L_0x00fb:
            int r9 = r6.length
            int r4 = r4 + r9
            int r6 = r6.length
            byte[] r5 = java.util.Arrays.copyOfRange(r5, r6, r8)
            java.lang.String r6 = "Xmp"
            java.lang.String r8 = r0.c(r6)
            if (r8 != 0) goto L_0x013d
            r8 = r11[r12]
            q0.d r9 = new q0.d
            int r11 = r5.length
            long r14 = (long) r4
            r20 = 1
            r16 = r9
            r17 = r14
            r19 = r5
            r21 = r11
            r16.<init>(r17, r19, r20, r21)
            r8.put(r6, r9)
            r0.f22318s = r13
            goto L_0x013d
        L_0x0123:
            int r14 = r14 + 1
            r6 = -1
            goto L_0x00db
        L_0x0127:
            int r6 = r9.length
            byte[] r5 = java.util.Arrays.copyOfRange(r5, r6, r8)
            int r4 = r24 + r4
            int r6 = r9.length
            int r4 = r4 + r6
            r0.f22314o = r4
            r0.w(r5, r2)
            q0.b r4 = new q0.b
            r4.<init>((byte[]) r5)
            r0.F(r4)
        L_0x013d:
            r4 = r7
            goto L_0x00bf
        L_0x013f:
            if (r8 < 0) goto L_0x0148
            r1.a(r8)
            int r4 = r4 + r8
            r6 = -1
            goto L_0x0023
        L_0x0148:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r10)
            throw r1
        L_0x014e:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r10)
            throw r1
        L_0x0154:
            java.nio.ByteOrder r2 = r0.f22307g
            r1.f22251b = r2
            return
        L_0x0159:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid marker:"
            r2.<init>(r3)
            r3 = r5 & 255(0xff, float:3.57E-43)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0173:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r5)
            r3 = r4 & 255(0xff, float:3.57E-43)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x018b:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r5)
            r3 = r4 & 255(0xff, float:3.57E-43)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.h.g(q0.b, int, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0154, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00b9, code lost:
        if (r6 != null) goto L_0x004a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x012e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x00f6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x00f8 A[SYNTHETIC, Splitter:B:87:0x00f8] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int h(java.io.BufferedInputStream r19) {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            r2 = 5000(0x1388, float:7.006E-42)
            r0.mark(r2)
            byte[] r3 = new byte[r2]
            r0.read(r3)
            r19.reset()
            r0 = 0
            r4 = 0
        L_0x0013:
            byte[] r5 = f22299y
            int r6 = r5.length
            r7 = 4
            if (r4 >= r6) goto L_0x017d
            byte r6 = r3[r4]
            byte r5 = r5[r4]
            if (r6 == r5) goto L_0x0179
            java.lang.String r4 = "FUJIFILMCCD-RAW"
            java.nio.charset.Charset r5 = java.nio.charset.Charset.defaultCharset()
            byte[] r4 = r4.getBytes(r5)
            r5 = 0
        L_0x002a:
            int r6 = r4.length
            if (r5 >= r6) goto L_0x0176
            byte r6 = r3[r5]
            byte r8 = r4[r5]
            if (r6 == r8) goto L_0x0172
            q0.b r6 = new q0.b     // Catch:{ Exception -> 0x00b0, all -> 0x00ad }
            r6.<init>((byte[]) r3)     // Catch:{ Exception -> 0x00b0, all -> 0x00ad }
            int r8 = r6.readInt()     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            long r8 = (long) r8     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            byte[] r10 = new byte[r7]     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            r6.read(r10)     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            byte[] r11 = f22300z     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            boolean r10 = java.util.Arrays.equals(r10, r11)     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            if (r10 != 0) goto L_0x004f
        L_0x004a:
            r6.close()
            goto L_0x00bc
        L_0x004f:
            r10 = 8
            r12 = 1
            int r14 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r14 != 0) goto L_0x0067
            long r8 = r6.readLong()     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            r14 = 16
            int r16 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r16 >= 0) goto L_0x0068
            goto L_0x004a
        L_0x0062:
            r0 = move-exception
            r5 = r6
            goto L_0x00b3
        L_0x0065:
            goto L_0x00b9
        L_0x0067:
            r14 = r10
        L_0x0068:
            long r4 = (long) r2     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            int r2 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x006e
            r8 = r4
        L_0x006e:
            long r8 = r8 - r14
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r2 >= 0) goto L_0x0074
            goto L_0x004a
        L_0x0074:
            byte[] r2 = new byte[r7]     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            r4 = 0
            r10 = 0
            r11 = 0
        L_0x007a:
            r14 = 4
            long r14 = r8 / r14
            int r17 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r17 >= 0) goto L_0x004a
            int r14 = r6.read(r2)     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            if (r14 == r7) goto L_0x0089
            goto L_0x004a
        L_0x0089:
            int r14 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r14 != 0) goto L_0x008e
            goto L_0x00ab
        L_0x008e:
            byte[] r14 = f22266A     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            boolean r14 = java.util.Arrays.equals(r2, r14)     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            if (r14 == 0) goto L_0x0098
            r10 = 1
            goto L_0x00a1
        L_0x0098:
            byte[] r14 = f22267B     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            boolean r14 = java.util.Arrays.equals(r2, r14)     // Catch:{ Exception -> 0x0065, all -> 0x0062 }
            if (r14 == 0) goto L_0x00a1
            r11 = 1
        L_0x00a1:
            if (r10 == 0) goto L_0x00ab
            if (r11 == 0) goto L_0x00ab
            r6.close()
            r0 = 12
            return r0
        L_0x00ab:
            long r4 = r4 + r12
            goto L_0x007a
        L_0x00ad:
            r0 = move-exception
            r5 = 0
            goto L_0x00b3
        L_0x00b0:
            r6 = 0
            goto L_0x00b9
        L_0x00b3:
            if (r5 == 0) goto L_0x00b8
            r5.close()
        L_0x00b8:
            throw r0
        L_0x00b9:
            if (r6 == 0) goto L_0x00bc
            goto L_0x004a
        L_0x00bc:
            q0.b r2 = new q0.b     // Catch:{ Exception -> 0x00e5, all -> 0x00e2 }
            r2.<init>((byte[]) r3)     // Catch:{ Exception -> 0x00e5, all -> 0x00e2 }
            java.nio.ByteOrder r4 = v(r2)     // Catch:{ Exception -> 0x00e0, all -> 0x00dd }
            r1.f22307g = r4     // Catch:{ Exception -> 0x00e0, all -> 0x00dd }
            r2.f22251b = r4     // Catch:{ Exception -> 0x00e0, all -> 0x00dd }
            short r4 = r2.readShort()     // Catch:{ Exception -> 0x00e0, all -> 0x00dd }
            r5 = 20306(0x4f52, float:2.8455E-41)
            if (r4 == r5) goto L_0x00d8
            r5 = 21330(0x5352, float:2.989E-41)
            if (r4 != r5) goto L_0x00d6
            goto L_0x00d8
        L_0x00d6:
            r4 = 0
            goto L_0x00d9
        L_0x00d8:
            r4 = 1
        L_0x00d9:
            r2.close()
            goto L_0x00f4
        L_0x00dd:
            r0 = move-exception
            r5 = r2
            goto L_0x00e8
        L_0x00e0:
            goto L_0x00ee
        L_0x00e2:
            r0 = move-exception
            r5 = 0
            goto L_0x00e8
        L_0x00e5:
            r2 = 0
            goto L_0x00ee
        L_0x00e8:
            if (r5 == 0) goto L_0x00ed
            r5.close()
        L_0x00ed:
            throw r0
        L_0x00ee:
            if (r2 == 0) goto L_0x00f3
            r2.close()
        L_0x00f3:
            r4 = 0
        L_0x00f4:
            if (r4 == 0) goto L_0x00f8
            r0 = 7
            return r0
        L_0x00f8:
            q0.b r2 = new q0.b     // Catch:{ Exception -> 0x011d, all -> 0x011a }
            r2.<init>((byte[]) r3)     // Catch:{ Exception -> 0x011d, all -> 0x011a }
            java.nio.ByteOrder r4 = v(r2)     // Catch:{ Exception -> 0x0117, all -> 0x0114 }
            r1.f22307g = r4     // Catch:{ Exception -> 0x0117, all -> 0x0114 }
            r2.f22251b = r4     // Catch:{ Exception -> 0x0117, all -> 0x0114 }
            short r4 = r2.readShort()     // Catch:{ Exception -> 0x0117, all -> 0x0114 }
            r5 = 85
            if (r4 != r5) goto L_0x010f
            r4 = 1
            goto L_0x0110
        L_0x010f:
            r4 = 0
        L_0x0110:
            r2.close()
            goto L_0x012c
        L_0x0114:
            r0 = move-exception
            r5 = r2
            goto L_0x0120
        L_0x0117:
            r5 = r2
            goto L_0x0126
        L_0x011a:
            r0 = move-exception
            r5 = 0
            goto L_0x0120
        L_0x011d:
            r5 = 0
            goto L_0x0126
        L_0x0120:
            if (r5 == 0) goto L_0x0125
            r5.close()
        L_0x0125:
            throw r0
        L_0x0126:
            if (r5 == 0) goto L_0x012b
            r5.close()
        L_0x012b:
            r4 = 0
        L_0x012c:
            if (r4 == 0) goto L_0x0131
            r0 = 10
            return r0
        L_0x0131:
            r2 = 0
        L_0x0132:
            byte[] r4 = f22270E
            int r5 = r4.length
            if (r2 >= r5) goto L_0x0142
            byte r5 = r3[r2]
            byte r4 = r4[r2]
            if (r5 == r4) goto L_0x013f
            r2 = 0
            goto L_0x0143
        L_0x013f:
            int r2 = r2 + 1
            goto L_0x0132
        L_0x0142:
            r2 = 1
        L_0x0143:
            if (r2 == 0) goto L_0x0148
            r0 = 13
            return r0
        L_0x0148:
            r2 = 0
        L_0x0149:
            byte[] r4 = f22274I
            int r5 = r4.length
            if (r2 >= r5) goto L_0x0159
            byte r5 = r3[r2]
            byte r4 = r4[r2]
            if (r5 == r4) goto L_0x0156
        L_0x0154:
            r4 = 0
            goto L_0x016d
        L_0x0156:
            int r2 = r2 + 1
            goto L_0x0149
        L_0x0159:
            r2 = 0
        L_0x015a:
            byte[] r5 = f22275J
            int r6 = r5.length
            if (r2 >= r6) goto L_0x016c
            int r6 = r4.length
            int r6 = r6 + r2
            int r6 = r6 + r7
            byte r6 = r3[r6]
            byte r5 = r5[r2]
            if (r6 == r5) goto L_0x0169
            goto L_0x0154
        L_0x0169:
            int r2 = r2 + 1
            goto L_0x015a
        L_0x016c:
            r4 = 1
        L_0x016d:
            if (r4 == 0) goto L_0x0171
            r0 = 14
        L_0x0171:
            return r0
        L_0x0172:
            int r5 = r5 + 1
            goto L_0x002a
        L_0x0176:
            r0 = 9
            return r0
        L_0x0179:
            int r4 = r4 + 1
            goto L_0x0013
        L_0x017d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.h.h(java.io.BufferedInputStream):int");
    }

    public final void i(g gVar) {
        int i6;
        int i9;
        l(gVar);
        HashMap[] hashMapArr = this.f22305e;
        d dVar = (d) hashMapArr[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.f22259d);
            gVar2.f22251b = this.f22307g;
            byte[] bArr = f22268C;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.b(0);
            byte[] bArr3 = f22269D;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.b(8);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.b(12);
            }
            x(gVar2, 6);
            d dVar2 = (d) hashMapArr[7].get("PreviewImageStart");
            d dVar3 = (d) hashMapArr[7].get("PreviewImageLength");
            if (!(dVar2 == null || dVar3 == null)) {
                hashMapArr[5].put("JPEGInterchangeFormat", dVar2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = (d) hashMapArr[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.j(this.f22307g);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i10 = iArr[2];
                int i11 = iArr[0];
                if (i10 > i11 && (i6 = iArr[3]) > (i9 = iArr[1])) {
                    int i12 = (i10 - i11) + 1;
                    int i13 = (i6 - i9) + 1;
                    if (i12 < i13) {
                        int i14 = i12 + i13;
                        i13 = i14 - i13;
                        i12 = i14 - i13;
                    }
                    d e9 = d.e(i12, this.f22307g);
                    d e10 = d.e(i13, this.f22307g);
                    hashMapArr[0].put("ImageWidth", e9);
                    hashMapArr[0].put("ImageLength", e10);
                }
            }
        }
    }

    public final void j(b bVar) {
        if (f22295t) {
            Objects.toString(bVar);
        }
        bVar.f22251b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f22270E;
        bVar.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int readInt = bVar.readInt();
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) == 4) {
                    int i6 = length + 8;
                    if (i6 == 16) {
                        if (!Arrays.equals(bArr2, f22272G)) {
                            throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                        }
                    }
                    if (!Arrays.equals(bArr2, f22273H)) {
                        if (Arrays.equals(bArr2, f22271F)) {
                            byte[] bArr3 = new byte[readInt];
                            if (bVar.read(bArr3) == readInt) {
                                int readInt2 = bVar.readInt();
                                CRC32 crc32 = new CRC32();
                                crc32.update(bArr2);
                                crc32.update(bArr3);
                                if (((int) crc32.getValue()) == readInt2) {
                                    this.f22314o = i6;
                                    w(bArr3, 0);
                                    I();
                                    F(new b(bArr3));
                                    return;
                                }
                                throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                            }
                            throw new IOException("Failed to read given length for given PNG chunk type: " + C1807a.c(bArr2));
                        }
                        int i9 = readInt + 4;
                        bVar.a(i9);
                        length = i6 + i9;
                    } else {
                        return;
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void k(b bVar) {
        if (f22295t) {
            Objects.toString(bVar);
        }
        bVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i6 = ByteBuffer.wrap(bArr).getInt();
        int i9 = ByteBuffer.wrap(bArr2).getInt();
        int i10 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i9];
        bVar.a(i6 - bVar.f22252c);
        bVar.read(bArr4);
        g(new b(bArr4), i6, 5);
        bVar.a(i10 - bVar.f22252c);
        bVar.f22251b = ByteOrder.BIG_ENDIAN;
        int readInt = bVar.readInt();
        for (int i11 = 0; i11 < readInt; i11++) {
            int readUnsignedShort = bVar.readUnsignedShort();
            int readUnsignedShort2 = bVar.readUnsignedShort();
            if (readUnsignedShort == f22285U.f22260a) {
                short readShort = bVar.readShort();
                short readShort2 = bVar.readShort();
                d e9 = d.e(readShort, this.f22307g);
                d e10 = d.e(readShort2, this.f22307g);
                HashMap[] hashMapArr = this.f22305e;
                hashMapArr[0].put("ImageLength", e9);
                hashMapArr[0].put("ImageWidth", e10);
                return;
            }
            bVar.a(readUnsignedShort2);
        }
    }

    public final void l(g gVar) {
        t(gVar);
        x(gVar, 0);
        H(gVar, 0);
        H(gVar, 5);
        H(gVar, 4);
        I();
        if (this.f22304d == 8) {
            HashMap[] hashMapArr = this.f22305e;
            d dVar = (d) hashMapArr[1].get("MakerNote");
            if (dVar != null) {
                g gVar2 = new g(dVar.f22259d);
                gVar2.f22251b = this.f22307g;
                gVar2.a(6);
                x(gVar2, 9);
                d dVar2 = (d) hashMapArr[9].get("ColorSpace");
                if (dVar2 != null) {
                    hashMapArr[1].put("ColorSpace", dVar2);
                }
            }
        }
    }

    public final void m(g gVar) {
        if (f22295t) {
            Objects.toString(gVar);
        }
        l(gVar);
        HashMap[] hashMapArr = this.f22305e;
        d dVar = (d) hashMapArr[0].get("JpgFromRaw");
        if (dVar != null) {
            g(new b(dVar.f22259d), (int) dVar.f22258c, 5);
        }
        d dVar2 = (d) hashMapArr[0].get("ISO");
        d dVar3 = (d) hashMapArr[1].get("PhotographicSensitivity");
        if (dVar2 != null && dVar3 == null) {
            hashMapArr[1].put("PhotographicSensitivity", dVar2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x006a A[SYNTHETIC, Splitter:B:36:0x006a] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x008e A[Catch:{ Exception -> 0x0086, all -> 0x0081 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00a1 A[SYNTHETIC, Splitter:B:61:0x00a1] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00aa A[SYNTHETIC, Splitter:B:67:0x00aa] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] n() {
        /*
            r10 = this;
            boolean r0 = r10.f22308h
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            byte[] r0 = r10.f22312m
            if (r0 == 0) goto L_0x000b
            return r0
        L_0x000b:
            android.content.res.AssetManager$AssetInputStream r0 = r10.f22303c     // Catch:{ Exception -> 0x003a, all -> 0x0035 }
            if (r0 == 0) goto L_0x0029
            boolean r2 = r0.markSupported()     // Catch:{ Exception -> 0x0021, all -> 0x001a }
            if (r2 == 0) goto L_0x0025
            r0.reset()     // Catch:{ Exception -> 0x0021, all -> 0x001a }
        L_0x0018:
            r2 = r1
            goto L_0x0054
        L_0x001a:
            r2 = move-exception
            r9 = r1
            r1 = r0
            r0 = r2
            r2 = r9
            goto L_0x009c
        L_0x0021:
            r2 = r1
            goto L_0x00a5
        L_0x0025:
            w.C1807a.e(r0)
            return r1
        L_0x0029:
            java.lang.String r0 = r10.f22301a     // Catch:{ Exception -> 0x003a, all -> 0x0035 }
            if (r0 == 0) goto L_0x003f
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch:{ Exception -> 0x003a, all -> 0x0035 }
            java.lang.String r2 = r10.f22301a     // Catch:{ Exception -> 0x003a, all -> 0x0035 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x003a, all -> 0x0035 }
            goto L_0x0018
        L_0x0035:
            r2 = move-exception
            r0 = r2
            r2 = r1
            goto L_0x009c
        L_0x003a:
            r0 = r1
            r2 = r0
            goto L_0x00a5
        L_0x003f:
            java.io.FileDescriptor r0 = r10.f22302b     // Catch:{ Exception -> 0x003a, all -> 0x0035 }
            java.io.FileDescriptor r0 = q0.i.b(r0)     // Catch:{ Exception -> 0x003a, all -> 0x0035 }
            int r2 = android.system.OsConstants.SEEK_SET     // Catch:{ Exception -> 0x0098, all -> 0x0094 }
            r3 = 0
            q0.i.c(r0, r3, r2)     // Catch:{ Exception -> 0x0098, all -> 0x0094 }
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0098, all -> 0x0094 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0098, all -> 0x0094 }
            r9 = r2
            r2 = r0
            r0 = r9
        L_0x0054:
            int r3 = r10.f22310k     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            int r4 = r10.f22314o     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            int r3 = r3 + r4
            long r3 = (long) r3     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            long r3 = r0.skip(r3)     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            int r5 = r10.f22310k     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            int r6 = r10.f22314o     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            int r5 = r5 + r6
            long r5 = (long) r5
            java.lang.String r7 = "Corrupted image"
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 != 0) goto L_0x008e
            int r3 = r10.f22311l     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            byte[] r3 = new byte[r3]     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            int r4 = r0.read(r3)     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            int r5 = r10.f22311l     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            if (r4 != r5) goto L_0x0088
            r10.f22312m = r3     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            w.C1807a.e(r0)
            if (r2 == 0) goto L_0x0080
            q0.i.a(r2)     // Catch:{ Exception -> 0x0080 }
        L_0x0080:
            return r3
        L_0x0081:
            r1 = move-exception
            r9 = r1
            r1 = r0
        L_0x0084:
            r0 = r9
            goto L_0x009c
        L_0x0086:
            goto L_0x00a5
        L_0x0088:
            java.io.IOException r3 = new java.io.IOException     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            r3.<init>(r7)     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            throw r3     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
        L_0x008e:
            java.io.IOException r3 = new java.io.IOException     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            r3.<init>(r7)     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
            throw r3     // Catch:{ Exception -> 0x0086, all -> 0x0081 }
        L_0x0094:
            r2 = move-exception
            r9 = r2
            r2 = r0
            goto L_0x0084
        L_0x0098:
            r2 = r0
            r0 = r1
            goto L_0x00a5
        L_0x009c:
            w.C1807a.e(r1)
            if (r2 == 0) goto L_0x00a4
            q0.i.a(r2)     // Catch:{ Exception -> 0x00a4 }
        L_0x00a4:
            throw r0
        L_0x00a5:
            w.C1807a.e(r0)
            if (r2 == 0) goto L_0x00ad
            q0.i.a(r2)     // Catch:{ Exception -> 0x00ad }
        L_0x00ad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.h.n():byte[]");
    }

    public final void o(b bVar) {
        if (f22295t) {
            Objects.toString(bVar);
        }
        bVar.f22251b = ByteOrder.LITTLE_ENDIAN;
        bVar.a(f22274I.length);
        int readInt = bVar.readInt() + 8;
        byte[] bArr = f22275J;
        bVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) == 4) {
                    int readInt2 = bVar.readInt();
                    int i6 = length + 8;
                    if (Arrays.equals(f22276K, bArr2)) {
                        byte[] bArr3 = new byte[readInt2];
                        if (bVar.read(bArr3) == readInt2) {
                            this.f22314o = i6;
                            w(bArr3, 0);
                            F(new b(bArr3));
                            return;
                        }
                        throw new IOException("Failed to read given length for given PNG chunk type: " + C1807a.c(bArr2));
                    }
                    if (readInt2 % 2 == 1) {
                        readInt2++;
                    }
                    length = i6 + readInt2;
                    if (length != readInt) {
                        if (length <= readInt) {
                            bVar.a(readInt2);
                        } else {
                            throw new IOException("Encountered WebP file with invalid chunk size");
                        }
                    } else {
                        return;
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void q(b bVar, HashMap hashMap) {
        d dVar = (d) hashMap.get("JPEGInterchangeFormat");
        d dVar2 = (d) hashMap.get("JPEGInterchangeFormatLength");
        if (dVar != null && dVar2 != null) {
            int h5 = dVar.h(this.f22307g);
            int h9 = dVar2.h(this.f22307g);
            if (this.f22304d == 7) {
                h5 += this.f22315p;
            }
            if (h5 > 0 && h9 > 0) {
                this.f22308h = true;
                if (this.f22301a == null && this.f22303c == null && this.f22302b == null) {
                    byte[] bArr = new byte[h9];
                    bVar.skip((long) h5);
                    bVar.read(bArr);
                    this.f22312m = bArr;
                }
                this.f22310k = h5;
                this.f22311l = h9;
            }
        }
    }

    public final boolean r(HashMap hashMap) {
        d dVar = (d) hashMap.get("ImageLength");
        d dVar2 = (d) hashMap.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        int h5 = dVar.h(this.f22307g);
        int h9 = dVar2.h(this.f22307g);
        if (h5 > 512 || h9 > 512) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s(java.io.InputStream r8) {
        /*
            r7 = this;
            boolean r0 = f22295t
            r1 = 0
            r2 = 0
        L_0x0004:
            q0.e[][] r3 = f22286V     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            int r3 = r3.length     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            if (r2 >= r3) goto L_0x001b
            java.util.HashMap[] r3 = r7.f22305e     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            r4.<init>()     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            r3[r2] = r4     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            int r2 = r2 + 1
            goto L_0x0004
        L_0x0015:
            r8 = move-exception
            goto L_0x008a
        L_0x0018:
            goto L_0x0093
        L_0x001b:
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            r3 = 5000(0x1388, float:7.006E-42)
            r2.<init>(r8, r3)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            int r8 = r7.h(r2)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            r7.f22304d = r8     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            r3 = 14
            r4 = 13
            r5 = 9
            r6 = 4
            if (r8 == r6) goto L_0x0063
            if (r8 == r5) goto L_0x0063
            if (r8 == r4) goto L_0x0063
            if (r8 != r3) goto L_0x0038
            goto L_0x0063
        L_0x0038:
            q0.g r8 = new q0.g     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            r8.<init>((java.io.InputStream) r2)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            int r1 = r7.f22304d     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            r2 = 12
            if (r1 != r2) goto L_0x0047
            r7.f(r8)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            goto L_0x0059
        L_0x0047:
            r2 = 7
            if (r1 != r2) goto L_0x004e
            r7.i(r8)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            goto L_0x0059
        L_0x004e:
            r2 = 10
            if (r1 != r2) goto L_0x0056
            r7.m(r8)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            goto L_0x0059
        L_0x0056:
            r7.l(r8)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
        L_0x0059:
            int r1 = r7.f22314o     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            long r1 = (long) r1     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            r8.b(r1)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            r7.F(r8)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            goto L_0x0081
        L_0x0063:
            q0.b r8 = new q0.b     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            r8.<init>((java.io.InputStream) r2)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            int r2 = r7.f22304d     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            if (r2 != r6) goto L_0x0070
            r7.g(r8, r1, r1)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            goto L_0x0081
        L_0x0070:
            if (r2 != r4) goto L_0x0076
            r7.j(r8)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            goto L_0x0081
        L_0x0076:
            if (r2 != r5) goto L_0x007c
            r7.k(r8)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
            goto L_0x0081
        L_0x007c:
            if (r2 != r3) goto L_0x0081
            r7.o(r8)     // Catch:{ IOException | UnsupportedOperationException -> 0x0018, all -> 0x0015 }
        L_0x0081:
            r7.a()
            if (r0 == 0) goto L_0x0099
        L_0x0086:
            r7.u()
            goto L_0x0099
        L_0x008a:
            r7.a()
            if (r0 == 0) goto L_0x0092
            r7.u()
        L_0x0092:
            throw r8
        L_0x0093:
            r7.a()
            if (r0 == 0) goto L_0x0099
            goto L_0x0086
        L_0x0099:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.h.s(java.io.InputStream):void");
    }

    public final void t(g gVar) {
        ByteOrder v9 = v(gVar);
        this.f22307g = v9;
        gVar.f22251b = v9;
        int readUnsignedShort = gVar.readUnsignedShort();
        int i6 = this.f22304d;
        if (i6 == 7 || i6 == 10 || readUnsignedShort == 42) {
            int readInt = gVar.readInt();
            if (readInt >= 8) {
                int i9 = readInt - 8;
                if (i9 > 0) {
                    gVar.a(i9);
                    return;
                }
                return;
            }
            throw new IOException(j.e(readInt, "Invalid first Ifd offset: "));
        }
        throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
    }

    public final void u() {
        int i6 = 0;
        while (true) {
            HashMap[] hashMapArr = this.f22305e;
            if (i6 < hashMapArr.length) {
                hashMapArr[i6].size();
                for (Map.Entry entry : hashMapArr[i6].entrySet()) {
                    d dVar = (d) entry.getValue();
                    String str = (String) entry.getKey();
                    dVar.toString();
                    dVar.i(this.f22307g);
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final void w(byte[] bArr, int i6) {
        g gVar = new g(bArr);
        t(gVar);
        x(gVar, i6);
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0196  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01b3  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01cd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x(q0.g r29, int r30) {
        /*
            r28 = this;
            r0 = r28
            r1 = r29
            r2 = r30
            r5 = 5
            int r9 = r1.f22252c
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.util.HashSet r10 = r0.f22306f
            r10.add(r9)
            short r9 = r29.readShort()
            if (r9 > 0) goto L_0x0019
            return
        L_0x0019:
            r11 = 0
        L_0x001a:
            java.util.HashMap[] r12 = r0.f22305e
            boolean r13 = f22295t
            if (r11 >= r9) goto L_0x025b
            int r16 = r29.readUnsignedShort()
            int r14 = r29.readUnsignedShort()
            int r15 = r29.readInt()
            int r6 = r1.f22252c
            long r3 = (long) r6
            r17 = 4
            long r3 = r3 + r17
            java.util.HashMap[] r6 = f22288X
            r6 = r6[r2]
            java.lang.Integer r8 = java.lang.Integer.valueOf(r16)
            java.lang.Object r6 = r6.get(r8)
            q0.e r6 = (q0.e) r6
            if (r13 == 0) goto L_0x0073
            java.lang.Integer r8 = java.lang.Integer.valueOf(r30)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r16)
            if (r6 == 0) goto L_0x0050
            java.lang.String r7 = r6.f22261b
            goto L_0x0051
        L_0x0050:
            r7 = 0
        L_0x0051:
            java.lang.Integer r20 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r21 = java.lang.Integer.valueOf(r15)
            r23 = r9
            java.lang.Object[] r9 = new java.lang.Object[r5]
            r22 = 0
            r9[r22] = r8
            r8 = 1
            r9[r8] = r19
            r8 = 2
            r9[r8] = r7
            r7 = 3
            r9[r7] = r20
            r7 = 4
            r9[r7] = r21
            java.lang.String r7 = "ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d"
            java.lang.String.format(r7, r9)
            goto L_0x0075
        L_0x0073:
            r23 = r9
        L_0x0075:
            r9 = 7
            if (r6 != 0) goto L_0x007c
        L_0x0078:
            r24 = r10
            goto L_0x00d8
        L_0x007c:
            if (r14 <= 0) goto L_0x0078
            int[] r5 = f22283S
            int r8 = r5.length
            if (r14 < r8) goto L_0x0084
            goto L_0x0078
        L_0x0084:
            int r8 = r6.f22262c
            if (r8 == r9) goto L_0x009e
            if (r14 != r9) goto L_0x008b
            goto L_0x009e
        L_0x008b:
            if (r8 == r14) goto L_0x009e
            int r9 = r6.f22263d
            if (r9 != r14) goto L_0x0092
            goto L_0x009e
        L_0x0092:
            r7 = 4
            if (r8 == r7) goto L_0x0097
            if (r9 != r7) goto L_0x0099
        L_0x0097:
            r7 = 3
            goto L_0x009c
        L_0x0099:
            r7 = 9
            goto L_0x00a0
        L_0x009c:
            if (r14 != r7) goto L_0x0099
        L_0x009e:
            r7 = 7
            goto L_0x00bb
        L_0x00a0:
            if (r8 == r7) goto L_0x00a4
            if (r9 != r7) goto L_0x00a9
        L_0x00a4:
            r7 = 8
            if (r14 != r7) goto L_0x00a9
            goto L_0x009e
        L_0x00a9:
            r7 = 12
            if (r8 == r7) goto L_0x00af
            if (r9 != r7) goto L_0x00b4
        L_0x00af:
            r7 = 11
            if (r14 != r7) goto L_0x00b4
            goto L_0x009e
        L_0x00b4:
            if (r13 == 0) goto L_0x0078
            java.lang.String[] r5 = f22282R
            r5 = r5[r14]
            goto L_0x0078
        L_0x00bb:
            if (r14 != r7) goto L_0x00be
            r14 = r8
        L_0x00be:
            long r7 = (long) r15
            r5 = r5[r14]
            r24 = r10
            long r9 = (long) r5
            long r7 = r7 * r9
            r9 = 0
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 < 0) goto L_0x00d6
            r9 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 <= 0) goto L_0x00d4
            goto L_0x00d6
        L_0x00d4:
            r5 = 1
            goto L_0x00db
        L_0x00d6:
            r5 = 0
            goto L_0x00db
        L_0x00d8:
            r5 = 0
            r7 = 0
        L_0x00db:
            if (r5 != 0) goto L_0x00e6
            r1.b(r3)
            r25 = r11
        L_0x00e2:
            r2 = 1
            r6 = 3
            goto L_0x024f
        L_0x00e6:
            java.lang.String r5 = "Compression"
            int r9 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            if (r9 <= 0) goto L_0x014f
            int r9 = r29.readInt()
            int r10 = r0.f22304d
            r25 = r11
            r11 = 7
            if (r10 != r11) goto L_0x0103
            java.lang.String r10 = r6.f22261b
            java.lang.String r11 = "MakerNote"
            boolean r10 = r11.equals(r10)
            if (r10 == 0) goto L_0x0108
            r0.f22315p = r9
        L_0x0103:
            r26 = r3
            r17 = r7
            goto L_0x014a
        L_0x0108:
            r10 = 6
            if (r2 != r10) goto L_0x0103
            java.lang.String r11 = r6.f22261b
            java.lang.String r10 = "ThumbnailImage"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x0103
            r0.f22316q = r9
            r0.f22317r = r15
            java.nio.ByteOrder r10 = r0.f22307g
            r11 = 6
            q0.d r10 = q0.d.e(r11, r10)
            int r11 = r0.f22316q
            r17 = r7
            long r7 = (long) r11
            java.nio.ByteOrder r11 = r0.f22307g
            q0.d r7 = q0.d.b(r7, r11)
            int r8 = r0.f22317r
            r26 = r3
            long r2 = (long) r8
            java.nio.ByteOrder r4 = r0.f22307g
            q0.d r2 = q0.d.b(r2, r4)
            r3 = 4
            r4 = r12[r3]
            r4.put(r5, r10)
            r4 = r12[r3]
            java.lang.String r8 = "JPEGInterchangeFormat"
            r4.put(r8, r7)
            r4 = r12[r3]
            java.lang.String r3 = "JPEGInterchangeFormatLength"
            r4.put(r3, r2)
        L_0x014a:
            long r2 = (long) r9
            r1.b(r2)
            goto L_0x0155
        L_0x014f:
            r26 = r3
            r17 = r7
            r25 = r11
        L_0x0155:
            java.util.HashMap r2 = f22291a0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r16)
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L_0x01d7
            r3 = 3
            if (r14 == r3) goto L_0x018f
            r3 = 4
            if (r14 == r3) goto L_0x0183
            r3 = 8
            if (r14 == r3) goto L_0x017e
            r3 = 9
            if (r14 == r3) goto L_0x0178
            r3 = 13
            if (r14 == r3) goto L_0x0178
            r3 = -1
            goto L_0x0194
        L_0x0178:
            int r3 = r29.readInt()
        L_0x017c:
            long r3 = (long) r3
            goto L_0x0194
        L_0x017e:
            short r3 = r29.readShort()
            goto L_0x017c
        L_0x0183:
            int r3 = r29.readInt()
            long r3 = (long) r3
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r7
            goto L_0x0194
        L_0x018f:
            int r3 = r29.readUnsignedShort()
            goto L_0x017c
        L_0x0194:
            if (r13 == 0) goto L_0x01ad
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            java.lang.String r6 = r6.f22261b
            r7 = 2
            java.lang.Object[] r8 = new java.lang.Object[r7]
            r9 = 0
            r8[r9] = r5
            r5 = 1
            r8[r5] = r6
            java.lang.String r5 = "Offset: %d, tagName: %s"
            java.lang.String.format(r5, r8)
        L_0x01aa:
            r5 = 0
            goto L_0x01af
        L_0x01ad:
            r7 = 2
            goto L_0x01aa
        L_0x01af:
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 <= 0) goto L_0x01cd
            int r5 = (int) r3
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r8 = r24
            boolean r5 = r8.contains(r5)
            if (r5 != 0) goto L_0x01ca
            r1.b(r3)
            int r2 = r2.intValue()
            r0.x(r1, r2)
        L_0x01ca:
            r3 = r26
            goto L_0x01d0
        L_0x01cd:
            r8 = r24
            goto L_0x01ca
        L_0x01d0:
            r1.b(r3)
            r24 = r8
            goto L_0x00e2
        L_0x01d7:
            r8 = r24
            r3 = r26
            r7 = 2
            int r2 = r1.f22252c
            int r9 = r0.f22314o
            int r2 = r2 + r9
            r9 = r17
            int r10 = (int) r9
            byte[] r9 = new byte[r10]
            r1.readFully(r9)
            q0.d r10 = new q0.d
            r24 = r8
            long r7 = (long) r2
            r17 = r10
            r18 = r7
            r20 = r9
            r21 = r14
            r22 = r15
            r17.<init>(r18, r20, r21, r22)
            r2 = r12[r30]
            java.lang.String r7 = r6.f22261b
            r2.put(r7, r10)
            java.lang.String r2 = r6.f22261b
            java.lang.String r6 = "DNGVersion"
            boolean r6 = r6.equals(r2)
            if (r6 == 0) goto L_0x0210
            r6 = 3
            r0.f22304d = r6
            goto L_0x0211
        L_0x0210:
            r6 = 3
        L_0x0211:
            java.lang.String r7 = "Make"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L_0x0221
            java.lang.String r7 = "Model"
            boolean r7 = r7.equals(r2)
            if (r7 == 0) goto L_0x022f
        L_0x0221:
            java.nio.ByteOrder r7 = r0.f22307g
            java.lang.String r7 = r10.i(r7)
            java.lang.String r8 = "PENTAX"
            boolean r7 = r7.contains(r8)
            if (r7 != 0) goto L_0x0240
        L_0x022f:
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L_0x0244
            java.nio.ByteOrder r2 = r0.f22307g
            int r2 = r10.h(r2)
            r5 = 65535(0xffff, float:9.1834E-41)
            if (r2 != r5) goto L_0x0244
        L_0x0240:
            r2 = 8
            r0.f22304d = r2
        L_0x0244:
            int r2 = r1.f22252c
            long r7 = (long) r2
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x024e
            r1.b(r3)
        L_0x024e:
            r2 = 1
        L_0x024f:
            int r11 = r25 + 1
            short r11 = (short) r11
            r2 = r30
            r9 = r23
            r10 = r24
            r5 = 5
            goto L_0x001a
        L_0x025b:
            r24 = r10
            r2 = 1
            int r3 = r29.readInt()
            if (r13 == 0) goto L_0x0272
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r5 = 0
            r2[r5] = r4
            java.lang.String r4 = "nextIfdOffset: %d"
            java.lang.String.format(r4, r2)
        L_0x0272:
            long r4 = (long) r3
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 <= 0) goto L_0x02a1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r3 = r24
            boolean r2 = r3.contains(r2)
            if (r2 != 0) goto L_0x02a1
            r1.b(r4)
            r2 = 4
            r3 = r12[r2]
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0295
            r0.x(r1, r2)
            goto L_0x02a1
        L_0x0295:
            r2 = 5
            r3 = r12[r2]
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x02a1
            r0.x(r1, r2)
        L_0x02a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.h.x(q0.g, int):void");
    }

    public final void y(String str) {
        for (int i6 = 0; i6 < f22286V.length; i6++) {
            this.f22305e[i6].remove(str);
        }
    }

    public final void z(int i6, String str, String str2) {
        HashMap[] hashMapArr = this.f22305e;
        if (!hashMapArr[i6].isEmpty() && hashMapArr[i6].get(str) != null) {
            HashMap hashMap = hashMapArr[i6];
            hashMap.put(str2, hashMap.get(str));
            hashMapArr[i6].remove(str);
        }
    }

    public h(InputStream inputStream) {
        e[][] eVarArr = f22286V;
        this.f22305e = new HashMap[eVarArr.length];
        this.f22306f = new HashSet(eVarArr.length);
        this.f22307g = ByteOrder.BIG_ENDIAN;
        this.f22301a = null;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f22303c = (AssetManager.AssetInputStream) inputStream;
            this.f22302b = null;
        } else {
            if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                try {
                    i.c(fileInputStream.getFD(), 0, OsConstants.SEEK_CUR);
                    this.f22303c = null;
                    this.f22302b = fileInputStream.getFD();
                } catch (Exception unused) {
                }
            }
            this.f22303c = null;
            this.f22302b = null;
        }
        s(inputStream);
    }
}
