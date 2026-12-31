import java.security.*;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Guarda palavras-passe como "sal:hash" (nunca em texto simples). */
public class Seguranca {
    public static String cifrar(String senha) {
        byte[] sal = new byte[16];
        new SecureRandom().nextBytes(sal);
        return Base64.getEncoder().encodeToString(sal) + ":" + Base64.getEncoder().encodeToString(hash(senha, sal));
    }

    public static boolean verificar(String senha, String guardado) {
        String[] p = guardado.split(":");
        byte[] sal = Base64.getDecoder().decode(p[0]);
        return MessageDigest.isEqual(hash(senha, sal), Base64.getDecoder().decode(p[1]));
    }

    private static byte[] hash(String senha, byte[] sal) {
        try {
            var spec = new PBEKeySpec(senha.toCharArray(), sal, 120_000, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
