import java.util.Arrays;
import java.util.Scanner;

public class Main {
    //1. «Нормализатор ФИО»
    public static String normalFio(String s) {
        String[] words = s.trim().toLowerCase().split("\\s+");
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            words[i] = Character.toUpperCase(word.charAt(0)) + word.substring(1);
        }
        String result = String.join(" ", words);
        return result;
    }

    //2. «Санитар строки»
    public static String minusSimvols(String s) {
        return s.replaceAll("[^a-zA-Zа-яА-Я\\s0-9-_]", ""); //[...] - совокупность. - промежуток \\s пробелы
    }

    public static String deleteSpace(String s) {
        return s.replaceAll("\\s+", " ");
    }

    public static String spaceDefPod(String s) {
        while (s.startsWith(" ") || s.startsWith("-") || s.startsWith("_")) {
            s = s.substring(1);
        }
        while (s.endsWith(" ") || s.endsWith("-") || s.endsWith("_")) {
            s = s.substring(0, s.length() - 1);
        }
        return s;
    }

    public static String sanitarStroki(String s) {
        s = minusSimvols(s);
        s = deleteSpace(s);
        s = spaceDefPod(s);
        return s;
    }

    //3. «Парсер цены»
    public static double parserPrice(String s) {
        String priceS = s.replaceAll("[^\\s0-9,.]", "");
        priceS = priceS.replaceAll(" ", "");
        priceS = priceS.replaceAll(",", ".");
        return Double.parseDouble(priceS);
    }

    //4. «Сигнатура метода»
    public static String buildSignature(String methodeName, String[] paramNames) {
        StringBuilder paramsBuilder = new StringBuilder();
        for (String name : paramNames) {
            String param = name.trim();
            if (param.isEmpty()) continue;

            String type;
            if (param.startsWith("is")) {
                type = "boolean";
            } else if (param.startsWith("age")) {
                type = "int";
            } else
                type = "String";

            if (paramsBuilder.length() > 0) {
                paramsBuilder.append(",");
            }
            paramsBuilder.append(type).append(" ").append(param);
        }
        return "public void " + methodeName + "(" + paramsBuilder.toString() + ")";
    }

    //5. «Сжатие повторов (RLE light)»
    public static String rleLight (String s) {
        StringBuilder sBuild = new StringBuilder();
        String s1 = s.trim();
        int chislo = 1;
        for (int i = 1; i <= s1.length(); i++) {
            if (i< s1.length() && s1.charAt(i) == s1.charAt(i-1)) {
                chislo++;
            } else {
                if (chislo >=2) {
                    sBuild.append(s1.charAt(i-1)).append(chislo);
                } else {
                    sBuild.append(s1.charAt(i-1));
                }
                chislo = 1;
                }
        }
        return sBuild.toString();
    }
    //Рекурсия
    //1
    public static int sumDigits(int n) {
        if  (n < 10) return n;
        return sumDigits (n / 10) + (n % 10);
    }
    //2
    public static String reverse(String s) {
        if  (s == null) return null;
        if  (s.length() <= 1) return s;
        return reverse(s.substring(1)) + s.charAt(0);
    }
    //switch
    //1.Оценка по шкале ECTS
    public static String ectsGrade(int score) {
        if (score < 0 || score > 100) return "Invalid";
        int bucket = score / 10;
        switch(bucket){
            case 0, 1, 2, 3, 4 : return "F";
            case 5 : return "E";
            case 6 : return "D";
            case 7 : return "C";
            case 8 : return "B";
            case 9, 10 : return "A";
            default : return "Invalid";
        }
    }
    //2.Switch-выражение
    public static int daysInMonth(int month, boolean leap) {
       return switch (month) {
           case  1,3,5,7,8,10,12 -> 31;
           case 4,6,9,11 -> 30;
           case 2 ->  leap ? 29 : 28;
            default ->   -1;
        };
    }
    public static void main (String[] args){

            //1
            Scanner sc = new Scanner(System.in);
            /*String fio = sc.nextLine();
            System.out.print(normalFio(fio));*/
            //2
/*            String s = sc.nextLine();
            System.out.println(sanitarStroki(s));*/
            //3
/*            String s = sc.nextLine();
            System.out.println(parserPrice(s));*/
            //4
/*            String s1 = sc.nextLine();
            String [] s2 = { "name" , "age", "isActive" };
            System.out.println(buildSignature(s1,s2));*/
            //5
/*            String s = sc.nextLine();
            System.out.println(rleLight(s));*/

            //Рекурсия
            //1.
//            System.out.println(sumDigits(12345));
            //2
            System.out.println(reverse("Java"));

            //switch
            //1.Оценка по шкале ECTS
            System.out.println(ectsGrade(95));
            //2.Switch-выражение
        System.out.println(daysInMonth(2, false));
        }
    }