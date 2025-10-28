
import java.io.*;
import java.util.*;
public class SubstitutionCipher
{
static Scanner sc = new Scanner(System.in);
static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
public static void main(String[] args) throws IOException
{
String encrypt = encrypt();
String decrypt = decrypt(encrypt);
System.out.println("The encrypted data is: " +encrypt);
System.out.println("The decrypted data is: " +decrypt);
}
public static String encrypt()throws IOException
{
String encrypt = "";
String a = "abcdefghijklmnopqrstuvwxyz";
String b = "zyxwvutsrqponmlkjihgfedcba";
System.out.print("Enter any string: ");
String str = br.readLine();
char c;
	for(int i=0;i<str.length();i++)
	{
		c = str.charAt(i);
		int j = a.indexOf(Character.toLowerCase(c));
		if (j != -1) {
			char mapped = b.charAt(j);
			// preserve case
			if (Character.isUpperCase(c)) mapped = Character.toUpperCase(mapped);
			encrypt = encrypt + mapped;
		} else {
			// keep characters not in the alphabet (spaces, punctuation) unchanged
			encrypt = encrypt + c;
		}
	}
	return encrypt;
}

public static String decrypt(String encrypt)
{
	String a = "abcdefghijklmnopqrstuvwxyz";
	String b = "zyxwvutsrqponmlkjihgfedcba";
	String decrypt = "";
	char c;
	for(int i=0;i<encrypt.length();i++)
	{
		c = encrypt.charAt(i);
		int j = b.indexOf(Character.toLowerCase(c));
		if (j != -1) {
			char mapped = a.charAt(j);
			if (Character.isUpperCase(c)) mapped = Character.toUpperCase(mapped);
			decrypt = decrypt + mapped;
		} else {
			decrypt = decrypt + c;
		}
	}
	return decrypt;
}
}
