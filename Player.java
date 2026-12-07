public class Player {
    int damageBase=10;
    int HP=100;
    int MaxHP=100;
    int healBase=5;
    int defense=2;
    String name;
    int age;

    Player(String Name, int Age){
        age=Age;
        name=Name;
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

    void Heal(){
        HP+=healBase;
        if(HP>MaxHP)HP=MaxHP;
    }
    private void HealAlt(int hpAdd){
        HP+=hpAdd;
        if(HP>MaxHP)HP=MaxHP;
    }
    int Attack(){
        return (int)(damageBase*(Math.random()/2+0.8));
    }

}

