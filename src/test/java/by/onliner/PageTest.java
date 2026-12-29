package by.onliner;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PageTest {
    private PageObject pageObject;

    @BeforeEach
    public void setUp() {
        pageObject = new PageObject();
        pageObject.openPage();
    }

    @Test
    public void test1() {
        Assertions.assertEquals("© 2001—2026 Onlíner", pageObject.getCopyrightText());
    }

    @Test
    public void test2() {
        pageObject.clickEnterButton();
        Assertions.assertEquals("Вход и регистрация", pageObject.getAuthFormTitle());
    }

    @AfterEach
    public void close() {
        pageObject.closePage();
    }
}
