package placement;
import java.math.RoundingMode;
import java.math.RoundingMode;
public class bigdecimal {

	public static void main(String[] args) {
		bigdecimal num= new bigdecimal("12.345");
		bigdecimal result=num.setscale(2, RoudingMode.HALF_UP);
		System.out.println(result);

	}

}
