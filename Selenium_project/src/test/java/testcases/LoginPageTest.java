package testcases;

public class LoginPageTest {
	
	public void accessLogin()
	{
		lp.doLogin("admin@gmail.com", "admin@123");
	}
	
	@Test
	public void verifyRegisterNow() {
		Assert.assertTrue(lp.checkregisterNow());
	}
	
	@Test
	public void verifyDontHaveAccount() {
		Assert.assertTrue(lp.checkdontHaveAcc());
	}
	

}
