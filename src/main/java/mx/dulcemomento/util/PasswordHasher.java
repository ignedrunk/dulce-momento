package mx.dulcemomento.util;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Cifrado de contraseñas con PBKDF2 (resumen con sal), incluido en el JDK.
 * Formato guardado: pbkdf2$iteraciones$sal$hash (Base64). Nunca se guarda la contraseña en texto plano (RS-01).
 */
public final class PasswordHasher {
    private static final int ITERACIONES = 120_000;
    private static final int LONGITUD_BITS = 256;
    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";

    private PasswordHasher() { }

    public static String hash(char[] contrasena) {
        byte[] sal = new byte[16];
        new SecureRandom().nextBytes(sal);
        byte[] h = derivar(contrasena, sal, ITERACIONES);
        return "pbkdf2$" + ITERACIONES + "$" + Base64.getEncoder().encodeToString(sal)
                + "$" + Base64.getEncoder().encodeToString(h);
    }

    public static boolean verificar(char[] contrasena, String guardado) {
        if (contrasena == null || guardado == null) return false;
        String[] p = guardado.split("\\$");
        if (p.length != 4 || !"pbkdf2".equals(p[0])) return false;
        try {
            int iter = Integer.parseInt(p[1]);
            byte[] sal = Base64.getDecoder().decode(p[2]);
            byte[] esperado = Base64.getDecoder().decode(p[3]);
            byte[] calculado = derivar(contrasena, sal, iter);
            return MessageDigest.isEqual(esperado, calculado); // comparación en tiempo constante
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private static byte[] derivar(char[] contrasena, byte[] sal, int iteraciones) {
        try {
            PBEKeySpec spec = new PBEKeySpec(contrasena, sal, iteraciones, LONGITUD_BITS);
            return SecretKeyFactory.getInstance(ALGORITMO).generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("No se pudo derivar la contraseña", e);
        }
    }
}
