package org.dropdown;

import java.util.List;

import org.base.Base;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POJO extends Base{
public POJO() {
	PageFactory.initElements(getDriver(), this);
}
@FindBy(xpath="//option[text()]")
private List<WebElement> ddoptions;
public List<WebElement> getDdoptions() {
	return ddoptions;
}

}

