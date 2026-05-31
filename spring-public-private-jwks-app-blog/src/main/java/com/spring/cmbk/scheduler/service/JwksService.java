package com.spring.cmbk.scheduler.service;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

import javax.xml.bind.DatatypeConverter;

import org.json.JSONObject;

import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.KeyUse;
import com.nimbusds.jose.jwk.RSAKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

/**
 * The Class JwksService.
 */
public class JwksService {
	
	public static void main(String[] args) throws Exception {

		// Generate the RSA key pair
		KeyPairGenerator gen = KeyPairGenerator.getInstance("RSA");
		gen.initialize(2048);
		KeyPair keyPair = gen.generateKeyPair();

		// Convert to JWK format
		JWK jwk = new RSAKey.Builder((RSAPublicKey) keyPair.getPublic())
				.privateKey((RSAPrivateKey) keyPair.getPrivate()).keyUse(KeyUse.SIGNATURE).keyID("vui-authentication-id").build();

		jwk.toPublicJWK();
		PrivateKey privateKey = jwk.toRSAKey().toRSAPrivateKey();
		PublicKey publicKey = jwk.toRSAKey().toRSAPublicKey();

		//System.out.println("================== Private / Public Keys ============");

//		System.out.println("Private Key >> " + privateKey);
//		System.out.println("Public Key >> " + publicKey);

		System.out.println("================== Private / Public Keys to String ============");

		byte[] bytePrivateKey = privateKey.getEncoded();
		String privatekeyString = Base64.getEncoder().encodeToString(bytePrivateKey);
		System.out.println("Private Key String >> " + privatekeyString);

		byte[] bytePublicKey = publicKey.getEncoded();
		String publickeyString = Base64.getEncoder().encodeToString(bytePublicKey);
		System.out.println("Public Key String >> " + publickeyString);
		
		String  privateKeyStr = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQC6+GDF7gqp7LUr2IV4OkbkhUWKO8HzE9CR6cYkqmhIXh8mFyJd6N+Z7na6qflPLZjvpTJS7UY5TpAc3KFoquuJlqP9nF8HuGUVKlgBIrbFbl60tGajvHRPFgAkFdPjYpBzcH3cBS3P/lNznVDug9mMgzKoqbMfS3/gYhzFBEx0UWuTu+zjECs78WhAiiaKVWkgJWUHglRGawI77h541sDJIZzxib9E46ptHZW8x2oJf5Qkn0tzzwP7xEr/13D6dXanUaMFsXsDAdl7QLFR4xN5CGuhv/8aDvWSnzseyTFIxqwZVsOXdiYS6XeJrEuiiNejjxMoIOZ7cWepVRSeNBdDAgMBAAECggEAO30TrWZT1kUOT+kQbnR8YfFVcuoYh7LiRcrP1JKzo3LvDjuGH8McgemxtSqnvF2Rr44sON5t3YX1rHk2kgrv7lMT0nmScu5kmxth7NqStLatQ2myzp4Dk7Y4TUL0rACMXW6JXRv4u5j8DGkdewZQjbigwbFc4LQw97+/z5/Sg59oNqclLKUC+0gN669C4waT3TKD7bZ0ayzenfV6v3g5gF4w3Xyu8T5nfdoEy9xRi7HxwkORqoeAqYvcBKm5TDoaAa125PMnZVSPSDAcBVNtwJU+PHuRwmr8HrFpT8wec/VZ3DqIty3BekAh2muEC435yHUPGAoPaxim1mO/ug2nwQKBgQD0t2CWZbWFa75Jpv+Luzm04AKnghW6RPIC89fxlm+PxkXiwbDJdK40WLiUvNAy4FC7wI58bNFLzhES/IwNwP4KBum2kEk7nZjzyWgxXX282pdVowEcZwv/8y9HoAYQmUTG/zkhZZ3qF+6CVjrBJln+CURDvPUSOFrxUs/NB+fc2wKBgQDDl14wMCEllrS/+MvjBNB7+bwXPRulO0HHHc2u6SS8hQwh9MBmo8x1ld+xObP4J7dMbjb3atzHJMGKBE3qyaeriWF7xnWZzEqjoqEzn4tC1AfpPIzqSV8BfICyaYet61LHLQR6iyRLZnU8RysKbD9I5pI4AVRNASKE4r3G5uqHuQKBgCi3OgLL+V+xhX+LoYkGJZvKiaaFJkhPoFSNbahsdzNcsdQAlgFuwG1FNbDJmXpdiBE1AIADOu954a1fB45iReI1ND2D1CtvFTu6jvNnsrvxQqyk6lJncr+rHnq0TU4FskPJwx+jYJrKUIyu/CeW0fJKaGk8zymw5rCwLpLWdeVxAoGAD2usumHhCyShpY0JDiIACfY7lR11Q4azfe5knAi3o8FdnoO8c5swcIjbdQ6WmNcQxY7e+IzNUUodlDMYrY0ukgCn1elktjZ8IACfcwF+KkurQAFNHt+gBO76+pYFY3ntMdTjyIGV3/f5AEKgKxczuhyrpIy+R7/yJ8X0rmzgSskCgYEAgTpvO5eL2kW1GDrvBlHS2+pESCB0t7ga1AhsxEca3j0UX9Lh7k+fLnrYrUI6c66LTclJ9HY4a6jQPdyBPgK4S+ayfeOMRPp4bzsUayQEqxzWGGuK4Py5ESjAFjuHs0njegcQ392Z6eNk4kHIjx7ULIXWaRLXNM961UsClJ/gTPg=";
		String  publicKeyStr = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAuvhgxe4Kqey1K9iFeDpG5IVFijvB8xPQkenGJKpoSF4fJhciXejfme52uqn5Ty2Y76UyUu1GOU6QHNyhaKrriZaj/ZxfB7hlFSpYASK2xW5etLRmo7x0TxYAJBXT42KQc3B93AUtz/5Tc51Q7oPZjIMyqKmzH0t/4GIcxQRMdFFrk7vs4xArO/FoQIomilVpICVlB4JURmsCO+4eeNbAySGc8Ym/ROOqbR2VvMdqCX+UJJ9Lc88D+8RK/9dw+nV2p1GjBbF7AwHZe0CxUeMTeQhrob//Gg71kp87HskxSMasGVbDl3YmEul3iaxLoojXo48TKCDme3FnqVUUnjQXQwIDAQAB";

		PrivateKey convertedPrivateKey = stringtoPrivateKey(privateKeyStr);

		PublicKey convertedPublicKey = stringtoPublicKey(publicKeyStr);
		
		System.out.println("Converted Private Key >> " + convertedPrivateKey);
		System.out.println("Converted Public Key >> " + convertedPublicKey);


		System.out.println("================== JWKS Values ============");
		
		MessageDigest digest = MessageDigest.getInstance("SHA-256");
		byte[] byteKeyId = digest.digest(publicKey.getEncoded());
		String keyId = DatatypeConverter.printHexBinary(byteKeyId);
		
		System.out.println("Alg >> " + ((RSAPublicKey)convertedPublicKey).getAlgorithm());
		System.out.println("E >> " + ((RSAPublicKey)convertedPublicKey).getPublicExponent());
		System.out.println("Kid >> " + keyId);
		System.out.println("Kty >> " + jwk.toRSAKey().toRSAPublicKey().getAlgorithm());
		System.out.println("N >> " + jwk.toRSAKey().toRSAPublicKey().getModulus());
		System.out.println("Use >> " + KeyUse.SIGNATURE.toString());

		// Build payload
		// Generate token id.
		String tokenId = "vui.auth.jwt." + UUID.randomUUID().toString();

		// Generate payload subject using application related sensitive values.
		String tokenSubject = populateSubject("ACCESS_TOKEN");
		// Generate token issued date.
		Calendar cal = Calendar.getInstance();
		Date tokenIssuedAt = cal.getTime();
		// Generate token expiration time.
		cal.add(Calendar.SECOND, 7200);
		Date tokenExpirationAt = cal.getTime();

		String jwts = Jwts.builder().setId(tokenId).setSubject(tokenSubject).setIssuer("vui.inc")
				.setIssuedAt(tokenIssuedAt).setNotBefore(tokenIssuedAt).setExpiration(tokenExpirationAt)
				.signWith(convertedPrivateKey, SignatureAlgorithm.RS256).compact();

		System.out.println("================== JWT token ============");

		System.out.println("JWT token : " + jwts);

		boolean isValid = validateToken(jwts, convertedPublicKey);

		System.out.println("Is Valid token : " + isValid);
		
		PublicKey publicKeyFromJWKS = getPublicKeyFromJWKS(convertedPublicKey);
		System.out.println("JWKS Public key >> " + publicKeyFromJWKS);

	}

