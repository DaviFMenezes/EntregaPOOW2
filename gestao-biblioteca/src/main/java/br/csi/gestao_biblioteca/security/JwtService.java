package br.csi.gestao_biblioteca.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
public class JwtService {
    private final SecretKey chave;
    private final long duracaoSegundos;

    public JwtService(@Value("${app.jwt.secret}") String segredoBase64,
                      @Value("${app.jwt.expiration-seconds:7200}") long duracaoSegundos) {
        this.chave = Keys.hmacShaKeyFor(Decoders.BASE64.decode(segredoBase64));
        this.duracaoSegundos = duracaoSegundos;
    }

    public long getDuracaoSegundos() { return duracaoSegundos; }

    public String gerarToken(String login) {
        Instant agora = Instant.now();
        return Jwts.builder().subject(login).issuedAt(Date.from(agora))
                .expiration(Date.from(agora.plus(duracaoSegundos, ChronoUnit.SECONDS)))
                .signWith(chave).compact();
    }

    public String extrairLogin(String token) { return claims(token).getSubject(); }
    public boolean validar(String token, String login) {
        Claims claims = claims(token);
        return login.equals(claims.getSubject()) && claims.getExpiration().after(new Date());
    }
    private Claims claims(String token) {
        return Jwts.parser().verifyWith(chave).build().parseSignedClaims(token).getPayload();
    }
}
