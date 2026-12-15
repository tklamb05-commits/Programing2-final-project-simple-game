public class Slime {
     int hp =(int)(Math.random()*70+30);
    final int MaxHP=hp;
    int dammage =(int)(Math.random()*15+10);
    int defense=2;

    Slime(){
        return ;
    }
    void takeDammage(int hert){
        if(hert<0){
            healAlt(hert*-1);
        }
        hert-=defense;
        if(hert>0){
            hp-=hert;
        }
        return;
    }
    private void healAlt(int hpAdd){
        hp+=hpAdd;
        if(hp>MaxHP)hp=MaxHP;
        return;
    }
    int Attack(){
        return (int)(dammage*(Math.random()/2+0.5));
    }
    void display(){
        System.out.println("Slime");
        System.out.println("HP "+hp+"/"+MaxHP);
        System.out.println("Strength "+dammage);
    }
}
