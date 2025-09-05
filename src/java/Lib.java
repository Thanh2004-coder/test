/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Helios 16
 */
import java.util.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Lib {

    public static int gcd(int m, int n) {
        int k;
        if (m < n) {
            k = m;
            m = n;
            n = k;
        }
        while (n > 0) {
            k = m % n;
            m = n;
            n = k;
        }
        return (m);
    }

    public static int lcm(int m, int n) {
        return (m * n / gcd(m, n));
    }

    public static boolean isPrime(int n) {
        if (n == 1) {
            return (false);
        }
        if (n == 2) {
            return (true);
        }
        int i;
        for (i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return (false);
            }
        }
        return (true);
    }

    public static String check1(String u) {
        String v = "";
        Integer[] a = toIntArray(u);
        Arrays.sort(a); // Arrays.sort(a,k,h); sort from k to h-1
        int n, i;
        n = a.length;
        for (i = 0; i < n; i++) {
            if (isPrime(a[i])) {
                v += a[i] + " ";
            }
        }
        v = v.trim();
        return (v);
    }

    public static Integer[] toIntArray(String u) {
        Integer[] a = null;
        String[] b = u.split("[ ,]+");
        int n, i;
        n = b.length;
        a = new Integer[n];
        for (i = 0; i < n; i++) {
            a[i] = Integer.parseInt(b[i]);
        }
        return (a);
    }

    public static int maxPos(Integer[] a) {
        int n, i, k, t;
        n = a.length;
        k = 0;
        t = a[0];
        for (i = 1; i < n; i++) {
            if (a[i] > t) {
                k = i;
                t = a[i];
            }
        }
        return (k);
    }

    public static String sort(String u) {
        String v = "";
        Integer[] a = toIntArray(u);
        Arrays.sort(a); // Arrays.sort(a,k,h); sort from k to h-1
        int n, i;
        n = a.length;
        for (i = 0; i < n; i++) {
            v += a[i] + " ";
        }
        v = v.trim();
        return (v);
    }

    public static String sort1(String u) {
        String v = "";
        Integer[] a = toIntArray(u); // Arrays.sort(a,k,h); sort from k to h-1
        int n, i, j;
        n = a.length;
        Integer[] b = null;
        for (i = 0; i < 4; i++) {
            for (j = i + 1; j < 5; j++) {
                if (a[i] > a[j]) {
                    int m = a[i];
                    a[i] = a[j];
                    a[j] = m;
                }
            }
        }
        //Arrays.sort(c);
        for (i = 0; i < 5; i++) {
            v += a[i] + " ";
        }
        for (i = 5; i < n; i++) {
            v += a[i] + " ";
        }
        v = v.trim();
        return (v);
    }

    public static int maxPos(String u) {
        Integer[] a = toIntArray(u);
        int k = maxPos(a);
        return (k);
    }

    public static int maxVal(String u) {
        Integer[] a = toIntArray(u);
        int k = maxPos(a);
        return (a[k]);
    }

    //to yyyy-mm-dd (html5 date)
    public static String toYMD(String s) {
        s = s.trim();
        String[] a = s.split("[ /-]+");
        int x, y, z;
        x = Integer.parseInt(a[0].trim());
        y = Integer.parseInt(a[1].trim());
        z = Integer.parseInt(a[2].trim());
        String u = "";
        if (x > 100) {
            if (y > 12) //yyyy/dd/mm
            {
                u = a[0] + "/" + a[2] + "/" + a[1];
            } else // yyyy/mm/dd
            {
                u = s;
            }
        } else {
            if (y > 12) // mm/dd/yyyy
            {
                u = a[2] + "/" + a[0] + "/" + a[1];
            } else {
                u = a[2] + "/" + a[1] + "/" + a[0];
            }
        }
        return (u);
    }

    // html5 date yyyy-mm-dd to dd/mm/yyyy 
    public static String ymdToDMY(String sDate1) {
        DateFormat x1 = new SimpleDateFormat("yyyy-mm-dd");
        Date xDate = null;
        try {
            xDate = x1.parse(sDate1);
        } catch (Exception e) {
        }
        DateFormat x2 = new SimpleDateFormat("dd/mm/yyyy");
        String sDate2 = x2.format(xDate);
        return (sDate2);
    }

    public static boolean isValidName(String name) {
        String s = "[A-Z][a-zA-Z ]*";
        return (name.matches(s));
    }

    public static boolean isValidEmail(String email) {
        String s = "^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$";
        return (email.matches(s));
    }

}
