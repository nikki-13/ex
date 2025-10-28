

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.Signature;

public class Task11 {
	public static void main(String[] args) {
		if (args == null || args.length < 2) {
			System.err.println("Usage: java Task11 <key-alias> <keystore-password>");
			return;
		}

		String data = "This have I thought good to deliver thee, "
				+ "that thou mightst not lose the dues of rejoicing "
				+ "by being ignorant of what greatness is promised thee.";

		// Use try-with-resources to ensure streams are closed
		try (FileOutputStream fos = new FileOutputStream("test");
			 ObjectOutputStream oos = new ObjectOutputStream(fos);
			 FileInputStream kfis = new FileInputStream(System.getProperty("user.home") + File.separator + ".keystore")) {

			KeyStore ks = KeyStore.getInstance(KeyStore.getDefaultType());
			ks.load(kfis, null); // keystore password omitted (null)

			char[] password = args[1].toCharArray();
			PrivateKey pk = (PrivateKey) ks.getKey(args[0], password);
			if (pk == null) {
				System.err.println("No private key found for alias: " + args[0]);
				return;
			}

			Signature s = Signature.getInstance("DSA");
			s.initSign(pk);
			byte[] buf = data.getBytes(StandardCharsets.UTF_8);
			s.update(buf);

			oos.writeObject(data);
			oos.writeObject(s.sign());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}