import java.io.File;

public class Files {
public static void main(String[] args) {
	File fi=new File("C:\\Users\\nalee\\workspace\\Alert\\file\\New Text Document.txt");
	boolean canRead = fi.canRead();
	System.out.println(canRead);
	boolean canWrite = fi.canWrite();
	System.out.println(canWrite);
	boolean canExecute = fi.canExecute();
	System.out.println(canExecute);
	boolean delete = fi.delete();
	System.out.println(delete);
	boolean directory = fi.isDirectory();
	System.out.println(directory);
	boolean exists = fi.exists();
	System.out.println(exists);
	
}
}
