package backend;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.nio.CharBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

final class Credencial {
    private static final SecureRandom ALEATORIO = new SecureRandom();
    private static final int BYTES_SAL = 16;
    private static final int BYTES_RESUMO = 32;
    private static final int ITERACOES = 600_000;

    private final byte[] sal;
    private final byte[] resumo;

    private Credencial(byte[] sal, byte[] resumo) {
        this.sal = sal;
        this.resumo = resumo;
    }

    static Credencial criar(char[] palavraPasse) {
        if (palavraPasse == null || CharBuffer.wrap(palavraPasse).chars().allMatch(Character::isWhitespace)) {
            throw new IllegalArgumentException("Introduza uma palavra-passe.");
        }
        byte[] sal = new byte[BYTES_SAL];
        ALEATORIO.nextBytes(sal);
        return new Credencial(sal, derivar(palavraPasse, sal));
    }

    boolean aceita(char[] tentativa) {
        return tentativa != null && MessageDigest.isEqual(resumo, derivar(tentativa, sal));
    }

    private static byte[] derivar(char[] palavraPasse, byte[] sal) {
        PBEKeySpec parametros = new PBEKeySpec(palavraPasse, sal, ITERACOES, BYTES_RESUMO * 8);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(parametros).getEncoded();
        } catch (GeneralSecurityException erro) {
            throw new IllegalStateException("Não foi possível processar a palavra-passe.", erro);
        } finally {
            parametros.clearPassword();
        }
    }

    void escrever(DataOutput destino) throws IOException {
        destino.write(sal);
        destino.write(resumo);
    }

    static Credencial ler(DataInput origem) throws IOException {
        byte[] sal = new byte[BYTES_SAL];
        byte[] resumo = new byte[BYTES_RESUMO];
        origem.readFully(sal);
        origem.readFully(resumo);
        return new Credencial(sal, resumo);
    }
}
