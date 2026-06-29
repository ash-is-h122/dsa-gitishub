class Pattern{
	public static void main(String[] args){

for(int i=1;i<=4;i++){
    for(int j=3;j<=15;j++){
		if((j>=6-i && j<= 6+i) || (j>=12-i && j<=12+i)) {
        System.out.print("* ");
		}
		else{
			System.out.print("  ");
		}
	}
	System.out.println();
}
for(int i=0;i<=6;i++){
    for(int j=0;j<=12;j++){
		if((j>=i)&&(j<=12-i)) {
        System.out.print("* ");
		}
		else{
			System.out.print("  ");
		}
	}
	System.out.println();
}

}
}