package com.example.freefall;
import org.junit.Test; import static org.junit.Assert.*;
public class CommandsTest {
 @Test public void wakePrefix(){assertEquals("time",Commands.type("Hey Freefall time"));}
 @Test public void search(){assertEquals("search",Commands.type("search weather"));}
 @Test public void unknown(){assertEquals("unknown",Commands.type("delete everything"));}
 @Test public void stop(){assertEquals("stop",Commands.type("STOP"));}
}