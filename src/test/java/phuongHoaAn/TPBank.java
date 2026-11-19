package phuongHoaAn;

public class TPBank {
    // Phạm vi ngoài Class nhưng trong cùng 1 package

    public void showTVName(){
        FPTCorporation fpt = new FPTCorporation();
        fpt.tvName="TPBank LCD";
        fpt.setTvName();

        fpt.tvColor = "";
        fpt.setTvColor();

        fpt.tvChannel="";
        fpt.setTvChannel();
    }
}
