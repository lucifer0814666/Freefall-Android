package com.example.freefall;
import org.junit.Test;
import static org.junit.Assert.*;
public class FreefallProtocolTest {
 @Test public void elementPress(){assertEquals(1,SriPlan.parse("press #2",3));assertEquals(0,SriPlan.parse("click #1",3));}
 @Test public void rejectUnsafeSyntax(){assertEquals(-1,SriPlan.parse("press #4",3));assertEquals(-1,SriPlan.parse("press #1\npress #2",3));assertEquals(-1,SriPlan.parse("click 10 20",3));}
 @Test public void completion(){assertTrue(SriPlan.done("done"));assertTrue(SriPlan.done("done \"Finished\""));assertFalse(SriPlan.done("done\npress #1"));}
}
