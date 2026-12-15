//import java.awt.Color;
//import edu.textbook.StdDraw;
public class Player {
    int poison_level=0;
    int damageBase=10;
    int HP=100;
    int MaxHP=100;
    int healBase=5;
    int defense=2;
    int heal_buff=0;
    int strngth_buff=0;
    String name;
    int age;
    int level;
    int exp;

    Player(String Name, int Age){
        age=Age;
        name=Name;
    }
    void buff(){
        heal_buff+=1;
        strngth_buff+=1;
    }
    void Armor(int def){
        defense+=def;
    }
    void Sword(int damage){
        damageBase+=damage;
    }
    void Wand(int damage){
        damageBase+=damage;
    }

    void takeDammage(int hert){
        System.out.println("you were attacked for "+hert+" dammage");
        if(hert<0){
            HealAlt(hert*-1);
        }
        hert-=defense;
        if(hert>0){
            HP-=hert;
        }
        return;
    }
    void poisoned(){
        takeDammage(poison_level*2+defense);
    }

    void Heal(){
        HP+=healBase+heal_buff;
        if(HP>MaxHP)HP=MaxHP;
    }
    private void HealAlt(int hpAdd){
        HP+=hpAdd;
        if(HP>MaxHP)HP=MaxHP;
    }
    int Attack(){
        return (int)(damageBase*(Math.random()/2+0.8));
    }
    void display(){
        System.out.println(name+", "+age);
        System.out.println("HP "+HP+"/"+MaxHP);
        System.out.println("Strength "+damageBase);
    }
    void levelup(int levels){
        level+=levels;
        MaxHP+=10*levels;
        HP=MaxHP;
        damageBase+=10*levels;
        healBase+=5*levels;
        defense+=1*levels;
    }

}

