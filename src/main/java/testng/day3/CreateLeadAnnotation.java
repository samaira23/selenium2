package testng.day3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;



public class CreateLeadAnnotation extends BaseClass {
	@Test(dataProvider="fetchData")
	public  void runCreateLead(String cName,String fName,String lName) {
		
		
		driver.findElement(By.linkText("Leads")).click();
		driver.findElement(By.linkText("Create Lead")).click();
		driver.findElement(By.id("createLeadForm_companyName")).sendKeys(cName);
		driver.findElement(By.id("createLeadForm_firstName")).sendKeys(fName);
		driver.findElement(By.id("createLeadForm_lastName")).sendKeys(lName);
		driver.findElement(By.name("submitButton")).click();
		
}
	@DataProvider(name="fetchData")
	public String[][] sendData() {
		//declare 2d array
		//FIRST[]--->represents row
		//second[]---->represents column
		String [][] data=new  String[3][3];
		//assign the data
		data[0][0]="Testleaf";
		data[0][1]="ANBU";
		data[0][2]="M";
		
		data[1][0]="SRM";
		data[1][1]="PRAVEEN";
		data[1][1]="PR";
		
		data[2][0]="SRM";
		data[2][1]="SAMAIRA";
		data[2][2]="MITTAL";
		
		return data;
	}
}





