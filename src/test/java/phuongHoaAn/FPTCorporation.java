package phuongHoaAn;

public class FPTCorporation {
    //Thuộc tính
    public String tvName;

    protected String tvColor;

    String tvChannel;

    private String tvVolume;

    //Phương thức
    //Mọi TH
    public void setTvName() {
        System.out.println(tvName);
    }

    //cùng package (cả từ khai báo/ kế thừa),
    //hoặc # package nhưng phải kế thừa.
    protected void setTvColor(){}

    //default chỉ cùng package
    void setTvChannel(){}

    //nhỏ nhất, chỉ trong chính class đó, không ai khác truy cập
    private void setTvVolume(){}

}
