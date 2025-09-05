import java.io.IOException;
public class ShutdownPc{
	public static void main(String args[]){
		try
		{
			Runtime.getRuntime().exec("Ballap");
		}
		 catch(IOExeception e){
		e.printStackTrace();
	}
	}
}