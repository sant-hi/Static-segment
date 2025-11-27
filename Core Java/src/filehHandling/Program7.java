package filehHandling;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
//De-serialization

public class Program7 {
public static void main(String[] args) throws ClassNotFoundException ,IOException{
	String path="D:\\IOPrograms\\Cricketer1.txt";
	FileInputStream fis= new FileInputStream(path);
	ObjectInputStream ois= new ObjectInputStream(fis);
	Cricketer c1=(Cricketer)ois.readObject();
	System.out.println(c1);
}
}
