package isPrime;

public class isPrime {

	public static String checkPrime(int m) {
		if(m < 2 && m >=0 ) {
			return "neither prime nor composite";
		}
		else if(m < 0){
			return "invalid";
		}
		
		else{
			int cnt = 0;
			for (int i = 1; i <= Math.sqrt(m); i++) {
		        if (m % i == 0) {
		            cnt++;  // If n is divisible by i, increment the counter

		            // If n is not a perfect square, count its reciprocal factor
		            if (m / i != i) {
		                cnt++;
		            }
		        }
		    }

		    // If the number of factors is exactly 2 (1 and the number itself), it's prime
		    if (cnt == 2) {
		        return "prime";
		    } else {
		        return "not prime" ;  // If not, it's not a prime number
		    }
		}
		
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}


	public static String checkPrime1(int m) {
		// TODO Auto-generated method stub
		return null;
	}


}
