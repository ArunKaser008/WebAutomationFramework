package com.framework.objectrepository;

import org.openqa.selenium.By;

public class HomeRepository extends PageRepository {

    public final By banner =
            locator(
                    LocatorType.CSS,
                    "img.banner-image"
            );

    public final By cards =
            locator(
                    LocatorType.CSS,
                    ".category-cards"
            );
}