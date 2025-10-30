import junit.framework.TestCase;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class IronManSuitTest{
private IronManSuit ironManSuit;

    @Before
    public void setUp(){
            ironManSuit = new IronManSuit();
            ironManSuit.powerUp();
    }

    @Test
    public void testFlyAbility() {
        boolean canFly = ironManSuit.fly();
        assertTrue(canFly);
    }

    @Test
    public void testFireRepulsor() {
        int power = ironManSuit.fireRepulsor();
        assertTrue(power == 100);
    }
}