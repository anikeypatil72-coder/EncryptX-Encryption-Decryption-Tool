package main.java;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Arrays;
import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;


public class Algo {
    private static final String ALGORITHM="AES";
    private static final String TRANSFORMATION="AES";

    public static void encrypt(String key,File input_file,File output_file) throws CryptoException{
            doCrypto(Cipher.ENCRYPT_MODE,key,input_file,output_file);
        
    }

    public static void decrypt(String key,File input_file,File output_file) throws CryptoException{
            doCrypto(Cipher.DECRYPT_MODE,key,input_file,output_file);
        
    }

    private static void doCrypto(int cipherMode,String key,File input_file,File output_file) throws CryptoException{
        try{
            Key secretKey=buildKey(key);
            Cipher cipher=Cipher.getInstance(TRANSFORMATION);
            cipher.init(cipherMode, secretKey);

            FileInputStream inputStream=new FileInputStream(input_file);
            byte[] inputBytes=new byte[(int) input_file.length()];
            inputStream.read(inputBytes);
            byte[] outputBytes=cipher.doFinal(inputBytes);

            FileOutputStream outputStream= new FileOutputStream(output_file);
            outputStream.write(outputBytes);

            inputStream.close();
            outputStream.close();
        }
        catch(NoSuchAlgorithmException | InvalidKeyException | BadPaddingException | IllegalBlockSizeException | IOException | NoSuchPaddingException ex){
            throw new CryptoException("Error encrypting/decrypting file",ex);
        }
    }

    private static Key buildKey(String key) throws NoSuchAlgorithmException{
        byte[] keyBytes=key.getBytes(StandardCharsets.UTF_8);
        if(keyBytes.length==16 || keyBytes.length==24 || keyBytes.length==32){
            return new SecretKeySpec(keyBytes, ALGORITHM);
        }
        MessageDigest digest=MessageDigest.getInstance("SHA-256");
        byte[] hash=digest.digest(keyBytes);
        byte[] aesKey=Arrays.copyOf(hash,16);
        return new SecretKeySpec(aesKey, ALGORITHM);
    }
    

    
}

// continue here https://www.codejava.net/coding/file-encryption-and-decryption-simple-example
