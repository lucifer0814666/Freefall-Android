package com.example.freefall;
import org.junit.Test;
import static org.junit.Assert.*;
public class SriPlanTest {
 @Test public void valid(){assertEquals(0,SriPlan.parse("click #1",3));assertEquals(2,SriPlan.parse("click #3",3));}
 @Test public void invalid(){assertEquals(-1,SriPlan.parse("click #0",3));assertEquals(-1,SriPlan.parse("click #4",3));assertEquals(-1,SriPlan.parse("click #1\nclick #2",3));}
 @Test public void sensitive(){assertFalse(SriPlan.allowed("Send message"));assertFalse(SriPlan.allowed("Pay now"));assertTrue(SriPlan.allowed("Next page"));}
}
