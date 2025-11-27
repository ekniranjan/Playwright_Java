package utils;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.Page;

public class ScreenshotUtil {
	
	public static String takeScreenshotFail(Page page, String testName) {
		// TODO Auto-generated method stub

		//timestamp will create new screenshot it wont rewrite old one
		
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String path = "test-output/screenshots/failed/"+testName+"_"+timestamp+".jpg";
		
		//String absolutePath = projectPath+"/"+path;
		//takescreenshot for complete full page use -->setFullPage(true)
		page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
		return path;
	}
	
	public static String takeScreenshotPass(Page page, String testName) {
		// TODO Auto-generated method stub

		//timestamp will create new screenshot it wont rewrite old one
		
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String path = "test-output/screenshots/passed/"+testName+"_"+timestamp+".jpg";
		
		//String absolutePath = projectPath+"/"+path;
		//takescreenshot for complete full page use -->setFullPage(true)
		page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
		return path;
	}

}
