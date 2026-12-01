import com.android.apksig.ApkVerifier;
import java.io.File;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.Arrays;

/** Compare release certificates after independently verifying both APKs on each supported API. */
public final class VerifyApk {
    private static String hash(byte[] bytes) throws Exception {
        StringBuilder s = new StringBuilder();
        for (byte b : MessageDigest.getInstance("SHA-256").digest(bytes)) s.append(String.format("%02x", b & 255));
        return s.toString();
    }
    public static void main(String[] args) throws Exception {
        if (args.length != 2) throw new IllegalArgumentException("old.apk new.apk");
        byte[] previous = null;
        for (String path : args) {
            File apk = new File(path);
            System.out.println("APK=" + apk.getName() + " SHA256=" + hash(Files.readAllBytes(apk.toPath())));
            for (int sdk : new int[]{36, 37}) {
                ApkVerifier.Result result = new ApkVerifier.Builder(apk)
                    .setMinCheckedPlatformVersion(sdk).setMaxCheckedPlatformVersion(sdk).build().verify();
                if (!result.isVerified() || result.getSignerCertificates().size() != 1)
                    throw new IllegalStateException("API " + sdk + ": " + result.getErrors());
                X509Certificate certificate = result.getSignerCertificates().get(0);
                byte[] encoded = certificate.getEncoded();
                System.out.println("API=" + sdk + " VERIFIED=true v2=" + result.isVerifiedUsingV2Scheme()
                    + " v3=" + result.isVerifiedUsingV3Scheme() + " CERT_SHA256=" + hash(encoded));
                if (previous != null && !Arrays.equals(previous, encoded))
                    throw new IllegalStateException("Certificate mismatch; NOT an in-place upgrade");
                previous = encoded;
            }
        }
        System.out.println("SAME_SIGNING_CERTIFICATE=PASS");
    }
}
