public class uc6 {
    
    public static String[] getOPatern() {
        return new String[]{
            "   *****    " ,
            " **     **  ",
            "**       ** ",
            "**       ** ",
            "**       ** ",
            " **     **  ",
            "   *****    "
        };
    }

    public static String[] getPPatern() {
        return new String[]{
            "********* ",
            "**     ** ",
            "**     ** ",
            "********* ",
            "**        ",
            "**        ",
            "**        "
        };
    }

    public static String[] getSPatern() {
        return new String[]{
            "  ********  ",
            "**        ** ",
            "**        **  ",
            "  ******** ",
            "          ** ",
            "**        ** ",
            "  ********  "
        };
    }

    public static void main(String[] args) {
        String[] oPattern = getOPatern();
        String[] pPattern = getPPatern();
        String[] sPattern = getSPatern();

        for (int i = 0; i < oPattern.length; i++) {
            System.out.println(oPattern[i] + oPattern[i] + pPattern[i] + sPattern[i]);
        }
    }
}
