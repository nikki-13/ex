

import java.util.Scanner;

class Basic {
    String allChar = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    int indexOfChar(char c) {
        for (int i = 0; i < allChar.length(); i++) {
            if (allChar.charAt(i) == c)
                return i;
        }
        return -1;
    }

    char charAtIndex(int pos) {
        return allChar.charAt(pos);
    }
}

class Hill {
    Basic b1 = new Basic();
    int block;
    int key[][];
    java.util.Scanner scn;

    Hill(int block, java.util.Scanner scn) {
        this.block = block;
        this.key = new int[block][block];
        this.scn = scn;
    }

    void keyInsert() {
        System.out.println("Enter key Matrix (" + block + "x" + block + "):");
        for (int i = 0; i < block; i++) {
            for (int j = 0; j < block; j++) {
                key[i][j] = scn.nextInt();
            }
        }
    }

    void keyInverseInsert() {
        System.out.println("Enter key Inverse Matrix (" + block + "x" + block + "):");
        for (int i = 0; i < block; i++) {
            for (int j = 0; j < block; j++) {
                key[i][j] = scn.nextInt();
            }
        }
    }

    String encryptBlock(String plain) {
        plain = plain.toUpperCase();
        int a[] = new int[block];
        int cipherMatrix[] = new int[block];
        StringBuilder cipher = new StringBuilder();

        for (int i = 0; i < block; i++) {
            a[i] = b1.indexOfChar(plain.charAt(i));
        }

        for (int i = 0; i < block; i++) {
            int sum = 0;
            for (int k = 0; k < block; k++) {
                sum += key[i][k] * a[k];
            }
            cipherMatrix[i] = ((sum % 26) + 26) % 26;
        }

        for (int i = 0; i < block; i++) {
            cipher.append(b1.charAtIndex(cipherMatrix[i]));
        }
        return cipher.toString();
    }

    String encrypt(String plainText) {
        StringBuilder cipherText = new StringBuilder();
        keyInsert();
        plainText = plainText.toUpperCase();
        // remove spaces
        plainText = plainText.replaceAll(" ", "");

        int len = plainText.length();
        while (len % block != 0) {
            plainText += "X";
            len = plainText.length();
        }

        for (int i = 0; i < len; i += block) {
            cipherText.append(encryptBlock(plainText.substring(i, i + block)));
            if (i + block < len) cipherText.append(' ');
        }
        return cipherText.toString();
    }

    String decryptBlock(String cipher) {
        cipher = cipher.toUpperCase();
        int a[] = new int[block];
        int plainMatrix[] = new int[block];
        StringBuilder plain = new StringBuilder();

        for (int i = 0; i < block; i++) {
            a[i] = b1.indexOfChar(cipher.charAt(i));
        }

        for (int i = 0; i < block; i++) {
            int sum = 0;
            for (int k = 0; k < block; k++) {
                sum += key[i][k] * a[k];
            }
            // ensure positive modulo
            plainMatrix[i] = ((sum % 26) + 26) % 26;
        }

        for (int i = 0; i < block; i++) {
            plain.append(b1.charAtIndex(plainMatrix[i]));
        }
        return plain.toString();
    }

    String decrypt(String cipherText) {
        StringBuilder plainText = new StringBuilder();
        keyInverseInsert();
        cipherText = cipherText.replaceAll(" ", "");
        cipherText = cipherText.toUpperCase();
        int len = cipherText.length();
        for (int i = 0; i < len; i += block) {
            plainText.append(decryptBlock(cipherText.substring(i, i + block)));
            if (i + block < len) plainText.append(' ');
        }
        return plainText.toString();
    }
}

public class HillCipher {
    public static void main(String args[]) throws Exception {
        String plainText, cipherText;
        int block;
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter plain-text:");
        plainText = scn.nextLine();
        System.out.println("Enter block size of matrix:");
        block = scn.nextInt();
    Hill hill = new Hill(block, scn);
        plainText = plainText.replaceAll(" ", "");
        cipherText = hill.encrypt(plainText);
        System.out.println("Encrypted Text is:\n" + cipherText);
        String decryptedText = hill.decrypt(cipherText);
        System.out.println("Decrypted Text is:\n" + decryptedText);
    }
}