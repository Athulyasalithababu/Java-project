package oops_pkg;

class TVRemote {
	public void channel()
	{
		System.out.println("Channel up and down");
	}
	public void volume()
	{
		System.out.println("Volume up and down ");
	}	
}
class SmartTvremorte extends TVRemote {
	public void ottPlatform()
	{
		System.out.println("OTT");
	}
	public void wifi()
	{
		System.out.println("WIFI");
	}
}
class TV extends SmartTvremorte {
	public void resolution()
	{
		System.out.println("Resolution");
	}
}

public class Multi_inheritance_tv {

	public static void main(String[] args) {
		
		TV ob=new TV();
		ob.resolution();
		ob.wifi();
		ob.ottPlatform();
		ob.channel();
		ob.volume();
  
	}

}
