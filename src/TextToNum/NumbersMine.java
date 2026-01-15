package TextToNum;

public enum NumbersMine {
    A(1),
    ONE(1),
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7),
    EIGHT(8),
    NINE(9),
    TEN(10),
    ELEVEN(11),
    TWELVE(12),
    THIRTEEN(13),
    FOURTEEN(14),
    FIFTEEN(15),
    SIXTEEN(16),
    SEVENTEEN(17),
    EIGHTEEN(18),
    NINETEEN(19),
    TWENTY(20),
    THIRTY(30),
    FORTY(40),
    FIFTY(50),
    SIXTY(60),
    SEVENTY(70),
    EIGHTY(80),
    NINETY(90),
    HUNDRED(100),
    THOUSAND(1000),
    MILLION(1000000),
    ;

    private final int number;

    NumbersMine(final int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public static int translateStringToInt(String string) {
        NumbersMine a = NumbersMine.valueOf(string.toUpperCase());
        return a.getNumber();
    }

    public static int getNumInt(String[] input) {
        int sectionH = 0; //hundreds
        int sectionT = 0; //thousands
        int sectionM = 0; //millions
        for (String string : input) {
            try {
                if (string.split("-").length != 1) {
                    String[] numArr = string.split("-");
                    sectionH += translateStringToInt(numArr[0]);
                    sectionH += translateStringToInt(numArr[1]);
                }
                else if (string.equalsIgnoreCase("HUNDRED"))
                {
                    sectionH*=translateStringToInt(string);
                }
                else if (string.equalsIgnoreCase("THOUSAND"))
                {
                    sectionT+=sectionH;
                    sectionH=0;
                    sectionT*=translateStringToInt(string);
                }
                else if (string.equalsIgnoreCase("MILLION")) {
                    sectionM+=sectionH;
                    sectionH=0;
                    sectionM*=translateStringToInt(string);

                }
                else if (string.equalsIgnoreCase("AND")){

                }
                else {
                    sectionH += translateStringToInt(string);
                }
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Fuck yourself it didn't work");
            }
        }
        return sectionH + sectionT + sectionM;
    }
}