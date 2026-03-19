import java.util.Scanner;

public class AnaClass {

	public static void main(String[] args) {
		//gişe uygulaması------> tc si doğru ise numara versin yanlış ise uyarsın
		Scanner scanner =new Scanner(System.in);
		System.out.print("tckn girin: ");
		String tckn=scanner.nextLine();
		
		TCKN tcknNesne=new TCKN();
		tcknNesne.setTckn(tckn);

	}

}
