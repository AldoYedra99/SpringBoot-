package Oxxo.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;
import java.util.function.Function;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private SecretKey getSignigKey(){
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generarToken(UserDetails usuario){
        Date fechaActaul = new Date();
        Date fechaExpiracion = new Date(
                fechaActaul.getTime() + expiration);

        List<String> roles = usuario.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return Jwts.builder()
                .subject(usuario.getUsername())
                .claim("roles", roles)
                .issuedAt(fechaActaul)
                .expiration(fechaExpiracion)
                .signWith(getSignigKey())
                .compact();
    }

    public String extraerEmail(String token){
        return extraerClaim(token,Claims::getSubject);
    }

    public <T> T extraerClaim(
            String token,
            Function<Claims, T> resolver){

        Claims claims = Jwts.parser()
                .verifyWith(getSignigKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return resolver.apply(claims);
    }

    public boolean esTokenValido(
            String token,
            UserDetails usuario){

        final String email = extraerEmail(token);

        return email.equals(usuario.getUsername())
                && !tokenExpirado(token);
    }

    private boolean tokenExpirado(String token){
        Date expiracion = extraerClaim(
                token,
                Claims::getExpiration);

        return expiracion.before(new Date());
    }
}
