package com.cognizant.end_to_end_tests.pages;

import com.microsoft.playwright.Page;

public class BasePage {
    protected Page page;

    public BasePage(Page page){
        this.page = page;
    }

    public String getCurrentUrl(){
        return page.url();
    }

    public Page getPage(){
        return page;
    }
}
