package org.dropdown;

import org.base.Base;

public class Select extends Base {
	public static void main(String[] args) {
		launchchromeBrwoser(getDriver());
		maximize();
		launchUrl("https://www.facebook.com/reg/?entry_point=login@next=");

		
		POJO p=new POJO();
		selectDynamicDropdown(p.getDdoptions(),"8");
		selectDynamicDropdown(p.getDdoptions(),"Apr");
		selectDynamicDropdown(p.getDdoptions(),"2002");
		
	}


	}


