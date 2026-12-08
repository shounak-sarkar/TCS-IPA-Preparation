package IPA55;
import java.io.*;
import java.util.ArrayList;
class Resort
{
    private int resortId;
    private String resortName ;
    private String category;
    private double resortPrice;
    private double resortRating;
    public Resort(int resortId,String resortName, String category , double resortPrice , double resortRating)
    {
        this.resortId = resortId;
        this.resortName = resortName ;
        this.category = category;
        this.resortPrice = resortPrice;
        this.resortRating = resortRating;
    }
    public int getResortId() {
        return resortId;
    }
    public void setResortId(int resortId) {
        this.resortId = resortId;
    }
    public String getResortName() {
        return resortName;
    }
    public void setResortName(String resortName) {
        this.resortName = resortName;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public double getResortPrice() {
        return resortPrice;
    }
    public void setResortPrice(double resortPrice) {
        this.resortPrice = resortPrice;
    }
    public double getResortRating() {
        return resortRating;
    }
    public void setResortRating(double resortRating) {
        this.resortRating = resortRating;
    }

}
public class MySolution {
    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //String[] tokens = br.readLine().trim().split("\\s+");

        // int n = Integer.parseInt(br.readLine());
        ArrayList<Resort> rl = new ArrayList<>();

        for(int i = 0 ; i < 4 ; i++)
        {
            int a = Integer.parseInt(br.readLine());
            String b = br.readLine();
            String c = br.readLine();
            double d = Double.parseDouble(br.readLine());
            double e = Double.parseDouble(br.readLine());
            Resort r = new Resort(a, b, c, d, e);
            rl.add(r);
        }
        String para = br.readLine();
        double res1 = findAvgPrice(rl, para);
    }
    public static double findAvgPrice(ArrayList<Resort> rl, String para)
    {
        double pr = 0 ; 

        for (Resort r : rl)
        {
            if(r.getCategory().equalsIgnoreCase(para) && r.getResortRating()>4)
                pr+=r.getResortPrice();
        }
        if (pr>0) return (pr/rl.size()) ;
        return 0;
    }
}
