package JavaPractice;

import java.io.File;
import java.io.IOException;

public class FileHandelingInJava {
  // File handeling
	public static void main(String[] args) throws IOException {
	File file = new File("C:\\Users\\LENOVO\\New Text Document.txt");
     //   System.out.println(file.createNewFile());
       System.out.println("Is readable :" + file.canRead());
      System.out.println("Get path : " + file.getPath());
     System.out.println("Is file : " + file.isFile());
     file.delete();
     System.out.println("Is file exist : " +file.exists());
	}

}
 