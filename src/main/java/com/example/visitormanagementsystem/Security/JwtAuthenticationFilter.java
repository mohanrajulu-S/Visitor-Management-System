package com.example.visitormanagementsystem.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.security.Key;
import java.util.List;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter
{
    private final JwtUtil jwtUtil;

    public JwtAuthenticationFilter(JwtUtil jwtUtil)
        {
        this.jwtUtil = jwtUtil;
        }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException
    {

        String path = request.getServletPath();

        if (path.startsWith("/api/v1/auth")
                || path.startsWith("/api/v1/users/register")) {
            filterChain.doFilter(request, response);
            return;
        }

        //Read Authorization header
        String Header = request.getHeader("Authorization");

        //Check Bearer token
        if (Header != null && Header.startsWith("Bearer "))
        {
            String token = Header.substring(7);


            try {

                String username = jwtUtil.extractUsername(token);

                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null && jwtUtil.isTokenValid(token, username)) {

                    String role = jwtUtil.extractRole(token);

                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    username,
                                    null,
                                    List.of(new SimpleGrantedAuthority(role))
                            );

                    SecurityContextHolder.getContext()
                            .setAuthentication(authentication);
                }
            } catch (Exception ex) {
                SecurityContextHolder.clearContext();
            }
        }

            filterChain.doFilter(request, response);
        }


//    }
//        Claims claims = Jwts.parser()
//                .verifyWith((SecretKey) jwtUtil.extractClaims(token))
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//
//        String username = claims.getSubject();
//        String role = claims.get();
//
//        UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(username, null, List.of(new SimpleGrantedAuthority("ROLE_"+role)));
//
//            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
//        }
//        catch (Exception ex)
//        {
//            SecurityContextHolder.clearContext();
//        }
//    }
//
//        filterChain.doFilter(request,response);
//    }

}
