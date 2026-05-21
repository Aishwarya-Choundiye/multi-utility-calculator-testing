package com.calculator.automation.calculator.net_testing;

import org.openqa.selenium.chrome.ChromeDriver;

public class themainclass  
{
	static ChromeDriver driver;

	public static void main(String args[]) throws InterruptedException
	{
		//creating object of first class
		plus_operation testing1=new plus_operation();
		
		//launching browser
		testing1.launch();
		
		//plus operation method calling 
		testing1.plus();
		
		//creating object of second class
		//minus_operation testing2=new minus_operation();
		
		//minus operation method calling
		//testing2.minus_op();
	
		//creating object of third class
		//multiply_operation testing3=new multiply_operation();
		
		//multiply operation method calling 
		//testing3.multiply_op();
		
		//creating object of fourth class
		division_operation testing4=new division_operation();
		
		//multiply operation method calling 
		//testing4.division();
		
		//sin operation
		sin_op op1=new sin_op();
		//op1.sin_0();
		//op1.sin_30();
		//op1.sin_45();
		//op1.sin_60();
		//op1.sin_90();
		
		cos_op op2=new cos_op();
		//op2.cos_0();
		//op2.cos_30();
		//op2.cos_45();
		//op2.cos_60();
		//op2.cos_90();
		
		tan_op op3=new tan_op();
		//op3.tan_0();
		//op3.tan_30();
		//op3.tan_45();
		//op3.tan_60();
		//op3.tan_90();
		
		sin_inverse inv1=new sin_inverse();
		//inv1.sin_1_30();
		//inv1.sin_1_45();
		//inv1.sin_1_60();
		//inv1.sin_1_90();
		
		cos_inverse inv2=new cos_inverse();
		//inv2.cos_1_30();
		//inv2.cos_1_45();
		//inv2.cos_1_60();
		//inv2.cos_1_90();
	
		tan_inverse inv3=new tan_inverse();
		//inv3.tan_1_30();
		//inv3.tan_1_45();
		//inv3.tan_1_60();
		//inv3.tan_1_90();
		
		advanced_op adv=new advanced_op();
		//adv.adv_op();
		
		all_cal_links cal=new all_cal_links();
		//cal.cal_link();
	
		footer_links foot=new footer_links();
		//foot.footer();
	
		search s1=new search();
		s1.searchbutton();
		
		signin s2=new signin();
		s2.sign();
	}
}
