package com.codingkiddo.agent;

import java.lang.instrument.Instrumentation;
import java.util.regex.Pattern;

public class MethodCountAgent {

    public static void premain(String agentArgs, Instrumentation inst) {}

    private static final class Args {
        final Pattern classRegex;
        final Pattern methodRegex;
        final int printTop;

        private Args(Pattern classRegex, Pattern methodRegex, int printTop) {
            this.classRegex = classRegex;
            this.methodRegex = methodRegex;
            this.printTop = printTop;
        }
        
        static Args parse(String raw) {
        	
        	String classRe = ".*";
        	String methodRe = ".*";
        	int top = 30;
        	
        	if ( raw != null && !raw.isBlank() ) {
        		
        	}
        }
    }
}
