package filehHandling;
import java.io.File;
import java.io.IOException;

public class Program5 {
public static void main(String[] args)throws IOException,InterruptedException {
	File f=new File("D:\\IOProgram\\Sample1.txt");
	boolean b1=f.createNewFile();
	if(b1== true) {
		System.out.println("File created");
	}
	else {
		System.out.println("File already exist");
	}
	System.out.println("-----------------------------");
	b1=f.canExecute();//check whether the file can be executed
	System.out.println(b1);
	System.out.println("-----------------------------");
	b1=f.canRead();//check whether the file can be read
	System.out.println(b1);
	System.out.println("-----------------------------");
	b1=f.canWrite();//check whether the file can be modified
	System.out.println(b1);
	System.out.println("-----------------------------");
	// boolean b2=f.delete();//deletes the file
	//System.out.println(b2);
	f.deleteOnExit();//deletes the file after the program terminates
	//for(int i=0;i<5;i++) {
	//	System.out.println("Hello");
	//	Thread.sleep(1000);
	//}
	
	b1=f.exists();//checks whether the file exists or not
	System.out.println(b1);
	
	System.out.println(f.getAbsolutePath());//give absolute path name
	System.out.println(f.getCanonicalPath());//gives canonical path name
	System.out.println(f.getFreeSpace());//returns the no of unallocated bytes
	System.out.println(f.getTotalSpace());//returns the total space in bytes
	System.out.println(f.getName());//return the name of file
	System.out.println(f.getParent());//returns the parent of path name
	System.out.println(f.getPath());//returns the path
	System.out.println(f.getUsableSpace());//returns the no of bytes available
	System.out.println(f.getClass());// returns the class
	System.out.println(f.getAbsoluteFile());//returns absolute path name
	System.out.println(f.getCanonicalFile());//returns canonical path name 
	System.out.println(f.hashCode());//returns the hash code
	System.out.println(f.isAbsolute());//check whether the pathname is absolute
	System.out.println(f.isDirectory());// check whether it is a directory or not
	System.out.println(f.isFile());// check whether it is a file or not
	System.out.println(f.isHidden());//check whether the file is hidden or not
	
	File f2=new File("D:\\IOProgram\\output1.txt");
	System.out.println(f2.isHidden());
	System.out.println(f.lastModified());//returns the date and time of last modification in bytes
	System.out.println(f.length());//returns the length of the file
	System.out.println(f2.length());
	
}
}
