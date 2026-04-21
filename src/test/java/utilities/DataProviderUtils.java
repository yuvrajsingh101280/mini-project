package utilities;

import org.testng.annotations.DataProvider;


/*
 *--centralized test data provider
 * --Reusable across multiple test classes
 * --Keeps test class clean(SRP principle)
 */


public class DataProviderUtils {

    private static final String FILE_PATH=System.getProperty("user.dir")+"/testdata/TestData.xlsx";

    private static final String SHEET_NAME = ConfigReader.get("sheetName");

    @DataProvider(name = "testData")
    public static Object[][] getCheckoutData(){

        ExcelUtils excel = new ExcelUtils(FILE_PATH,SHEET_NAME);
        int rowCount = excel.getRowCount();
        int colCount = excel.getColCount();
        Object[][] data = new Object[rowCount-1][colCount];
/*
TestNG requires 2D array for DataProvider
Each row = one test execution
 */

        for(int i=1; i<rowCount; i++)
        {
            for(int j=0;j<colCount;j++)
            {
                data[i-1][j] = excel.getCellData(i,j);
            }
        }
        excel.close();
        return  data;


    }


}
