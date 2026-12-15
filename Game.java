
import java.util.Scanner;
import java.awt.Color;
import edu.textbook.StdDraw;


class Game{
    public static void main(){
        System.out.println("Welcome to 'insert game name' ");
        Scanner s1=new Scanner(System.in);
        System.out.println("What is your Name");
        String name=s1.nextLine();
        System.out.println("What is your Age");
        String buffer=s1.nextLine();
        Integer age=-1;
        boolean valid=false;
        while(!valid){
            try{
                age=Integer.parseInt(buffer);
                
            }
            catch(NumberFormatException e){
                
            }
            if(age<=0){
                System.out.println("Invalid input please enter a number greater than 0");
                buffer=s1.nextLine();
            }
            else valid=true;
            
        }
        age=Integer.parseInt(buffer);
        Player you=new Player(name, age);
        //int rounds=0;
        short path=0;
        String ans;
        
        // story telling start
        System.out.println("You are walking down a dirt path through the forest on a brisk fall day");
        System.out.println("You carry your trusty sword with you as you walk through");    
        System.out.println("you come to a fork in path do you go left to the forest or right to the mountains");
        ans=s1.nextLine();
        ans=ans.toUpperCase();
        //System.out.println(ans);
        while(!ans.equals("LEFT")&&!ans.equals("RIGHT")&&!ans.equals("L")&&!ans.equals("R")){
            System.out.println("Invalid input please enter left or right");
            ans=s1.nextLine();
            ans=ans.toUpperCase();
            
        }
        if(ans.equals("LEFT")||ans.equals("L"))path=1;
        
        System.out.println("You Walk a ways to stumble upon a goblin");
        System.out.println("It charges at you without hesitation");
        
        //story telling end
        goblin g1=new goblin();
        if (path==1){
            //set background to green/ forest background
            StdDraw.setCanvasSize(800, 600);
            StdDraw.picture(0.5, 0.5, "woods backdrop.png");
            StdDraw.picture(0.65, 0.5, "goblin.png");
        }
        else{
            //set background to grey/ mountonous background
            StdDraw.setCanvasSize(800, 600);
            StdDraw.picture(0.5, 0.5, "Mountain Backdrop.png");
            StdDraw.picture(0.20, 0.33, "goblin.png");
        }
        goblin g2=new goblin();
        goblin g3=new goblin();

         you.display();
        g1.display();
        while (g1.hp>0){
            System.out.println("What would you like to do");
            System.out.println("1: Attack");
            System.out.println("2: Heal");
            System.out.println("3: focuse");
            ans=s1.nextLine();
            while(!ans.equals("1")&&!ans.equals("2")&&!ans.equals("3")){
                System.out.println("Invalid input please enter 1,2,or 3");
                ans=s1.nextLine();
            }
            if (ans.equals("1")){
                g1.takeDammage(you.Attack());
                System.out.print("goblin's HP is now");
                System.out.println(g1.hp);
            }
            if (ans.equals("2")){
                you.Heal();
                System.out.print("your HP is now");
                System.out.println(you.HP);

            }
            if (ans.equals("3")){
                you.damageBase+=1;
                you.healBase+=1;
                System.out.println("you feal stronger");
            }  
            if(g1.hp>0){
                int rng=(int)(Math.random()*3);
                if(rng==1){
                    System.out.println("the goblin snarls");
                }
                if(rng!=1){
                    System.out.println("the goblin attacks");
                    you.takeDammage(g1.Attack());
                    
                    System.out.print("your HP is now");
                    System.out.println(you.HP);
                    if (you.HP<=0){
                        System.out.println("You have died!");
                        s1.close();
                        return;
                    }
                }
            }
            you.display();
            g1.display();
        }
        System.out.println("goblin 1 died");

         System.out.println("You Walk a ways farther just to stumble upon another goblin");
        System.out.println("It charges at you without much hesitation");

        if (path==1){
            //set background to green/ forest background
           
            StdDraw.picture(0.5, 0.5, "woods backdrop.png");
            StdDraw.picture(0.68, 0.5, "goblin.png");
        }
        else{
            //set background to grey/ mountonous background
           
            StdDraw.picture(0.5, 0.5, "Mountain Backdrop.png");
            StdDraw.picture(0.3, 0.33, "goblin.png");
        }
        System.out.println("goblin 2 aproches");
        
            you.display();
            g2.display();
        while (g2.hp>0){
            System.out.println("What would you like to do");
            System.out.println("1: Attack");
            System.out.println("2: Heal");
            System.out.println("3: focuse");
            ans=s1.nextLine();
            while(!ans.equals("1")&&!ans.equals("2")&&!ans.equals("3")){
                System.out.println("Invalid input please enter 1,2,or 3");
                ans=s1.nextLine();
            }
            if (ans.equals("1")){
                g2.takeDammage(you.Attack());
                System.out.print("goblin's HP is now");
                System.out.println(g2.hp);
            }
            if (ans.equals("2")){
                you.Heal();
                System.out.print("your HP is now");
                System.out.println(you.HP);

            }
            if (ans.equals("3")){
                you.damageBase+=1;
                you.healBase+=1;
                System.out.println("you feal stronger");
            }  
            if(g2.hp>0){
                int rng=(int)(Math.random()*2);
                if(rng!=1){
                    System.out.println("the goblin snarls");
                }
                if(rng==1){
                    System.out.println("the goblin attacks");
                    you.takeDammage(g2.Attack());
                    System.out.print("your HP is now");
                    System.out.println(you.HP);
                    if (you.HP<=0){
                        System.out.println("You have died!");
                        s1.close();
                        return;
                    }
                }
            }
            
            you.display();
            g2.display();
        }
        System.out.println("goblin 2 died");
        
         System.out.println("You Walk a ways farther just to stumble upon yet another goblin");
        System.out.println("It charges at you with with some hesitation");

        if (path==1){
            //set background to green/ forest background
            StdDraw.picture(0.5, 0.5, "woods backdrop.png");
            StdDraw.picture(0.5, 0.5, "goblin.png");
        }
        else{
            //set background to grey/ mountonous background
            StdDraw.picture(0.5, 0.5, "Mountain Backdrop.png");
            StdDraw.picture(0.25, 0.33, "goblin.png");
        }
        System.out.println("goblin 3 aproches");
        
            you.display();
            g3.display();
        while (g3.hp>0){
            System.out.println("What would you like to do");
            System.out.println("1: Attack");
            System.out.println("2: Heal");
            System.out.println("3: focuse");
            ans=s1.nextLine();
            while(!ans.equals("1")&&!ans.equals("2")&&!ans.equals("3")){
                System.out.println("Invalid input please enter 1,2,or 3");
                ans=s1.nextLine();
            }
            if (ans.equals("1")){
                g3.takeDammage(you.Attack());
                System.out.print("goblin's HP is now");
                System.out.println(g3.hp);
            }
            if (ans.equals("2")){
                you.Heal();
                System.out.print("your HP is now");
                System.out.println(you.HP);

            }
            if (ans.equals("3")){
                you.damageBase+=1;
                you.healBase+=1;
                System.out.println("you feal stronger");
            }  
            if(g3.hp>0){
                int rng=(int)(Math.random()*2);
                if(rng!=1){
                    System.out.println("the goblin snarls");
                }
                if(rng==1){
                    System.out.println("the goblin attacks");
                    you.takeDammage(g3.Attack());
                    you.display();
                    g3.display();
                    if (you.HP<=0){
                        System.out.println("You have died!");
                        s1.close();
                        return;
                    }
                }
            }
            
            you.display();
            g3.display();
        }
        System.out.println("goblin 3 died");
        System.out.println("You have leveled up twice");
        you.levelup(2);
        if (path==1){
            System.out.println("You have have made it through the forest and onto the mountains");
            //set background to green/ forest background
            StdDraw.picture(0.5, 0.5, "Mountain Backdrop.png");
            StdDraw.picture(0.25, 0.25, "slime.png");
        }
        else{
            System.out.println("You have have made it over the mountains and into the forest");
            //set background to grey/ mountonous background
            StdDraw.picture(0.5, 0.5, "woods backdrop.png");
            StdDraw.picture(0.5, 0.25, "slime.png");
        }

        Slime S1=new Slime();
        Slime S2=new Slime();
        Slime S3=new Slime();
        
        if (path==1){
            StdDraw.picture(0.5, 0.5, "Mountain Backdrop.png");
            StdDraw.picture(0.3, 0.3, "slime.png");
        }
        else{
            StdDraw.picture(0.5, 0.5, "woods backdrop.png");
            StdDraw.picture(0.62, 0.26, "slime.png");
        }
        System.out.println("You Walk a ways farther just to stumble upon a slime");
        System.out.println("It charges at you with with no hesitation");
        while (S1.hp>0){
            System.out.println("What would you like to do");
            System.out.println("1: Attack");
            System.out.println("2: Heal");
            System.out.println("3: focuse");
            ans=s1.nextLine();
            while(!ans.equals("1")&&!ans.equals("2")&&!ans.equals("3")){
                System.out.println("Invalid input please enter 1,2,or 3");
                ans=s1.nextLine();
            }
            if (ans.equals("1")){
                S1.takeDammage(you.Attack());
                System.out.print("slime's HP is now");
                System.out.println(S1.hp);
            }
            if (ans.equals("2")){
                you.Heal();
                System.out.print("your HP is now");
                System.out.println(you.HP);
                if(you.poison_level>0){
                    you.poison_level-=1;
                }

            }
            if (ans.equals("3")){
                you.damageBase+=1;
                you.healBase+=1;
                
                System.out.println("you feal stronger");
            }  
            you.poisoned();
            if(S1.hp>0){
                int rng=(int)(Math.random()*2);
                if(rng!=1){
                    System.out.println("the slime poisons you");
                    you.poison_level+=1;
                }
                if(rng==1){
                    System.out.println("the slime attacks");
                    you.takeDammage(S1.Attack());
                    you.display();
                    S1.display();
                }
            } 
            if (you.HP<=0){
                System.out.println("You have died!");
                s1.close();
                return;
            }
        }
        
        if (path==1){
            StdDraw.picture(0.5, 0.5, "Mountain Backdrop.png");
            StdDraw.picture(0.2, 0.2, "slime.png");
        }
        else{
            StdDraw.picture(0.5, 0.5, "woods backdrop.png");
            StdDraw.picture(0.62, 0.25, "slime.png");
        }
        System.out.println("You Walk a ways farther just to stumble upon another slime");
        System.out.println("It charges at you with with no hesitation");
        while (S2.hp>0){
            System.out.println("What would you like to do");
            System.out.println("1: Attack");
            System.out.println("2: Heal");
            System.out.println("3: focuse");
            ans=s1.nextLine();
            while(!ans.equals("1")&&!ans.equals("2")&&!ans.equals("3")){
                System.out.println("Invalid input please enter 1,2,or 3");
                ans=s1.nextLine();
            }
            if (ans.equals("1")){
                S2.takeDammage(you.Attack());
                System.out.print("slime's HP is now");
                System.out.println(S2.hp);
            }
            if (ans.equals("2")){
                you.Heal();
                System.out.print("your HP is now");
                System.out.println(you.HP);
                if(you.poison_level>0){
                    you.poison_level-=1;
                }

            }
            if (ans.equals("3")){
                you.damageBase+=1;
                you.healBase+=1;
                
                System.out.println("you feal stronger");
            }  
            you.poisoned();
            if(S2.hp>0){
                int rng=(int)(Math.random()*2);
                if(rng!=1){
                    System.out.println("the slime poisons you");
                    you.poison_level+=1;
                }
                if(rng==1){
                    System.out.println("the slime attacks");
                    you.takeDammage(S2.Attack());
                    you.display();
                    S2.display();
                    }
                }
            } 
            if (you.HP<=0){
                System.out.println("You have died!");
                s1.close();
                return;
            }   
        if (path==1){
            StdDraw.picture(0.5, 0.5, "Mountain Backdrop.png");
            StdDraw.picture(0.3, 0.3, "slime.png");
        }
        else{
            StdDraw.picture(0.5, 0.5, "woods backdrop.png");
            StdDraw.picture(0.5, 0.25, "slime.png");
        }
        System.out.println("You Walk a ways farther just to stumble upon yet another slime");
        System.out.println("It charges at you with with no hesitation");
        
        while (S3.hp>0){
            System.out.println("What would you like to do");
            System.out.println("1: Attack");
            System.out.println("2: Heal");
            System.out.println("3: focuse");
            ans=s1.nextLine();
            while(!ans.equals("1")&&!ans.equals("2")&&!ans.equals("3")){
                System.out.println("Invalid input please enter 1,2,or 3");
                ans=s1.nextLine();
            }
            if (ans.equals("1")){
                S3.takeDammage(you.Attack());
                System.out.print("slime's HP is now");
                System.out.println(S3.hp);
            }
            if (ans.equals("2")){
                you.Heal();
                System.out.print("your HP is now");
                System.out.println(you.HP);
                if(you.poison_level>0){
                    you.poison_level-=1;
                }

            }
            if (ans.equals("3")){
                you.damageBase+=1;
                you.healBase+=1;
                
                System.out.println("you feal stronger");
            }  
            you.poisoned();
            if(S3.hp>0){
                int rng=(int)(Math.random()*2);
                if(rng!=1){
                    System.out.println("the slime poisons you");
                    you.poison_level+=1;
                }
                if(rng==1){
                    System.out.println("the slime attacks");
                    you.takeDammage(S3.Attack());
                    you.display();
                    S3.display();
                }
            }
            if (you.HP<=0){
                System.out.println("You have died!");
                s1.close();
                return;
            }
            
            you.display();
            S3.display();
        }

        if (path==1){
            StdDraw.picture(0.5, 0.5, "Mountain Backdrop.png");
        }
        else{
            StdDraw.picture(0.5, 0.5, "woods backdrop.png");
        }
        System.out.println("You Have Claimed Victory! and finished your quest by returning home.");
        s1.close();
        return;





    }
}