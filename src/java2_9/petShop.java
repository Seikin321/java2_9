package java2_9;

public class petShop {

	public static void main(String[] args) {
		Exp9_CatState cat1 = new Exp9_CatState();
		Exp9_CatState cat2 = new Exp9_CatState();	
		cat1.name = "ペルシャ猫";
		cat1.age = 4;
		cat1.weight = 3.2;
		cat1.bloodType = 'A';
		cat1.pedigree = true;
		System.out.println("種類" + cat1.name 
				+ "\n年齢"+ cat1.age
				+ "\n体重" + cat1.weight
				+ "\n血液型" + cat1.bloodType
				+ "\n血統の有無" + cat1.pedigree);
		
		cat2.name = "三毛猫";
		cat2.age = 2;
		cat2.weight = 3.6;
		cat2.bloodType = 'A';
		cat2.pedigree = true;
		System.out.println("種類" + cat2.name 
				+ "\n年齢"+ cat2.age
				+ "\n体重" + cat2.weight
				+ "\n血液型" + cat2.bloodType
				+ "\n血統の有無" + cat2.pedigree);
		
	}

}
