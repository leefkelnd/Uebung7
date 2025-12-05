package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Mensch ich=new Mensch();

ich.name = "Leefke Land";
ich.gebJahr = 2006;

ich.setAlter();

System.out.println("Name: " + ich.name);
System.out.println("Geburtsjahr: "+ ich.gebJahr);
System.out.println("Alter: " + ich.alter);
	}

}
