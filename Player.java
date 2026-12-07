public class Player {
    int damageBase=10;
    int HP=100;
    int MaxHP=100;
    int healBase=5;
    int defense=5;
    private String name;
    private int age;

    Player(String Name, int Age){
        age=Age;
        name=Name;
    }

    void takeDammage(int hert){
        if(hert<0){
            healAlt(hert*-1);
        }
        hert-=defense;
        if(hert>0){
            HP-=hert;
        }
        return;
    }

    void heal(){
        HP+=healBase;
        if(HP>MaxHP)HP=MaxHP;
    }
    void healAlt(int hpAdd){
        HP+=hpAdd;
        if(HP>MaxHP)HP=MaxHP;
    }
    int Attack(){
        return damageBase*(int)Math.random();
    }
    
}

