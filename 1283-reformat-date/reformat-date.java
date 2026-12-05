class Solution {
    public String reformatDate(String date) {

        String[] parts = date.split(" ");

        String day = parts[0].replaceAll("[^0-9]", "");

        String month = parts[1];

        String year = parts[2];

        String monthNumber = "";

        switch (month) {
            case "Jan": monthNumber = "01"; break;
            case "Feb": monthNumber = "02"; break;
            case "Mar": monthNumber = "03"; break;
            case "Apr": monthNumber = "04"; break;
            case "May": monthNumber = "05"; break;
            case "Jun": monthNumber = "06"; break;
            case "Jul": monthNumber = "07"; break;
            case "Aug": monthNumber = "08"; break;
            case "Sep": monthNumber = "09"; break;
            case "Oct": monthNumber = "10"; break;
            case "Nov": monthNumber = "11"; break;
            case "Dec": monthNumber = "12"; break;
        }

        if (day.length() == 1) {
            day = "0" + day;
        }

        return year + "-" + monthNumber + "-" + day;
    }
}