public class goblin {
    int hp =(int)(Math.random()*35+20);
    final int MaxHP=hp;
    int dammage =(int)(Math.random()*10+9);
    int defense=0;

    goblin(){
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
        System.out.println("Goblin");
        System.out.println("HP "+hp+"/"+MaxHP);
        System.out.println("Strength "+dammage);
    }
}
