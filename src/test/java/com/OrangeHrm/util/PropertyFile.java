package com.OrangeHrm.util;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyFile {
	public static String getData(String filename, String key) throws Exception {
		FileInputStream instream = new FileInputStream(".//locators//"+filename+".properties");
		Properties pro = new Properties();
		pro.load(instream);
		return pro.getProperty(key);
	}
public static void main(String[] args) throws Exception {
	System.out.println(PropertyFile.getData("config","url"));
	}
}