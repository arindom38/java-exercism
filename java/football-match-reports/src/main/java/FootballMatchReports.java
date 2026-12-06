public class FootballMatchReports {    
    public static String onField(int shirtNum) {
        return switch (shirtNum){
            case 1 -> "goalie";
            case 2 -> "left back";
            case 3, 4 -> "center back";     // several values in one case, separated by commas
            case 5 -> "right back";
            case 6, 7, 8 -> "midfielder";
            case 9 -> "left wing";
            case 10 -> "striker";
            case 11 -> "right wing";
            default -> "invalid";
        };
    }
}
