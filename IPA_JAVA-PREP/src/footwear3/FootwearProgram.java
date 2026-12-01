package footwear3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Footwear{
    private int footwearId ;
    private String footwearName;
    private String footwearType;
    private int price;

    public Footwear(int a , String b , String c  ,int d)
    {
        this.footwearId = a;
        this.footwearName = b;
        this.footwearType = c ;
        this.price = price ;
    }
    
    public int getFootwearId()
    {
    	return this.footwearId;
    }
    public String getFootwearName()
    {
    	return this.footwearName;
    }
    public String getFootwearType ()
    {
    	return this.footwearType;
    }
    public int getPrice()
    {
    	return this.price;
    }
    
    public void setId(int a)
    {
    	this.footwearId=a;
    }
    public void setName(String b)
    {
    	this.footwearName = b;
    }
    public void setType(String c)
    {
    	this.footwearType= c;
    }
    public void setPrice(int p)
    {
    	this.price = p;
    }
    
    @Override
    public String toString()
    {
    	return this.footwearId+"\n"+this.footwearName+"\n"+this.footwearType+"\n"+this.price;
    }
}
public class FootwearProgram{
	
	
	public static int getCountByType ( Footwear[] f , String t )
	{	
		int count = 0 ; 
		for(int i = 0 ; i < f.length ; i++ )
		{
			if( f[i].getFootwearType().equalsIgnoreCase(t) )
			{
				count=count+1;
			}
		}
		if( count == 0 )
		{
			System.out.println("Footwear not available");
			return count;
		}
		return count;	
	}
	
	public static Footwear getSecondHighestPriceByBrand(Footwear[] f , String name)
	{
		ArrayList<Footwear> g = new ArrayList<>();
		
		for(int i = 0 ; i < f.length ;i++)
		{
			if(f[i].getFootwearName().equalsIgnoreCase(name))
			{
				g.add(f[i]);
			}
		}
		if (g.size() == 0 ) 
		{
			System.out.println("Footwear not available");
			return null ; // Return null if not found
		}
		// If only one footwear exists, there is no second highest
		if (g.size() == 1 ) //one avail therefore its the second highest 
		{
			return g[i];
		}
		
		//more than 2 
		Collections.sort(g , new Comparator<Footwear>() {
			@Override
			public int compare(Footwear f1, Footwear f2) {
				return f2.getPrice() - f1.getPrice(); // Descending order
			}
		});
		
		return g.get(1);
		}
	
		public static void main(String[] args) {
			
			Scanner sc = new Scanner(System.in);

			sc.nextInt(); // no of footwear 
			
			sc.nextInt();
			sc.nextLine();
			sc.next();
			sc.next();
			sc.nextInt();

			getCountByType(null, null)
		}
}
	
		



