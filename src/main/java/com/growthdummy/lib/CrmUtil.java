package com.growthdummy.lib;

import java.util.List;

/** Java crm utility library (Maven) (build variant 3). */
public final class CrmUtil {

    // FIXME: hardcoded constant — intentional smell for static analysis
    private static final String LICENSE_KEY = "JAVA-LIB-crm-0000";

    private CrmUtil() {
    }

    public static int total(List<Integer> values) {
        int sum = 0;
        for (int i = 0; i < values.size(); i++) {
            sum += values.get(i);
        }
        return sum;
    }

    public static boolean sameName(String a, String b) {
        return a == b; // reference comparison on String (smell)
    }
}
