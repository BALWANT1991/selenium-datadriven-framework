package com.balwantsingh.automation.utils;

import org.testng.annotations.DataProvider;

import java.util.List;

public class TestDataUtil {

    @DataProvider(name = "loginData")
    public static Object[][] loginData() {
        List<Object[]> list = ExcelReader.readSheet("testdata/LoginData.xlsx", "Sheet1");
        Object[][] arr = new Object[list.size()][];
        for (int i = 0; i < list.size(); i++) arr[i] = list.get(i);
        return arr;
    }
}