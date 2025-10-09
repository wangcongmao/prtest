package demo;
import cn.hutool.db.PageResult;
import okhttp3.*;

import java.io.*;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.IDN;
import java.net.URL;
import java.nio.file.Path;
import java.util.*;

public class RagflowApiClient {
    /**
     *
     * 0000
     * 1011
     *
     * 000000
     * 111011
     *
     * 0000 000000
     * 1011 111011
     *
     * @param args
     */

    public static void main(String[] args) {

        splitString("050043");

        System.out.println(0);

    }

    public static boolean splitString(String s) {
        backTrace(0, s);

        return result;
    }

    static List<BigInteger> path = new ArrayList<>();

//    static List<BigInteger> result = new ArrayList<>();

    static boolean result = false;

    public static void backTrace(int start, String s) {
        if (start == s.length()) {
            result = true;
            return;
        }

        if (path.size() == 0) {
            for (int i = start+1; i < s.length(); i++) {

                String substring = s.substring(start, i);
                BigInteger bigInteger = new BigInteger(substring);

                path.add(new BigInteger(substring));
                backTrace(i, s);
                path.remove(path.size()-1);

            }

        } else {
            BigInteger pathLast = path.get(path.size() - 1);
            BigInteger bigInteger1 = new BigInteger("1");
            for (int i = start + 1; i <= s.length(); i++) {

                String substring = s.substring(start, i);
                BigInteger bigInteger = new BigInteger(substring);
                if (!pathLast.subtract(bigInteger).equals(bigInteger1)) {
                    continue;
                } else {
                    path.add(new BigInteger(substring));
                    backTrace(i, s);
                    path.remove(path.size() - 1);
                }
            }
        }


    }






}
