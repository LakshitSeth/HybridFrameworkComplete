package lakshitSeth.Tests;

import java.io.IOException;
import java.util.ArrayList;

import lakshitSeth.data.dataReader;

public class excelDataDrivenTest {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
				dataReader dr = new dataReader() ; 
				ArrayList<String>  data =	 dr.getExcelData("Add Profile") ; 
				System.out.println(data.get(0)) ; 
				System.out.println(data.get(1)) ; 
				System.out.println(data.get(2)) ; 
	}

}
