package Catch;

public class TeamExpTest {
    public void register(int num) throws TeamException{
        if(num <0){
            throw new TeamException("人数为负值，不合理",3);
            
        }else{
            System.out.println("登记人数："+num);
        }
    }
    public void manager(){
        try{
            register(-5);
            
        }catch(TeamException e){
            System.out.println("登记失败，出错种类"+e.getID());
        }
    }
    public static void main(String[] args) {
        TeamExpTest t =new TeamExpTest();
        t.manager();
    }
}
