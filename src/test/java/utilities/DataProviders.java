package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    //DataProvider 1
    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {
        String path=".\\testData\\QAFOX_LoginData.xlsx";

        ExcelUtility xUtil=new ExcelUtility(path);
        int totalrows=xUtil.getRowCount("sheet1");
        int totalcols=xUtil.getCellCount("sheet1",1);

        String loginData[][]=new String[totalrows][totalcols];

        for (int i=1;i<=totalrows;i++){
            for (int j=0;j<totalcols;j++){
                loginData[i-1][j]= xUtil.getCellData("sheet1",i,j);
            }
        }
        return loginData;
    }
}