	private static PublicKey stringtoPublicKey(String publickeyString) {
		PublicKey pubKey = null;
		try {
			String publicK = publickeyString;
			byte[] publicBytes = Base64.getDecoder().decode(publicK);
			X509EncodedKeySpec keySpec = new X509EncodedKeySpec(publicBytes);
			KeyFactory keyFactory = KeyFactory.getInstance("RSA");
			pubKey = keyFactory.generatePublic(keySpec);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return pubKey;
	}

	private static PrivateKey stringtoPrivateKey(String privatekeyString) {
		PrivateKey prvKey = null;
		try {
			String privateK = privatekeyString;
			byte[] privateBytes = Base64.getDecoder().decode(privateK);
			PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(privateBytes);
			KeyFactory keyFactory = KeyFactory.getInstance("RSA");
			prvKey = keyFactory.generatePrivate(keySpec);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return prvKey;
	}

	private static String populateSubject(String tokenType) {

		JSONObject subjJson = new JSONObject();
		subjJson.put("TOKEN_TYPE", tokenType);
		return subjJson.toString();
	}

	private static boolean validateToken(String jwts, PublicKey publicKey) throws NoSuchAlgorithmException {

		boolean isVerify = false;

		try {
			
			Claims claims = Jwts.parser().setSigningKey((RSAPublicKey) 
					publicKey).parseClaimsJws(jwts).getBody(); 
			
			System.out.println("JWT Claims >>>" + claims);

			String signedData = jwts.substring(0, jwts.lastIndexOf("."));
			String signatureB64u = jwts.substring(jwts.lastIndexOf(".") + 1, jwts.length());
			byte[] signature = Base64.getUrlDecoder().decode(signatureB64u);

			Signature sig = Signature.getInstance("SHA256withRSA");
			sig.initVerify(publicKey);

			System.out.println(publicKey.getEncoded().length);

			try {

				sig.update(signedData.getBytes());
				isVerify = sig.verify(signature);

			} catch (SignatureException e) {
				e.printStackTrace();
			}

		} catch (InvalidKeyException e) {
			e.printStackTrace();
		}

		return isVerify;
	}
	
	private static PublicKey getPublicKeyFromJWKS(PublicKey convertedPublicKey)  {
		
		RSAPublicKey rsaPubKey = (RSAPublicKey) convertedPublicKey;
			
	    try {
	          BigInteger bigExponent = rsaPubKey.getPublicExponent();
	          BigInteger bigModulus = rsaPubKey.getModulus();

	      PublicKey publicKey;

	      publicKey = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(bigModulus, bigExponent));

	    return publicKey;

	    } catch (InvalidKeySpecException | NoSuchAlgorithmException  e) {
	    	e.printStackTrace();
	    }
	    return null;
	  }

}
