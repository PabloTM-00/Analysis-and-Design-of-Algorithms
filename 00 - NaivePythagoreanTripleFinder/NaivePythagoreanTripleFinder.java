

import java.util.LinkedList;
import java.util.List;

import es.uma.ada.problem.algebra.diophantine.DiophantineUtil;
import es.uma.ada.problem.algebra.diophantine.pythagorean.PythagoreanTriple;
import es.uma.ada.problem.algebra.diophantine.pythagorean.PythagoreanTripleFinder;

/**
 * Finds primitive Pythagorean triples by naive brute force, i.e., by considering all possible values
 * under the limit 
 * @author ccottap
 * @version 1.0
 */
public class NaivePythagoreanTripleFinder extends PythagoreanTripleFinder {

	static int gcd(int a, int b)
    {
        int i;
        if (a < b)
            i = a;
        else
            i = b;
        for (i = i; i > 1; i--) {     
            if (a % i == 0 && b % i == 0)
                return i;
        }
        return 1;
    }
	
	@Override
	protected List<PythagoreanTriple> _run(long l) {
		LinkedList<PythagoreanTriple> lp = new LinkedList<PythagoreanTriple>();
		int a,b,c,h;
		a=b=c=h=0;
		// TODO Complete this function
		// Check all suitable pairs (a,b), to see if they define
		// a Pythagorean triple (a, b, c)
		for(a=1;a < l-2;a++) {
			for(b=a+1;b < l-1;b++) {
				h = (a*a) + (b*b);
				c = (int) Math.sqrt(h);
				if(((c*c) == h) && (gcd(a,b) == 1 ) && (b < Math.sqrt((l*l)-(a*a)))) {
					lp.add(new PythagoreanTriple(a,b,c));
				}
			}
		}
		return lp;
	}

	@Override
	public String getName() {
		return "NaivePythagoreanTripleFinder";
	}

}