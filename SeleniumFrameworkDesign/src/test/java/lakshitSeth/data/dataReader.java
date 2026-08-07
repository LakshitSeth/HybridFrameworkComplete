package lakshitSeth.data;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class dataReader {
			
			public List<HashMap<String,String>> getJsonDataToMap() throws IOException
			{
				//read files & convert that into string variables 
				String jsonContent =  FileUtils.readFileToString(new File(System.getProperty("user.dir")+"src//test//java//lakshitSeth//data//purchaseOrderData.json") , StandardCharsets.UTF_8) ;
				//Here standard Charsets are used for defining the encoding format. Means in which format the json file or any file  will be read
				
				//Convert String data to hashmap (jackson databind dependency needs to be added to the pom.xml file)
				ObjectMapper mapper = new ObjectMapper();
				List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});
				
				return data ;
				
			}
			
			public static ArrayList<String> getExcelData(String testCaseName) throws IOException
			{
				
				ArrayList<String> al = new ArrayList() ; 
				
				//First access the workbook and create an object of the XSSFWorkbook class passing the File as argument
				FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//lakshitSeth//resources//DemoData.xlsx") ; 					
				XSSFWorkbook wb = new XSSFWorkbook(fis) ; 
				
				//Now get the count of the number of sheets in the Excel file & iterate through them to find one you're looking for using for loop .
				int numberOfSheets = wb.getNumberOfSheets() ; 
				
				for(int i =0 ; i < numberOfSheets ; i++)
				{
							if(wb.getSheetName(i).equalsIgnoreCase("Book(Sheet3)"))
							{
								XSSFSheet sheet = wb.getSheetAt(i) ; 
								
				//Now identify the entire testcase column by scanning the entire first row by using the iterator java concept
								Iterator<Row> rows = sheet.iterator() ;  // sheet is a Collection of rows 
								Row firstRow = rows.next() ; 
								Iterator<Cell> ce = firstRow.cellIterator() ;   // row is a Collection of cells 
								
								int k= 0 ; 
								int column = 0  ;
								while (ce.hasNext())
								{
										Cell value = ce.next() ; 
										if (value.getStringCellValue().equalsIgnoreCase("Testcases") ) 
										{
												//this is the desired Column
												column = k ;  // Here we get the actual coulumn number for the excel
										}
										
										k++ ; 
										
								}
								
								System.out.println(column);
								
					// Now Scan the entire Testcase Column to identify the particular required testcase name 
								while (rows.hasNext())
								{
										Row r = rows.next() ; 
										if ( r.getCell(column).getStringCellValue().equalsIgnoreCase(testCaseName) )
										{
												//Now here we will grab all the cells of this particular row which we are currently in .
												Iterator<Cell> cv = r.cellIterator() ; 
												while(cv.hasNext())
												{
													
													//The below logic we are creatin if in case there is any Numerical or String value in the Excel cell & parsing int to string
													Cell c = cv.next() ; 
													if(c.getCellType() == CellType.STRING)
													{
														al.add ( c.getStringCellValue() )  ; 
													}
													else
													{
														al.add ( NumberToTextConverter .toText(c.getNumericCellValue()))  ; 
													}
												}
										}
								}
								
							}
				}
				
				wb.close() ; 
				fis.close() ; 
				return al ;
				
			}
	
}
