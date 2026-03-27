package PimModule;

import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;
import com.crm.pom.HomePagePom;
import com.crm.pom.PimPom;

public class Pim extends HomePageBase{
	@Test
	public void pimModule() throws InterruptedException {
		HomePagePom home=new HomePagePom(driver);
		home.getPim().click();
		PimPom pimPom=new PimPom(driver);
		pimPom.getAdd().click();
		pimPom.getFirstName().sendKeys("abc");
		pimPom.getMiddleName().sendKeys("efg");
		pimPom.getLastName().sendKeys("hij");
		pimPom.getSave().click();
		pimPom.getOtherId().sendKeys("012e");
		pimPom.getLicenseNumber().sendKeys("FEDPA1438C");
		pimPom.getLicenseNumber().sendKeys("2027-12-12");
		pimPom.getNationality().click();
		
	}


}
