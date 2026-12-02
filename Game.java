

Public static void main(){
    System.out.println("Welcom to 'insert game name' ");
    Scanner s1=new Scanner;
    System.out.print("How many round would you like to play (max 5):");
    int rounds=0;
    String ans;
    rounds= s1.nextInt();
    while(rounds<6 && rounds>0){
        System.out.println("Rounds must be an Integer between 1 and 5");
        System.out.print("How many round would you like to play:");
        rounds= s1.nextInt();
    }
    // story telling start
    System.out.println("You are walking down a dirt path through the forest on a brisk fall day");
    System.out.println("You carry your trusty sword with you as you walk through");    
    System.out.println("you come to a fork in path do you go left to the forest or right to the mountains");
    ans=s1.nextline();
    ans.toUpperCase()
    while(!ans.equils("LEFT")&&!ans.equils("RIGHT")&&!ans.equils("L")&&!ans.equils("R")){
        System.out.println("Invalid input pleas enter left or right");
        ans=s1.nextline();
        ans.toUpperCase()
    }
    System.out.println("You Walk a ways to stumble upon a group of 3 goblins");
    System.out.println("oddly they charge at you in a single file line");
    //story telling end





}