
public class parcel {
    public static void main(String[] args) {
        boolean f=true,p=false,e=true;
        int d=250,s=0;

        if(f) s=s+40;
        if(p) s=s+50;
        if(e) s=s+30;
        if(d>200) s=s+20;

        if(s>=80)
            System.out.println("Priority Score: "+s+" |  Tier-1 Urgent");
        else if(s>=40)
            System.out.println("Priority Score: "+s+" |  Tier-2 Fast");
        else
            System.out.println("Priority Score: "+s+" |  Tier-3 Standard");
    }
}
 
