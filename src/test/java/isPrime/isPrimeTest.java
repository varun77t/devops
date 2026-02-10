package isPrime;
import org.testng.Assert;
import org.testng.annotations.Test;


public class isPrimeTest {
		@Test
		public void testNeither() {
			Assert.assertEquals(isPrime.checkPrime(1), "neither prime nor composite");
		}
		@Test
		public void testInvalid() {
			Assert.assertEquals(isPrime.checkPrime(-1), "invalid");
		}
		@Test
		public void testPrime() {
			Assert.assertEquals(isPrime.checkPrime(2), "prime");
		}
		@Test
		public void testNotPrime() {
			Assert.assertEquals(isPrime.checkPrime(4), "not prime");
		}

}
